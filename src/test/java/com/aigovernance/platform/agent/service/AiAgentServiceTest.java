package com.aigovernance.platform.agent.service;

import com.aigovernance.platform.agent.api.ChangeAgentStatusRequest;
import com.aigovernance.platform.agent.api.CreateAgentRequest;
import com.aigovernance.platform.agent.domain.AgentStatus;
import com.aigovernance.platform.agent.domain.AiAgent;
import com.aigovernance.platform.agent.repository.AiAgentRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AiAgentServiceTest {

    @Mock
    private AiAgentRepository repository;

    @InjectMocks
    private AiAgentService service;

    @Test
    void registerCreatesPendingAgent() {
        UUID organizationId = UUID.randomUUID();
        CreateAgentRequest request = new CreateAgentRequest(organizationId, "Support Bot",
                "Handles support requests", "OPENAI", "gpt-4o");
        when(repository.existsByOrganizationIdAndNameIgnoreCase(organizationId, "Support Bot"))
                .thenReturn(false);
        when(repository.save(any(AiAgent.class))).thenAnswer(invocation -> {
            AiAgent agent = invocation.getArgument(0);
            return agent;
        });

        var response = service.register(request);

        assertEquals(AgentStatus.PENDING, response.status());
        assertEquals(organizationId, response.organizationId());
        assertEquals("Support Bot", response.name());
        verify(repository).save(any(AiAgent.class));
    }

    @Test
    void rejectsDuplicateAgentNameWithinOrganization() {
        UUID organizationId = UUID.randomUUID();
        when(repository.existsByOrganizationIdAndNameIgnoreCase(organizationId, "Support Bot"))
                .thenReturn(true);

        assertThrows(AgentAlreadyExistsException.class, () -> service.register(
                new CreateAgentRequest(organizationId, "Support Bot", null, "OPENAI", "gpt-4o")));
        verify(repository, never()).save(any());
    }

    @Test
    void preventsReactivatingRetiredAgent() {
        UUID organizationId = UUID.randomUUID();
        UUID agentId = UUID.randomUUID();
        AiAgent retired = new AiAgent(organizationId, "Legacy Bot", null, "GEMINI", "gemini-2.0");
        retired.changeStatus(AgentStatus.RETIRED);
        when(repository.findByIdAndOrganizationId(agentId, organizationId)).thenReturn(Optional.of(retired));

        assertThrows(InvalidAgentStatusTransitionException.class, () -> service.changeStatus(
                new ChangeAgentStatusRequest(organizationId, AgentStatus.ACTIVE), agentId));
        verify(repository, never()).save(any());
    }
}
