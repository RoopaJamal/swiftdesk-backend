package com.swiftdesk.ticket.repository;

import com.swiftdesk.ticket.entity.Ticket;
import com.swiftdesk.ticket.entity.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {

    Optional<Ticket> findByExternalRef(String externalRef);

    Optional<Ticket> findByTicketNumber(String ticketNumber);

    List<Ticket> findByStatus(TicketStatus status);

    List<Ticket> findByDuplicateTrue();

    long countByStatus(TicketStatus status);

    long countByDuplicateTrue();

    // Used by DuplicateDetectionService
    List<Ticket> findAllByCustomerEmail(String customerEmail);
}