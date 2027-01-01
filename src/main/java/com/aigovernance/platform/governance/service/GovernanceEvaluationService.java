package com.aigovernance.platform.governance.service;

import com.aigovernance.platform.governance.api.EvaluateGovernanceRequest;
import com.aigovernance.platform.governance.api.GovernanceDecisionResponse;
import com.aigovernance.platform.governance.domain.PolicyOutcome;
import org.springframework.stereotype.Service;

@Service
public class GovernanceEvaluationService {

    public GovernanceDecisionResponse evaluate(EvaluateGovernanceRequest request) {
        PolicyOutcome decision = request.policyOutcomes().stream()
                .max(java.util.Comparator.comparingInt(PolicyOutcome::precedence))
                .orElseThrow();

        // A hard BLOCK is never converted into an approval request.
        return new GovernanceDecisionResponse(
                decision,
                decision == PolicyOutcome.REQUIRE_APPROVAL,
                decision != PolicyOutcome.BLOCK && decision != PolicyOutcome.REQUIRE_APPROVAL
        );
    }
}
