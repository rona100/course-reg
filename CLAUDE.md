# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Commands

```bash
# Build
./mvnw clean package

# Run
./mvnw spring-boot:run

# Run all tests
./mvnw test

# Run a single test class
./mvnw test -Dtest=BasicCrudApplicationTests

# Skip tests during build
./mvnw clean package -DskipTests
```

## Architecture

Spring Boot 4.1.0 / Java 25 REST CRUD application. The package root is `com.ron.basic_crud`.

**Layered structure** (standard Spring convention, to be built out):
- `entity/` — JPA entities (Lombok `@Data`/`@Builder` for boilerplate)
- `repository/` — Spring Data JPA interfaces extending `JpaRepository`
- `service/` — business logic as `@Service` beans
- `controller/` — `@RestController` classes handling HTTP routes

**Database**: Currently H2 in-memory (`jdbc:h2:mem:testdb`). H2 console is enabled at `/h2-console`. PostgreSQL config is commented out in `application.yml` and a Postgres service is defined in `compose.yaml` — switch to it by uncommenting the PostgreSQL datasource block and the `postgresql` Maven dependency in `pom.xml`. The `spring-boot-docker-compose` dependency automatically starts `compose.yaml` services when running locally.

**Test stack**: `spring-boot-starter-data-jpa-test` and `spring-boot-starter-webmvc-test` — use `@DataJpaTest` for repository layer tests and `@WebMvcTest` for controller slice tests.
