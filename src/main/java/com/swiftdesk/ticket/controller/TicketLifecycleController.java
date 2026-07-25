package com.swiftdesk.ticket.controller;

import com.swiftdesk.ticket.entity.Ticket;
import com.swiftdesk.ticket.service.TicketLifecycleService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/tickets")
public class TicketLifecycleController {

    private final TicketLifecycleService lifecycleService;

    public TicketLifecycleController(
            TicketLifecycleService lifecycleService
    ) {
        this.lifecycleService = lifecycleService;
    }

    @PatchMapping("/{id}/start")
    public Ticket startTicket(@PathVariable Long id) {

        return lifecycleService.startTicket(id);
    }

    @PatchMapping("/{id}/resolve")
    public Ticket resolveTicket(@PathVariable Long id) {

        return lifecycleService.resolveTicket(id);
    }

    @PatchMapping("/{id}/close")
    public Ticket closeTicket(@PathVariable Long id) {

        return lifecycleService.closeTicket(id);
    }
}