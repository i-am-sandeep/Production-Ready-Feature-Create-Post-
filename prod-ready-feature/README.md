# prod-ready-features

Spring Boot 3 demo app covering production-ready features: JPA auditing, Hibernate Envers, Actuator, OpenAPI, structured logging, and RestClient integration.

## Prerequisites

| Requirement | Version |
|-------------|---------|
| Java (JDK)  | 22      |
| Maven       | 3.9+ (wrapper included) |
| MySQL       | 8.0     |

Optional: an **Employee Service** running at `http://localhost:8080/` (needed for employee client tests/endpoints).

## Quick start

### 1. Install Java 22

```powershell
winget install EclipseAdoptium.Temurin.22.JDK --accept-source-agreements --accept-package-agreements
```

Restart your terminal/IDE after install so `java` is on PATH.

### 2. Start MySQL

**Option A — Docker (recommended)**

```powershell
docker compose up -d
```

This starts MySQL on port `3306` with:
- Database: `prod-ready-features`
- User: `root`
- Password: `Anuj@1234`

**Option B — Local MySQL 8**

1. Ensure MySQL 8 is running.
2. Create the database:

```sql
CREATE DATABASE IF NOT EXISTS `prod-ready-features`;
```

3. Copy `application-local.properties.example` to `src/main/resources/application-local.properties` and set your MySQL password.

### 3. Configure local profile

The app uses the `local` profile for machine-specific settings. A starter file is already at:

`src/main/resources/application-local.properties`

Update the MySQL password there if it differs from `Anuj@1234`.

### 4. Run the application

```powershell
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

Or press **F5** in VS Code/Cursor using the **ProdReadyFeaturesApplication** launch config.

The app starts on **http://localhost:9000**.

## Verify it works

| Endpoint | URL |
|----------|-----|
| Posts API | http://localhost:9000/posts |
| Swagger UI | http://localhost:9000/swagger-ui/index.html |
| Actuator health | http://localhost:9000/actuator/health |
| OpenAPI JSON | http://localhost:9000/v3/api-docs |

Create a post:

```powershell
curl -X POST http://localhost:9000/posts -H "Content-Type: application/json" -d "{\"title\":\"Hello\",\"description\":\"World\"}"
```

## Environment variables

You can override config without editing files:

| Variable | Default |
|----------|---------|
| `MYSQL_URL` | `jdbc:mysql://localhost:3306/prod-ready-features?...` |
| `MYSQL_USER` | `root` |
| `MYSQL_PASSWORD` | `Anuj@1234` |
| `EMPLOYEE_SERVICE_URL` | `http://localhost:8080/` |

## Project structure

- `ProdReadyFeaturesApplication.java` — entry point
- `PostController` / `PostService` — CRUD with JPA auditing
- `AuditController` — Hibernate Envers revision history
- `EmployeeClientImpl` — RestClient calls to external employee service
- `logback-spring.xml` — rolling file logs under `logs/`

## Troubleshooting

**`java` not found** — Install JDK 22 and restart the terminal.

**MySQL access denied** — Update `application-local.properties` with your actual root password, or use Docker Compose.

**Port 3306 already in use** — Stop the existing MySQL service or change the port in `docker-compose.yml` and `application-local.properties`.

**Employee client errors** — The app starts without the employee service; only employee-related calls will fail until something is running on port 8080.
