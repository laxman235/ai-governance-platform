package com.aigovernance.platform.governance.service;

import com.aigovernance.platform.governance.api.EvaluateGovernanceRequest;
import com.aigovernance.platform.governance.domain.PolicyOutcome;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GovernanceEvaluationServiceTest {

    private final GovernanceEvaluationService service = new GovernanceEvaluationService();

    @Test
    void blockTakesPrecedenceOverEveryOtherOutcome() {
        var result = service.evaluate(new EvaluateGovernanceRequest(
                List.of(PolicyOutcome.ALLOW, PolicyOutcome.REDACT,
                        PolicyOutcome.REQUIRE_APPROVAL, PolicyOutcome.BLOCK)));

        assertEquals(PolicyOutcome.BLOCK, result.decision());
        assertFalse(result.approvalRequired());
        assertFalse(result.executionAllowed());
    }

    @Test
    void approvalOutcomeRequiresHumanReviewAndDoesNotAllowExecutionYet() {
        var result = service.evaluate(new EvaluateGovernanceRequest(
                List.of(PolicyOutcome.ALLOW, PolicyOutcome.REQUIRE_APPROVAL)));

        assertEquals(PolicyOutcome.REQUIRE_APPROVAL, result.decision());
        assertTrue(result.approvalRequired());
        assertFalse(result.executionAllowed());
    }

    @Test
    void redactTakesPrecedenceOverAllowAndCanProceed() {
        var result = service.evaluate(new EvaluateGovernanceRequest(
                List.of(PolicyOutcome.ALLOW, PolicyOutcome.REDACT)));

        assertEquals(PolicyOutcome.REDACT, result.decision());
        assertFalse(result.approvalRequired());
        assertTrue(result.executionAllowed());
    }

    @Test
    void allowIsReturnedWhenNoPolicyRequiresStricterOutcome() {
        var result = service.evaluate(new EvaluateGovernanceRequest(List.of(PolicyOutcome.ALLOW)));

        assertEquals(PolicyOutcome.ALLOW, result.decision());
        assertFalse(result.approvalRequired());
        assertTrue(result.executionAllowed());
    }
}
