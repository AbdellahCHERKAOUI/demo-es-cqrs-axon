# demo-es-cqrs-axon

A demo project showing **Event Sourcing** and **CQRS** with **Axon Framework** and **Spring Boot**.

## About

Instead of storing only the current state of an entity, this project stores every change as an immutable **event**. The current state is rebuilt by replaying those events. Writes (commands) and reads (queries) are handled by separate models.

## Concepts

| Concept | Description |
|---|---|
| **Command** | An intention to change the system (e.g. `CreateAccountCommand`) |
| **Aggregate** | Validates commands and emits events |
| **Event** | An immutable fact that happened; the source of truth |
| **Event Store** | Stores all events (Axon Server) |
| **Projection** | Read model built from events, to serve queries |
| **Query** | A request to read data from a projection |

```
Client ──► Command ──► Aggregate ──► Event ──► Event Store
                                       │
                                       ▼
Client ◄── Query ◄── Projection (read model)
```

## Tech Stack

- Java
- Spring Boot
- Axon Framework
- Maven (Maven Wrapper included)
- Docker Compose

## Prerequisites

- JDK 17 or later
- Docker and Docker Compose

## Getting Started

### 1. Clone the repository

```bash
git clone https://github.com/AbdellahCHERKAOUI/demo-es-cqrs-axon.git
cd demo-es-cqrs-axon
```

### 2. Start the infrastructure

```bash
docker compose up -d
```

### 3. Run the application

Linux / macOS:

```bash
./mvnw spring-boot:run
```

Windows (PowerShell):

```powershell
.\mvnw.cmd spring-boot:run
```

### 4. Run the tests

```bash
./mvnw test
```

## Project Structure

```
src/main/java/com/demoescqrsaxon
├── DemoEsCqrsAxonApplication.java
└── ...   # commands, events, aggregates, queries, projections
```

## Configuration

Application settings are in `src/main/resources/application.properties`.

> Do not commit secrets (passwords, API keys). Use environment variables or a local, git-ignored properties file instead.

## Author

**Abdellah Cherkaoui**: [GitHub](https://github.com/AbdellahCHERKAOUI)

## Roadmap

- [ ] Add Account Aggregate
- [ ] Add Query Handlers