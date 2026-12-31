package com.aigovernance.platform.agent.api;

import com.aigovernance.platform.agent.domain.AgentStatus;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record ChangeAgentStatusRequest(
        @NotNull UUID organizationId,
        @NotNull AgentStatus status
) {
}
