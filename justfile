default: run

run:
    ./mvnw spring-boot:run

build:
    ./mvnw clean package -DskipTests

test:
    ./mvnw test

clean:
    ./mvnw clean
