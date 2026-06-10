# Task Manager API

Spring boot api with basic auth and task model.

## How to Run

**Docker** (recommended — no setup required):

```bash
docker compose up --build
```

**Local** (Java 21, Maven 3.9+):

```bash
mvn spring-boot:run
```

The API runs at http://localhost:8080.

## Environment Variables

| Variable     | Required   | Description                                                                                                          |
| ------------ | ---------- | -------------------------------------------------------------------------------------------------------------------- |
| `JWT_SECRET` | Local only | Secret key for signing JWTs. Copy `.env.example` to `.env` for local runs. Docker Compose uses a default if omitted. |

## API Documentation

http://localhost:8080/swagger-ui/index.html
