package com.swiftdesk.ticket.service;

import com.swiftdesk.agent.entity.AgentStatus;
import com.swiftdesk.ticket.entity.Ticket;
import com.swiftdesk.ticket.entity.TicketStatus;
import com.swiftdesk.ticket.repository.TicketRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TicketLifecycleService {

    private final TicketRepository ticketRepository;

    public TicketLifecycleService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    @Transactional
    public Ticket startTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Ticket not found with id: " + ticketId
                        )
                );

        if (ticket.getStatus() != TicketStatus.ASSIGNED) {
            throw new IllegalStateException(
                    "Only ASSIGNED tickets can be started"
            );
        }

        ticket.setStatus(TicketStatus.IN_PROGRESS);

        return ticketRepository.save(ticket);
    }

    @Transactional
    public Ticket resolveTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Ticket not found with id: " + ticketId
                        )
                );

        if (ticket.getStatus() != TicketStatus.IN_PROGRESS) {
            throw new IllegalStateException(
                    "Only IN_PROGRESS tickets can be resolved"
            );
        }

        ticket.setStatus(TicketStatus.RESOLVED);
        ticket.setResolvedAt(LocalDateTime.now());

        return ticketRepository.save(ticket);
    }

    @Transactional
    public Ticket closeTicket(Long ticketId) {

        Ticket ticket = ticketRepository.findById(ticketId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Ticket not found with id: " + ticketId
                        )
                );

        if (ticket.getStatus() != TicketStatus.RESOLVED) {
            throw new IllegalStateException(
                    "Only RESOLVED tickets can be closed"
            );
        }

        ticket.setStatus(TicketStatus.CLOSED);
        ticket.setClosedAt(LocalDateTime.now());

        if (ticket.getAssignedAgent() != null) {

            var agent = ticket.getAssignedAgent();

            if (agent.getActiveTickets() > 0) {
                agent.setActiveTickets(
                        agent.getActiveTickets() - 1
                );
            }

            if (agent.getActiveTickets() < agent.getMaxCapacity()) {
                agent.setStatus(AgentStatus.AVAILABLE);
            }
        }

        return ticketRepository.save(ticket);
    }
}