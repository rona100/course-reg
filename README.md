# coursereg

A Spring Boot REST API for managing course registrations — students, teachers, and courses with enrollment tracking.

**Stack:** Spring Boot 4.1.0 · Java 25 · PostgreSQL · Spring Data JPA · Lombok · springdoc-openapi

## Prerequisites

- Java 25
- Docker (required for `dev` and `prod` profiles)
- [just](https://github.com/casey/just) (optional — wraps the commands below)

## Profiles

| Profile | Database | Compose file | Use case |
|---------|----------|--------------|----------|
| `dev` | PostgreSQL on `localhost:5432` | `compose-dev.yaml` (auto-started) | local development |
| `test` | H2 in-memory | none | `./mvnw test` / CI |
| `prod` | PostgreSQL via service name `postgres` | `compose-prod.yaml` (app + DB) | production / Docker |

## Running

### Dev

Starts the app on the host. Spring Boot automatically launches the `compose-dev.yaml` Postgres container.

```bash
just dev
# or
./mvnw spring-boot:run -Dspring-boot.run.profiles=dev
```

### Test

Runs all tests against an H2 in-memory database. No Docker needed.

```bash
just test
# or
./mvnw test
```

### Prod

Builds the Docker image and starts the full stack (app + Postgres).

```bash
# Required env vars
export POSTGRES_USER=myuser
export POSTGRES_PASSWORD=secret
export POSTGRES_DB=coursereg

just prod-up
# or
docker compose -f compose-prod.yaml up --build
```

Tear down:

```bash
just prod-down
# or
docker compose -f compose-prod.yaml down
```

## Environment variables (prod)

| Variable | Description | Default |
|----------|-------------|---------|
| `POSTGRES_USER` | Database username | required |
| `POSTGRES_PASSWORD` | Database password | required |
| `POSTGRES_DB` | Database name | `coursereg` |

## Just commands

| Command | Description |
|---------|-------------|
| `just dev` | Run app locally with dev profile |
| `just test` | Run all tests (H2) |
| `just prod-up` | Build image and start full Docker stack |
| `just prod-down` | Stop and remove the Docker stack |
| `just build` | Package the JAR (skip tests) |
| `just clean` | Clean build artifacts |

## API

Base URL: `http://localhost:8080`

Interactive docs (Swagger UI) and the raw OpenAPI spec are available once the app is running:

| URL | Description |
|-----|-------------|
| `http://localhost:8080/swagger-ui.html` | Swagger UI — browse and try endpoints interactively |
| `http://localhost:8080/v3/api-docs` | OpenAPI 3 spec (JSON) |

### Students

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/students` | Create a student |
| `GET` | `/students/{id}` | Get student by ID |
| `GET` | `/students/{id}/courses` | List courses a student is enrolled in |
| `POST` | `/students/{id}/courses/{courseId}` | Enroll student in a course |
| `DELETE` | `/students/{id}/courses/{courseId}` | Unenroll student from a course |

### Courses

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/courses` | Create a course (body: `{ "name": "...", "teacherId": 1 }`) |
| `GET` | `/courses` | List all courses |
| `GET` | `/courses/{id}` | Get course by ID |

### Teachers

| Method | Path | Description |
|--------|------|-------------|
| `POST` | `/teachers` | Create a teacher |
| `GET` | `/teachers` | List all teachers |
| `GET` | `/teachers/{id}` | Get teacher by ID |
