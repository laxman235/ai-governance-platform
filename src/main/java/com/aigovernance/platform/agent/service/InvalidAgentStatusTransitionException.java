package com.aigovernance.platform.agent.service;

public class InvalidAgentStatusTransitionException extends RuntimeException {
    public InvalidAgentStatusTransitionException(String message) { super(message); }
}
