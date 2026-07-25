package com.swiftdesk.assignment.service;

import com.swiftdesk.agent.entity.*;
import com.swiftdesk.agent.repository.SupportAgentRepository;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class AssignmentService {

    private final SupportAgentRepository agentRepository;

    public AssignmentService(SupportAgentRepository agentRepository) {
        this.agentRepository = agentRepository;
    }

    public SupportAgent assignAgent(SupportLevel requiredLevel) {

        List<SupportAgent> eligibleAgents =
                agentRepository.findByStatus(AgentStatus.AVAILABLE)
                        .stream()
                        .filter(agent ->
                                agent.getLevel().getRank() >= requiredLevel.getRank())
                        .filter(agent ->
                                agent.getActiveTickets() < agent.getMaxCapacity())
                        .sorted(Comparator
                                .comparing(SupportAgent::getActiveTickets)
                                .thenComparing(agent ->
                                        agent.getLevel().getRank()))
                        .toList();

        if (eligibleAgents.isEmpty()) {
            return null;
        }

        SupportAgent selectedAgent = eligibleAgents.get(0);

        selectedAgent.setActiveTickets(
                selectedAgent.getActiveTickets() + 1
        );

        return agentRepository.save(selectedAgent);
    }
}