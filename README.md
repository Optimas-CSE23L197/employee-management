# employee-management

A Spring Boot REST API for managing employee records, backed by PostgreSQL, containerised with Docker and built with GitHub Actions.

![CI](https://github.com/Optimas-CSE23L197/employee-management/actions/workflows/ci.yml/badge.svg)

## Tech stack

- Java 17
- Spring Boot 4.2.0 (Web MVC, Data JPA, Validation)
- PostgreSQL (Neon)
- Lombok
- Maven
- Docker (multi-stage Alpine build)
- GitHub Actions
- Nginx and AWS EC2 (manual deployment)

## Getting started

### Prerequisites

- JDK 17 or later
- Maven
- A PostgreSQL database
- Docker (optional)

### 1. Clone the repository

```bash
git clone https://github.com/Optimas-CSE23L197/employee-management.git
cd employee-management
```

### 2. Configure the environment

Create a `.env` file in the project root:

```env
DB_USERNAME=your_username
DB_PASSWORD=your_password
```

The database URL is set in `src/main/resources/application.properties`. Change `spring.datasource.url` to use your own database.

Never commit `.env`.

### 3. Run the application

```bash
mvn spring-boot:run
```

The API starts at `http://localhost:8080`.

## API

| Method | Endpoint         | Description            |
|--------|------------------|------------------------|
| GET    | `/employee`      | List employees         |
| GET    | `/employee/{id}` | Get an employee by ID  |

Example response from `GET /employee`:

```json
[
  {
    "id": 1,
    "name": "Jane Doe",
    "username": "janedoe",
    "email": "jane@example.com",
    "dob": "2000-01-01",
    "photo": "jane.jpg",
    "role": "EMPLOYEE",
    "createdAt": "2026-01-01T10:00:00",
    "updatedAt": "2026-01-01T10:00:00"
  }
]
```

## Tests

Use a separate test database, not your real one. These variables override the datasource settings:

```bash
docker run --rm -d --name testdb -e POSTGRES_DB=testdb -e POSTGRES_USER=test -e POSTGRES_PASSWORD=test -p 5432:5432 postgres:17-alpine

export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/testdb
export SPRING_DATASOURCE_USERNAME=test
export SPRING_DATASOURCE_PASSWORD=test
mvn test
```

In PowerShell, set each variable with `$env:NAME="value"`.

## Docker

Build and run locally:

```bash
docker build -t employee-management .
docker run -p 8080:8080 --env-file .env employee-management
```

Or use the published image:

```bash
docker pull animesh144/employee-management:latest
docker run -p 8080:8080 --env-file .env animesh144/employee-management:latest
```

## CI pipeline

Defined in `.github/workflows/ci.yml`. It runs on pushes and pull requests to `main` or `master`.

1. **test**: runs `mvn -B verify` against a temporary PostgreSQL container.
2. **docker**: on pushes, builds the image and pushes it to Docker Hub, tagged with the commit SHA and `latest`.

Required repository secrets: `DOCKERHUB_USERNAME` and `DOCKERHUB_TOKEN`.

## Deployment

Deployment is currently manual. On a server with Docker and Nginx installed:

```bash
docker run -d -p 127.0.0.1:8080:8080 --env-file .env --restart unless-stopped --name employee-app animesh144/employee-management:latest
```

Nginx reverse proxy (`/etc/nginx/conf.d/employee.conf`):

```nginx
server {
    listen 80 default_server;

    location / {
        proxy_pass http://127.0.0.1:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
        proxy_set_header X-Forwarded-For $proxy_add_x_forwarded_for;
        proxy_set_header X-Forwarded-Proto $scheme;
    }
}
```

## Security note

This is a practice project. The API has no authentication or HTTPS yet, so do not store real personal data in it.

## Roadmap

- [ ] Spring Security
- [ ] Automated deployment
- [ ] HTTPS
- [ ] Kubernetes
