package com.swiftdesk.agent.controller;

import com.swiftdesk.agent.entity.AgentStatus;
import com.swiftdesk.agent.entity.SupportAgent;
import com.swiftdesk.agent.repository.SupportAgentRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/agents")
@CrossOrigin(origins = "http://localhost:5173")
public class SupportAgentController {

    private final SupportAgentRepository agentRepository;

    public SupportAgentController(
            SupportAgentRepository agentRepository
    ) {
        this.agentRepository = agentRepository;
    }

    // GET ALL AGENTS
    @GetMapping
    public List<SupportAgent> getAllAgents() {
        return agentRepository.findAll();
    }

    // GET AGENT BY ID
    @GetMapping("/{id}")
    public SupportAgent getAgentById(
            @PathVariable Long id
    ) {

        return agentRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Agent not found with id: " + id
                        )
                );
    }

    // GET AGENTS BY STATUS
    @GetMapping("/status/{status}")
    public List<SupportAgent> getAgentsByStatus(
            @PathVariable AgentStatus status
    ) {

        return agentRepository.findByStatus(status);
    }
}