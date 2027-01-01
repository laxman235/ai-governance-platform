package com.aigovernance.platform.governance.domain;

/** Outcomes supported by the deterministic governance policy evaluator. */
public enum PolicyOutcome {
    ALLOW(0),
    REDACT(1),
    REQUIRE_APPROVAL(2),
    BLOCK(3);

    private final int precedence;

    PolicyOutcome(int precedence) {
        this.precedence = precedence;
    }

    public int precedence() {
        return precedence;
    }
}
