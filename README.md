# notification-service

Hexagonal Spring Boot service for user notifications (multi-tenant) with Liquibase, OpenAPI, AWS SNS and Testcontainers.

## Quick start

```bash
docker compose up -d
mvn clean install
mvn spring-boot:run
```

- Swagger UI: http://localhost:8080/swagger-ui.html
- Adminer: http://localhost:8081  (system: PostgreSQL, server: postgres, user/pass: postgres, db: notifications)

## Environment

- `AWS_REGION` (default: `us-east-1`)
- `AWS_SNS_TOPIC_ARN` (default: example ARN)

