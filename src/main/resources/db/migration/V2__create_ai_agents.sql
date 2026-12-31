CREATE TABLE ai_agents (
    id UUID PRIMARY KEY,
    organization_id UUID NOT NULL,
    name VARCHAR(150) NOT NULL,
    description VARCHAR(1000),
    provider VARCHAR(50) NOT NULL,
    model_name VARCHAR(120) NOT NULL,
    status VARCHAR(20) NOT NULL DEFAULT 'PENDING',
    created_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMPTZ NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT chk_ai_agents_status CHECK (status IN ('PENDING', 'ACTIVE', 'SUSPENDED', 'RETIRED'))
);

CREATE UNIQUE INDEX uk_ai_agents_org_name_ci ON ai_agents (organization_id, LOWER(name));
CREATE INDEX idx_ai_agents_org_created ON ai_agents (organization_id, created_at DESC);
CREATE INDEX idx_ai_agents_org_status ON ai_agents (organization_id, status);
