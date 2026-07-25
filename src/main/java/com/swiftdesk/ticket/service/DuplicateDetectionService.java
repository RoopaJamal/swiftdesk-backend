package com.swiftdesk.ticket.service;

import com.swiftdesk.ticket.entity.Ticket;
import com.swiftdesk.ticket.repository.TicketRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DuplicateDetectionService {

    private final TicketRepository ticketRepository;

    public DuplicateDetectionService(TicketRepository ticketRepository) {
        this.ticketRepository = ticketRepository;
    }

    public Ticket findDuplicate(Ticket newTicket) {

        List<Ticket> previousTickets =
                ticketRepository.findAllByCustomerEmail(
                        newTicket.getCustomerEmail()
                );

        String newSubject =
                newTicket.getSubject().toLowerCase();

        String newDescription =
                newTicket.getDescription().toLowerCase();

        for (Ticket previousTicket : previousTickets) {

            String oldSubject =
                    previousTicket.getSubject().toLowerCase();

            String oldDescription =
                    previousTicket.getDescription().toLowerCase();

            boolean sameSubject =
                    newSubject.equals(oldSubject);

            boolean similarDescription =
                    newDescription.contains(oldDescription)
                            || oldDescription.contains(newDescription);

            if (sameSubject || similarDescription) {
                return previousTicket;
            }
        }

        return null;
    }
}