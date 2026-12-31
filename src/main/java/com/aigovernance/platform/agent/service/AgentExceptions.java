package com.aigovernance.platform.agent.service;

class AgentNotFoundException extends RuntimeException {
    AgentNotFoundException(String message) { super(message); }
}

class AgentAlreadyExistsException extends RuntimeException {
    AgentAlreadyExistsException(String message) { super(message); }
}

class InvalidAgentStatusTransitionException extends RuntimeException {
    InvalidAgentStatusTransitionException(String message) { super(message); }
}
