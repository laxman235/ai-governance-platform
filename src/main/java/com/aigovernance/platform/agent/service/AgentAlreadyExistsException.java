package com.aigovernance.platform.agent.service;

public class AgentAlreadyExistsException extends RuntimeException {
    public AgentAlreadyExistsException(String message) { super(message); }
}
