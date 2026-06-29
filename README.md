# coursereg

A Spring Boot REST API for managing course registrations — students, teachers, and courses with enrollment tracking.

**Stack:** Spring Boot 4.1.0 · Java 25 · PostgreSQL · Spring Data JPA · Lombok

## Prerequisites

- Java 25
- Docker (for PostgreSQL via Docker Compose)
- [just](https://github.com/casey/just) (optional, for the Justfile shortcuts)

## Running

```bash
just run
# or
./mvnw spring-boot:run
```

Spring Boot automatically starts the PostgreSQL container defined in `compose.yaml` via the `spring-boot-docker-compose` dependency.

## API

Base URL: `http://localhost:8080`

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

## Development

```bash
just test       # run all tests
just build      # compile and package (skips tests)
just clean      # clean build artifacts
```
