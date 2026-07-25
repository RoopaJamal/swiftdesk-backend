package com.swiftdesk.ticket.controller;

import com.swiftdesk.agent.entity.SupportAgent;
import com.swiftdesk.assignment.service.AssignmentService;
import com.swiftdesk.ticket.dto.CreateTicketRequest;
import com.swiftdesk.ticket.dto.TicketAnalysisResult;
import com.swiftdesk.ticket.entity.Ticket;
import com.swiftdesk.ticket.entity.TicketStatus;
import com.swiftdesk.ticket.repository.TicketRepository;
import com.swiftdesk.ticket.service.DuplicateDetectionService;
import com.swiftdesk.ticket.service.TicketAnalyzerService;
import com.swiftdesk.ticket.service.TicketLifecycleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import com.swiftdesk.ticket.dto.TicketStatisticsResponse;
import java.time.LocalDateTime;
import java.util.UUID;
@CrossOrigin(origins = "http://localhost:5173")
@RestController
@RequestMapping("/api/tickets")
public class TicketController {

    private final TicketRepository ticketRepository;
    private final TicketAnalyzerService analyzerService;
    private final AssignmentService assignmentService;
    private final DuplicateDetectionService duplicateDetectionService;
    private final TicketLifecycleService lifecycleService;

    public TicketController(
            TicketRepository ticketRepository,
            TicketAnalyzerService analyzerService,
            AssignmentService assignmentService,
            DuplicateDetectionService duplicateDetectionService,
            TicketLifecycleService lifecycleService
    ) {
        this.ticketRepository = ticketRepository;
        this.analyzerService = analyzerService;
        this.assignmentService = assignmentService;
        this.duplicateDetectionService = duplicateDetectionService;
        this.lifecycleService = lifecycleService;
    }

    // =========================
    // CREATE TICKET
    // =========================

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Ticket createTicket(
            @Valid @RequestBody CreateTicketRequest request
    ) {

        // 1. Prevent duplicate external references
        ticketRepository.findByExternalRef(request.getExternalRef())
                .ifPresent(existingTicket -> {
                    throw new IllegalArgumentException(
                            "Ticket already exists with external reference: "
                                    + request.getExternalRef()
                    );
                });

        // 2. Create initial ticket
        Ticket ticket = Ticket.builder()
                .ticketNumber(
                        "TKT-" +
                                UUID.randomUUID()
                                        .toString()
                                        .substring(0, 8)
                                        .toUpperCase()
                )
                .externalRef(request.getExternalRef())
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .subject(request.getSubject())
                .description(request.getDescription())
                .customerPriority(request.getCustomerPriority())
                .status(TicketStatus.QUEUED)
                .createdAt(LocalDateTime.now())
                .duplicate(false)
                .build();

        // 3. Check for duplicate ticket
        Ticket duplicateTicket =
                duplicateDetectionService.findDuplicate(ticket);

        if (duplicateTicket != null) {

            ticket.setDuplicate(true);
            ticket.setDuplicateOf(duplicateTicket);
            ticket.setStatus(TicketStatus.QUEUED);

            return ticketRepository.save(ticket);
        }

        // 4. Analyze ticket
        TicketAnalysisResult analysis =
                analyzerService.analyze(ticket);

        ticket.setCategory(analysis.getCategory());
        ticket.setResolvedPriority(analysis.getPriority());
        ticket.setAiConfidence(analysis.getConfidence());

        ticket.setManualReviewRequired(
                analysis.getConfidence() < 0.80
        );

        // 5. Handle manual review
        if (ticket.getManualReviewRequired()) {

            ticket.setStatus(TicketStatus.NEEDS_REVIEW);

        } else {

            // 6. Assign eligible agent
            SupportAgent agent =
                    assignmentService.assignAgent(
                            analysis.getRequiredLevel()
                    );

            if (agent != null) {

                ticket.setAssignedAgent(agent);
                ticket.setStatus(TicketStatus.ASSIGNED);
                ticket.setAssignedAt(LocalDateTime.now());

            } else {

                ticket.setStatus(TicketStatus.QUEUED);
            }
        }

        // 7. Save final ticket
        return ticketRepository.save(ticket);
    }


    // =========================
    // START TICKET
    // ASSIGNED → IN_PROGRESS
    // =========================

    @PutMapping("/{ticketId}/start")
    public Ticket startTicket(
            @PathVariable Long ticketId
    ) {

        return lifecycleService.startTicket(ticketId);
    }


    // =========================
    // RESOLVE TICKET
    // IN_PROGRESS → RESOLVED
    // =========================

    @PutMapping("/{ticketId}/resolve")
    public Ticket resolveTicket(
            @PathVariable Long ticketId
    ) {

        return lifecycleService.resolveTicket(ticketId);
    }


    // =========================
    // CLOSE TICKET
    // RESOLVED → CLOSED
    // =========================

    @PutMapping("/{ticketId}/close")
    public Ticket closeTicket(
            @PathVariable Long ticketId
    ) {

        return lifecycleService.closeTicket(ticketId);
    }
    // =========================
// GET ALL TICKETS
// =========================

    @GetMapping
    public java.util.List<Ticket> getAllTickets() {

        return ticketRepository.findAll();
    }


// =========================
// GET TICKET BY ID
// =========================

    @GetMapping("/{ticketId}")
    public Ticket getTicketById(
            @PathVariable Long ticketId
    ) {

        return ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Ticket not found with id: " + ticketId
                        )
                );
    }


// =========================
// GET TICKETS BY STATUS
// =========================

    @GetMapping("/status/{status}")
    public java.util.List<Ticket> getTicketsByStatus(
            @PathVariable TicketStatus status
    ) {

        return ticketRepository.findByStatus(status);
    }


// =========================
// GET DUPLICATE TICKETS
// =========================

    @GetMapping("/duplicates")
    public java.util.List<Ticket> getDuplicateTickets() {

        return ticketRepository.findByDuplicateTrue();
    }
    // =========================
// GET DASHBOARD STATISTICS
// =========================

    @GetMapping("/statistics")
    public TicketStatisticsResponse getStatistics() {

        return new TicketStatisticsResponse(
                ticketRepository.count(),
                ticketRepository.countByStatus(TicketStatus.QUEUED),
                ticketRepository.countByStatus(TicketStatus.ASSIGNED),
                ticketRepository.countByStatus(TicketStatus.IN_PROGRESS),
                ticketRepository.countByStatus(TicketStatus.NEEDS_REVIEW),
                ticketRepository.countByStatus(TicketStatus.RESOLVED),
                ticketRepository.countByStatus(TicketStatus.CLOSED),
                ticketRepository.countByDuplicateTrue()
        );
    }
}