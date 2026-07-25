package com.swiftdesk.ticket.dto;

import com.swiftdesk.agent.entity.SupportLevel;
import com.swiftdesk.ticket.entity.TicketCategory;
import com.swiftdesk.ticket.entity.TicketPriority;
import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class TicketAnalysisResult {

    private TicketCategory category;

    private TicketPriority priority;

    private SupportLevel requiredLevel;

    private Double confidence;

    private Boolean suspicious;

    private String reasoning;
}