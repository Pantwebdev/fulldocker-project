# Book Management API

Spring Boot REST API starter for an industry-style DevOps deployment exercise. Includes CRUD APIs, validation, pagination, consistent error responses, MySQL configuration, and Actuator health/info/metrics endpoints.

## Requirements
- Java 17+
- Maven 3.6+ (or Maven Wrapper)
- MySQL 8+

## MySQL setup
Connect to MySQL as an administrator and run:

```sql
CREATE DATABASE bookstore;
CREATE USER 'book_app'@'%' IDENTIFIED BY 'replace_with_a_local_password';
GRANT ALL PRIVILEGES ON bookstore.* TO 'book_app'@'%';
FLUSH PRIVILEGES;
```

Set environment variables before starting the app. PowerShell:

```powershell
$env:DB_URL='jdbc:mysql://localhost:3306/bookstore?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
$env:DB_USERNAME='book_app'
$env:DB_PASSWORD='your_local_password'
```

Linux/macOS:

```bash
export DB_URL='jdbc:mysql://localhost:3306/bookstore?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC'
export DB_USERNAME='book_app'
export DB_PASSWORD='your_local_password'
```

`.env` is an example only; Spring Boot does not automatically load it. Never commit real secrets.

## Build and test

Windows PowerShell (if wrapper exists): `./mvnw.cmd clean verify`
Linux/macOS (if wrapper exists): `./mvnw clean verify`
Or with Maven installed: `mvn clean verify`

Run: `mvn spring-boot:run` (or `./mvnw spring-boot:run`). Base URL: `http://localhost:8080`.

## API

- `POST /api/v1/books` — create
- `GET /api/v1/books?page=0&size=20` — paginated list
- `GET /api/v1/books/{id}` — get one
- `PUT /api/v1/books/{id}` — update
- `DELETE /api/v1/books/{id}` — delete

Create example:

```bash
curl -X POST http://localhost:8080/api/v1/books -H 'Content-Type: application/json' -d '{"title":"The DevOps Handbook","author":"Gene Kim","isbn":"9781942788003","price":39.99,"status":"AVAILABLE"}'
```

Health and metrics:
- `/actuator/health`
- `/actuator/info`
- `/actuator/metrics`
- `/actuator/metrics/http.server.requests`

## Notes for the DevOps exercise
- No Dockerfile or Docker Compose file is included intentionally; you will create them yourself.
- `ddl-auto=update` is for this learning starter. For production, use Flyway/Liquibase and `ddl-auto=validate`.
- Later, inject DB credentials from AWS Secrets Manager and restrict Actuator endpoints to monitoring access.
- Before production use, add authentication/authorization, rate limiting, audit logging, database migrations, and security review.
