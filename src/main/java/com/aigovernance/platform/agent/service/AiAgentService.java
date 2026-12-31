package com.aigovernance.platform.agent.service;

import com.aigovernance.platform.agent.api.AgentResponse;
import com.aigovernance.platform.agent.api.ChangeAgentStatusRequest;
import com.aigovernance.platform.agent.api.CreateAgentRequest;
import com.aigovernance.platform.agent.domain.AgentStatus;
import com.aigovernance.platform.agent.domain.AiAgent;
import com.aigovernance.platform.agent.repository.AiAgentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
public class AiAgentService {

    private final AiAgentRepository repository;

    public AiAgentService(AiAgentRepository repository) {
        this.repository = repository;
    }

    public AgentResponse register(CreateAgentRequest request) {
        if (repository.existsByOrganizationIdAndNameIgnoreCase(request.organizationId(), request.name())) {
            throw new AgentAlreadyExistsException("An agent with this name already exists in the organization");
        }
        AiAgent agent = new AiAgent(request.organizationId(), request.name().trim(),
                request.description(), request.provider().trim(), request.modelName().trim());
        return AgentResponse.from(repository.save(agent));
    }

    @Transactional(readOnly = true)
    public List<AgentResponse> list(UUID organizationId) {
        return repository.findAllByOrganizationIdOrderByCreatedAtDesc(organizationId)
                .stream().map(AgentResponse::from).toList();
    }

    @Transactional(readOnly = true)
    public AgentResponse get(UUID organizationId, UUID agentId) {
        return AgentResponse.from(findAgent(organizationId, agentId));
    }

    public AgentResponse changeStatus(ChangeAgentStatusRequest request, UUID agentId) {
        AiAgent agent = findAgent(request.organizationId(), agentId);
        AgentStatus current = agent.getStatus();
        AgentStatus next = request.status();

        boolean allowed = switch (current) {
            case PENDING -> next == AgentStatus.ACTIVE || next == AgentStatus.SUSPENDED || next == AgentStatus.RETIRED;
            case ACTIVE -> next == AgentStatus.SUSPENDED || next == AgentStatus.RETIRED;
            case SUSPENDED -> next == AgentStatus.ACTIVE || next == AgentStatus.RETIRED;
            case RETIRED -> false;
        };
        if (!allowed) {
            throw new InvalidAgentStatusTransitionException(
                    "Cannot change agent status from " + current + " to " + next);
        }
        agent.changeStatus(next);
        return AgentResponse.from(repository.save(agent));
    }

    private AiAgent findAgent(UUID organizationId, UUID agentId) {
        return repository.findByIdAndOrganizationId(agentId, organizationId)
                .orElseThrow(() -> new AgentNotFoundException("Agent not found"));
    }
}
