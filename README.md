# HireTrack
REST API for tracking job applications: create, filter, move through hiring stages, view stats.

## Tech
Java 17+, Spring Boot 4, Spring Data JPA (Specifications), H2, springdoc-openapi

## Run
```bash
mvn spring-boot:run
```
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- H2 console: http://localhost:8080/h2 (JDBC URL `jdbc:h2:mem:jobtrackerdb`, user `sa`)

## Test
```bash
mvn verify
```

## Endpoints
| Method | Path | Notes |
|---|---|---|
| POST | /api/applications | Status always starts as APPLIED |
| GET | /api/applications | Filters: status, workMode, companyName, startDate, endDate, minSalary; page/size/sort |
| GET | /api/applications/{id}
| GET | /api/applications/search?q
| GET | /api/applications/stats
| PUT | /api/applications/{id}
| PATCH | /api/applications/{id}/status
| DELETE | /api/applications/{id} (returns 204)
| PUT | /api/applications/{id}
| PATCH | /api/applications/{id}/status
| DELETE | /api/applications/{id} (returns 204)

## Examples
```bash
curl "localhost:8080/api/applications?status=OFFER,INTERVIEW&workMode=REMOTE"
curl -X PATCH localhost:8080/api/applications/2/status -H 'Content-Type: application/json' -d '{"status":"INTERVIEW"}'
curl localhost:8080/api/applications/stats
```

## Status rules
APPLIED → SCREENING → INTERVIEW → OFFER; REJECTED / WITHDRAWN from any active stage; terminal states can't change (409).