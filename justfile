default: dev

# dev — run locally; postgres auto-started via compose-dev.yaml
dev:
    ./mvnw spring-boot:run -Dspring-boot.run.profiles=dev

# test — run all tests against H2 in-memory
test:
    ./mvnw test

# prod — build image and start full stack (app + postgres)
prod-up:
    docker compose -f compose-prod.yaml up --build

# prod — tear down the full stack
prod-down:
    docker compose -f compose-prod.yaml down

# build jar without running tests
build:
    ./mvnw clean package -DskipTests

# clean build artifacts
clean:
    ./mvnw clean
