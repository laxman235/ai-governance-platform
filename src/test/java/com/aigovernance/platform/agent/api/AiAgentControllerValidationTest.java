package com.aigovernance.platform.agent.api;

import com.aigovernance.platform.agent.service.AiAgentService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(AiAgentController.class)
class AiAgentControllerValidationTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private AiAgentService service;

    @Test
    void registrationReturnsFieldErrorsForInvalidRequest() throws Exception {
        mockMvc.perform(post("/api/v1/agents")
                        .contentType("application/json")
                        .content("""
                                {
                                  "organizationId": "f3b7c4d8-3b0c-4e7b-a7e2-6b4f0c4d2a10",
                                  "name": " ",
                                  "provider": "",
                                  "modelName": "gpt-4o"
                                }
                                """))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.message").value("Request validation failed"))
                .andExpect(jsonPath("$.fieldErrors.name").exists())
                .andExpect(jsonPath("$.fieldErrors.provider").exists());
        }
    }
}
