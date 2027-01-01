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
      +-- Agent Registry (implemented)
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

Foundation bootstrap and the first Agent Registry milestone are implemented.

### Agent Registry API

All endpoints are under `/api/v1/agents`.

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/agents` | Register an agent (starts in PENDING) |
| GET | `/api/v1/agents?organizationId={uuid}` | List agents for an organization |
| GET | `/api/v1/agents/{agentId}?organizationId={uuid}` | Get an agent within an organization |
| PATCH | `/api/v1/agents/{agentId}/status` | Change lifecycle status |

Registration requires `organizationId`, `name`, `provider`, and `modelName`. Duplicate names are rejected within an organization (case-insensitive). Retired agents cannot be reactivated.

**Security note:** organization IDs are explicit request fields in this initial milestone. Authentication and deriving tenant identity from a trusted security principal are not implemented yet; do not expose these endpoints to untrusted networks until the Identity/Security milestone is complete.

Policy evaluation, risk scoring, approvals, execution authorization, audit events, Kafka integration, and provider adapters are planned for subsequent milestones.


### Validation error responses

Invalid agent registration or status-change payloads return HTTP 400 with a stable JSON error shape. Bean-validation failures include a `fieldErrors` object keyed by request field; malformed or unreadable JSON receives a safe generic message. Clients should use the HTTP status and field names rather than parse framework exception details.
