package com.aigovernance.platform.agent.api;

import com.aigovernance.platform.agent.service.AiAgentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/agents")
public class AiAgentController {

    private final AiAgentService service;

    public AiAgentController(AiAgentService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AgentResponse register(@Valid @RequestBody CreateAgentRequest request) {
        return service.register(request);
    }

    @GetMapping
    public List<AgentResponse> list(@RequestParam UUID organizationId) {
        return service.list(organizationId);
    }

    @GetMapping("/{agentId}")
    public AgentResponse get(@RequestParam UUID organizationId, @PathVariable UUID agentId) {
        return service.get(organizationId, agentId);
    }

    @PatchMapping("/{agentId}/status")
    public AgentResponse changeStatus(@PathVariable UUID agentId,
                                      @Valid @RequestBody ChangeAgentStatusRequest request) {
        return service.changeStatus(request, agentId);
    }
}
