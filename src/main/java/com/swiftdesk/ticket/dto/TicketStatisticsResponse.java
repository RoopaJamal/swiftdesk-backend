package com.swiftdesk.ticket.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TicketStatisticsResponse {

    private long totalTickets;
    private long queuedTickets;
    private long assignedTickets;
    private long inProgressTickets;
    private long needsReviewTickets;
    private long resolvedTickets;
    private long closedTickets;
    private long duplicateTickets;
}