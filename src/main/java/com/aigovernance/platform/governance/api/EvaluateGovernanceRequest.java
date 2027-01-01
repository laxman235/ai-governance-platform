package com.aigovernance.platform.governance.api;

import com.aigovernance.platform.governance.domain.PolicyOutcome;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

/** Outcomes produced by the policies applicable to a single action. */
public record EvaluateGovernanceRequest(
        @NotEmpty List<@NotNull PolicyOutcome> policyOutcomes
) {
}
