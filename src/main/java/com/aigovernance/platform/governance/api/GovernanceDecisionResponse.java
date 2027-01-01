package com.aigovernance.platform.governance.api;

import com.aigovernance.platform.governance.domain.PolicyOutcome;

public record GovernanceDecisionResponse(
        PolicyOutcome decision,
        boolean approvalRequired,
        boolean executionAllowed
) {
}
