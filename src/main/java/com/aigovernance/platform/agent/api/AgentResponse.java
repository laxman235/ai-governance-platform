package com.aigovernance.platform.agent.api;

import com.aigovernance.platform.agent.domain.AgentStatus;
import com.aigovernance.platform.agent.domain.AiAgent;

import java.time.Instant;
import java.util.UUID;

public record AgentResponse(
        UUID id,
        UUID organizationId,
        String name,
        String description,
        String provider,
        String modelName,
        AgentStatus status,
        Instant createdAt,
        Instant updatedAt
) {
    public static AgentResponse from(AiAgent agent) {
        return new AgentResponse(agent.getId(), agent.getOrganizationId(), agent.getName(),
                agent.getDescription(), agent.getProvider(), agent.getModelName(),
                agent.getStatus(), agent.getCreatedAt(), agent.getUpdatedAt());
    }
}
