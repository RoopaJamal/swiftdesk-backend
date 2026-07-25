package com.swiftdesk.agent.repository;

import com.swiftdesk.agent.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SupportAgentRepository extends JpaRepository<SupportAgent, Long> {

    Optional<SupportAgent> findByAgentCode(String agentCode);

    List<SupportAgent> findByStatus(AgentStatus status);
}