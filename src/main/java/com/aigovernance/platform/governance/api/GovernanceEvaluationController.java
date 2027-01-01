package com.aigovernance.platform.governance.api;

import com.aigovernance.platform.governance.service.GovernanceEvaluationService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/governance")
public class GovernanceEvaluationController {

    private final GovernanceEvaluationService service;

    public GovernanceEvaluationController(GovernanceEvaluationService service) {
        this.service = service;
    }

    @PostMapping("/evaluate")
    public GovernanceDecisionResponse evaluate(@Valid @RequestBody EvaluateGovernanceRequest request) {
        return service.evaluate(request);
    }
}
