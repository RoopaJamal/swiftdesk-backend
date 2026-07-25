package com.swiftdesk.agent.config;

import com.swiftdesk.agent.entity.*;
import com.swiftdesk.agent.repository.SupportAgentRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner loadAgents(SupportAgentRepository repository) {
        return args -> {

            if (repository.count() > 0) {
                return;
            }

            repository.save(SupportAgent.builder()
                    .agentCode("A-101")
                    .name("Priya")
                    .email("priya@swiftdesk.com")
                    .level(SupportLevel.L1)
                    .status(AgentStatus.AVAILABLE)
                    .activeTickets(0)
                    .maxCapacity(5)
                    .build());

            repository.save(SupportAgent.builder()
                    .agentCode("A-102")
                    .name("Arun")
                    .email("arun@swiftdesk.com")
                    .level(SupportLevel.L1)
                    .status(AgentStatus.AVAILABLE)
                    .activeTickets(2)
                    .maxCapacity(5)
                    .build());

            repository.save(SupportAgent.builder()
                    .agentCode("A-103")
                    .name("Meena")
                    .email("meena@swiftdesk.com")
                    .level(SupportLevel.L1)
                    .status(AgentStatus.OFFLINE)
                    .activeTickets(0)
                    .maxCapacity(5)
                    .build());

            repository.save(SupportAgent.builder()
                    .agentCode("B-201")
                    .name("Karthik")
                    .email("karthik@swiftdesk.com")
                    .level(SupportLevel.L2)
                    .status(AgentStatus.AVAILABLE)
                    .activeTickets(1)
                    .maxCapacity(4)
                    .build());

            repository.save(SupportAgent.builder()
                    .agentCode("B-202")
                    .name("Divya")
                    .email("divya@swiftdesk.com")
                    .level(SupportLevel.L2)
                    .status(AgentStatus.AVAILABLE)
                    .activeTickets(3)
                    .maxCapacity(4)
                    .build());

            repository.save(SupportAgent.builder()
                    .agentCode("C-301")
                    .name("Vikram")
                    .email("vikram@swiftdesk.com")
                    .level(SupportLevel.L3)
                    .status(AgentStatus.AVAILABLE)
                    .activeTickets(1)
                    .maxCapacity(3)
                    .build());

            repository.save(SupportAgent.builder()
                    .agentCode("C-302")
                    .name("Anjali")
                    .email("anjali@swiftdesk.com")
                    .level(SupportLevel.L3)
                    .status(AgentStatus.BUSY)
                    .activeTickets(3)
                    .maxCapacity(3)
                    .build());

            System.out.println("✅ Support agents loaded");
        };
    }
}