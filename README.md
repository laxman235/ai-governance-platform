# AI Governance Platform

An enterprise AI governance control plane for registering AI agents, evaluating policies and risk, routing sensitive actions for human approval, and maintaining an auditable execution history.

## Product decisions

- Deployment: Local-first
- Scope: Enterprise
- Governance mode: Human approval for actions that require it
- AI integration: Multi-provider (provider adapters will be added in a later phase)
- Initial implementation: Modular Spring Boot application, designed to evolve into independently deployable services

## Technology stack

- Java 21
- Spring Boot 3.3.4
- Maven
- PostgreSQL 17
- Flyway database migrations
- Docker Compose
- Spring Boot Actuator

## Run locally

### 1. Start PostgreSQL

```bash
docker compose up -d postgres
```

### 2. Run the application

Requires JDK 21 and Maven.

```bash
mvn spring-boot:run
```

The application starts on http://localhost:8080.

### 3. Check application health

```bash
curl http://localhost:8080/api/v1/health
```

Expected response shape:

```json
{
  "status": "UP",
  "service": "ai-governance-platform",
  "timestamp": "generated-at-request-time"
}
```

### 4. Run tests

```bash
mvn test
```

## Configuration

The following environment variables can override local defaults:

| Variable | Default |
|---|---|
| DB_URL | jdbc:postgresql://localhost:5432/ai_governance |
| DB_USERNAME | governance |
| DB_PASSWORD | governance_dev |
| SERVER_PORT | 8080 |

The credentials in this file are for local development only. Do not reuse them in shared or production environments.

## Initial architecture

```text
Client / AI Agent
      |
      v
Spring Boot API
      |
      +-- Health API
      +-- Agent Registry (planned)
      +-- Policy Engine (planned)
      +-- Risk Engine (planned)
      +-- Approval Workflow (planned)
      +-- Audit Trail (planned)
      |
      v
PostgreSQL
  +-- Flyway-managed schema
```

## Governance safety invariant

A hard policy violation must never be overridden by a human approval. Approval is only available for actions whose policy outcome explicitly permits an approval path.

## Development status

Foundation bootstrap is in progress. Agent registration, identity, policy evaluation, risk scoring, approvals, execution authorization, audit events, Kafka integration, and provider adapters are planned for subsequent milestones.
