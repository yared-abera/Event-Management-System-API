# Event Management System API

Event Management System API using Spring Boot.

This is a training project built by Yared Abera to manage organizers, events, attendees, and tickets through a REST API backed by PostgreSQL.

## Repository

GitHub: https://github.com/yared-abera/Event-Management-System-API

## Tech Stack

- Java 25
- Spring Boot 4
- Spring Web MVC
- Spring Data JPA
- Spring Security
- PostgreSQL
- Swagger / OpenAPI
- Gradle Kotlin DSL

## Features

- Organizer management with create, read, update, delete, search, and pagination
- Event creation and lookup
- Attendee registration
- Ticket lookup, cancellation, and usage
- HTTP Basic authentication with role-based access control
- PostgreSQL persistence with JPA/Hibernate
- Swagger UI for local API exploration
- Location lookup for events using the OpenCage Geocoding API

## Project Structure

```text
src/main/java/com/example/event_management_system_api
|- config
|- controller
|- data
|- DTOs
|- entities
|- exceptions
|- repo
|- services
```

## API Documentation

Swagger UI is available locally at:

`http://localhost:8080/swagger-ui/index.html`

OpenAPI docs are exposed at:

`http://localhost:8080/v3/api-docs`

## API Preview

Swagger UI screenshots:

![Swagger UI events and attendees](docs/images/swagger-events-attendees-v2.png)

![Swagger UI organizers and tickets](docs/images/swagger-organizers-tickets-v2.png)

## Authentication

The API uses HTTP Basic authentication with Spring Security.

Current access rules in the codebase:

- Swagger and OpenAPI endpoints are public
- `GET /api/events` requires `ORGANIZER`, `ATTENDEE`, or `ADMIN`
- `POST /api/events` requires `ORGANIZER`
- All other endpoints require authentication

Default seeded users are intentionally not documented in this README.

## Main Endpoints

### Organizers

- `POST /api/organizers`
- `GET /api/organizers`
- `GET /api/organizers/{id}`
- `PUT /api/organizers/{id}`
- `DELETE /api/organizers/{id}`

### Events

- `POST /api/events`
- `GET /api/events/{id}`
- `DELETE /api/events/{id}`

### Attendees

- `POST /api/attendees/register`

### Tickets

- `GET /api/tickets/{id}`
- `PUT /api/tickets/{id}/cancel`
- `PUT /api/tickets/{id}/use`

## Local Setup

### Prerequisites

- Java 25
- PostgreSQL
- Gradle wrapper included in the project

### 1. Clone the repository

```bash
git clone https://github.com/yared-abera/Event-Management-System-API.git
cd Event-Management-System-API
```

### 2. Start PostgreSQL

You can use the provided Docker Compose file:

```bash
docker compose up -d
```

The current Compose setup starts PostgreSQL with:

- Database: `event_db`
- Username: `postgres`
- Password: `postgres`
- Port: `5432`

### 3. Configure the application

The application currently expects:

```yaml
spring:
  datasource:
    url: jdbc:postgresql://localhost:5432/event_db
    username: postgres
    password: postgres
```

It also uses an OpenCage API key for location lookup when creating events.

Current property:

```yaml
location:
  api:
    key: YOUR_OPENCAGE_API_KEY
```

Recommended improvement:

- Move database credentials and API keys to environment variables before sharing or deploying the project

### 4. Run the application

On Windows:

```bash
gradlew.bat bootRun
```

On macOS/Linux:

```bash
./gradlew bootRun
```

The API will start on:

`http://localhost:8080`

## Build and Test

Run tests:

```bash
./gradlew test
```

Build the application:

```bash
./gradlew build
```

## Example Request

Create an event:

```http
POST /api/events
Content-Type: application/json
Authorization: Basic <base64-credentials>

{
  "title": "Tech Conference",
  "description": "Spring Boot Event",
  "location": "Addis Ababa",
  "startDate": "2026-04-10T10:00:00",
  "endDate": "2026-04-10T18:00:00",
  "capacity": 100,
  "ticketPrice": 50.0,
  "organizerId": 1
}
```

## Notes

- Event creation validates that the start date is in the future
- Event creation enriches the event with formatted location, latitude, and longitude
- JPA is configured with `ddl-auto: update`
- SQL logging is enabled in the current configuration

## Training Project Status

This project is intended for training and learning purposes.

Before using it beyond local development, review:

- secret management
- validation and error handling consistency
- production-ready security
- deployment configuration
- API test coverage

## Author

Yared Abera
