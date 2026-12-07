# VegaCon Course Project


A conference application built step by step with Java and Spring Boot,
following Dan Vega's Spring Boot 4 Crash Course.


## Conference Schedule

Retrieve the conference name and its scheduled sessions.

```bash
curl -i http://localhost:8080/api/schedule
```

A successful request returns `200 OK` with a JSON response.

## Technology Stack

- Java 25
- Spring Boot 4.2.0
- Maven Wrapper

## Run the Tests

```bash
./mvnw test
```

## Run the Application

```bash
./mvnw spring-boot:run
```

The application starts on port 8080 by default.