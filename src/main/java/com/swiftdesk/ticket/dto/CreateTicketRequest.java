package com.swiftdesk.ticket.dto;

import com.swiftdesk.ticket.entity.TicketPriority;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateTicketRequest {

    @NotBlank
    private String externalRef;

    @NotBlank
    private String customerName;

    @NotBlank
    @Email
    private String customerEmail;

    @NotBlank
    private String subject;

    @NotBlank
    private String description;

    private TicketPriority customerPriority;
}