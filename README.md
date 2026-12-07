# Workshop Booking

A workshop registration API built step by step with Java and Spring Boot.

The goal is to let participants browse workshops and register for available seats, while keeping registrations within each workshop's capacity.

## Technology Stack

- Java 25
- Spring Boot 4.2.0
- Maven

## Requirements

- JDK 25
- Git

The project includes the Maven Wrapper.

## Run the Tests

```bash
./mvnw test
```

## Run the Application

```bash
./mvnw spring-boot:run
```

The application starts on port 8080 by default.


## List Workshops

Retrieve the workshop summaries, including workshops with no remaining seats.

```bash
curl -i http://localhost:8080/api/workshops
```

A successful request returns `200 OK`.

Example response:

```json
[
  {
    "id": 1,
    "title": "PostgreSQL Query Plans",
    "capacity": 12,
    "remainingSeats": 0
  }
]
```