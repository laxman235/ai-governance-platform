package com.aigovernance.platform.agent.repository;

import com.aigovernance.platform.agent.domain.AiAgent;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AiAgentRepository extends JpaRepository<AiAgent, UUID> {
    List<AiAgent> findAllByOrganizationIdOrderByCreatedAtDesc(UUID organizationId);
    Optional<AiAgent> findByIdAndOrganizationId(UUID id, UUID organizationId);
    boolean existsByOrganizationIdAndNameIgnoreCase(UUID organizationId, String name);
}
