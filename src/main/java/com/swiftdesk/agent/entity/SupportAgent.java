package com.swiftdesk.agent.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "support_agents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SupportAgent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "agent_code", unique = true, nullable = false)
    private String agentCode;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String email;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SupportLevel level;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AgentStatus status;

    @Column(nullable = false)
    private Integer activeTickets;

    @Column(nullable = false)
    private Integer maxCapacity;
}