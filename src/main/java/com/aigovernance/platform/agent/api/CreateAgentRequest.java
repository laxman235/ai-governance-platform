package com.aigovernance.platform.agent.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

public record CreateAgentRequest(
        @NotNull UUID organizationId,
        @NotBlank @Size(max = 150) String name,
        @Size(max = 1000) String description,
        @NotBlank @Size(max = 50) String provider,
        @NotBlank @Size(max = 120) String modelName
) {
}
