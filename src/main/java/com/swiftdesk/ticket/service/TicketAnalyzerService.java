package com.swiftdesk.ticket.service;

import com.swiftdesk.agent.entity.SupportLevel;
import com.swiftdesk.ticket.dto.TicketAnalysisResult;
import com.swiftdesk.ticket.entity.Ticket;
import com.swiftdesk.ticket.entity.TicketCategory;
import com.swiftdesk.ticket.entity.TicketPriority;
import org.springframework.stereotype.Service;

@Service
public class TicketAnalyzerService {

    public TicketAnalysisResult analyze(Ticket ticket) {

        String text = (
                ticket.getSubject() + " " +
                        ticket.getDescription()
        ).toLowerCase();

        TicketCategory category;
        TicketPriority priority;
        SupportLevel requiredLevel;
        double confidence;
        boolean suspicious;

        if (containsAny(text,
                "hacked",
                "unauthorized",
                "fraud",
                "stolen",
                "security")) {

            category = TicketCategory.SECURITY;
            priority = TicketPriority.HIGH;
            requiredLevel = SupportLevel.L3;
            confidence = 0.96;
            suspicious = false;

        } else if (containsAny(text,
                "charged",
                "payment",
                "refund",
                "invoice",
                "billing")) {

            category = TicketCategory.BILLING;
            priority = TicketPriority.HIGH;
            requiredLevel = SupportLevel.L2;
            confidence = 0.93;
            suspicious = false;

        } else if (containsAny(text,
                "error",
                "bug",
                "crash",
                "not working",
                "failed")) {

            category = TicketCategory.TECHNICAL;
            priority = TicketPriority.MEDIUM;
            requiredLevel = SupportLevel.L2;
            confidence = 0.91;
            suspicious = false;

        } else if (containsAny(text,
                "password",
                "login",
                "sign in",
                "account")) {

            category = TicketCategory.ACCOUNT;
            priority = TicketPriority.MEDIUM;
            requiredLevel = SupportLevel.L1;
            confidence = 0.89;
            suspicious = false;

        } else {

            category = TicketCategory.GENERAL;
            priority = TicketPriority.LOW;
            requiredLevel = SupportLevel.L1;
            confidence = 0.70;
            suspicious = false;
        }

        return TicketAnalysisResult.builder()
                .category(category)
                .priority(priority)
                .requiredLevel(requiredLevel)
                .confidence(confidence)
                .suspicious(suspicious)
                .reasoning("Classification based on ticket subject and description")
                .build();
    }

    private boolean containsAny(String text, String... keywords) {

        for (String keyword : keywords) {
            if (text.contains(keyword)) {
                return true;
            }
        }

        return false;
    }
}