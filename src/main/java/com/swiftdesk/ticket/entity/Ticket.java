package com.swiftdesk.ticket.entity;

import com.swiftdesk.agent.entity.SupportAgent;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "tickets")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ticket {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String ticketNumber;

    @Column(unique = true)
    private String externalRef;

    private String customerName;

    private String customerEmail;

    @Column(nullable = false)
    private String subject;

    @Column(columnDefinition = "TEXT", nullable = false)
    private String description;

    @Enumerated(EnumType.STRING)
    private TicketPriority customerPriority;

    @Enumerated(EnumType.STRING)
    private TicketPriority resolvedPriority;

    @Enumerated(EnumType.STRING)
    private TicketCategory category;

    private String language;

    private Double aiConfidence;

    private Boolean manualReviewRequired;

    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    @ManyToOne
    @JoinColumn(name = "assigned_agent_id")
    private SupportAgent assignedAgent;

    private LocalDateTime createdAt;

    private LocalDateTime assignedAt;

    private LocalDateTime resolvedAt;

    private LocalDateTime closedAt;

    private Boolean duplicate;

    @ManyToOne
    @JoinColumn(name = "duplicate_of_id")
    private Ticket duplicateOf;
}