# TaskFlow API

![CI](https://github.com/Safa2025/taskflow-api/actions/workflows/ci.yml/badge.svg)
![Java](https://img.shields.io/badge/Java-17-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4-6DB33F?logo=springboot&logoColor=white)
![Docker](https://img.shields.io/badge/Docker-ready-2496ED?logo=docker&logoColor=white)

A RESTful task management API built with **Spring Boot**, **Spring Data JPA** and **Bean Validation**. It is the backend of [TaskFlow Web](https://github.com/Safa2025/taskflow-web), an Angular dashboard.

## Features
- Full CRUD on tasks with status (`TODO`, `IN_PROGRESS`, `DONE`), priority and due date
- Pagination, filtering by status and full-text search on titles (JPQL)
- DTOs with Java records and validation with clear error messages (RFC 9457 Problem Details)
- Statistics endpoint for dashboards
- H2 in-memory database by default, MySQL profile for production
- Integration tests with MockMvc and coverage reports with JaCoCo
- Multi-stage Docker image, Docker Compose stack and GitHub Actions CI

## Architecture
```
controller  ->  service  ->  repository  ->  database
   (REST)      (business)    (Spring Data JPA)  (H2 / MySQL)
```

## API endpoints
| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/tasks?status=&q=&page=&size=` | List tasks (paginated, filterable) |
| GET | `/api/tasks/{id}` | Get a task |
| GET | `/api/tasks/stats` | Count tasks by status |
| POST | `/api/tasks` | Create a task |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |
| GET | `/actuator/health` | Health check |

Example request:
```json
POST /api/tasks
{ "title": "Prepare sprint demo", "priority": "HIGH", "dueDate": "2027-01-15" }
```

## Getting started
Requirements: Java 17 (Maven is provided through the wrapper).

```powershell
.\mvnw.cmd spring-boot:run       # start on http://localhost:8080
.\mvnw.cmd verify                # run tests + JaCoCo report (target/site/jacoco)
```

With Docker and MySQL:
```powershell
docker compose up --build
```

## Tech stack
Java 17 · Spring Boot · Spring Data JPA · Hibernate · Bean Validation · H2 · MySQL · JUnit 5 · MockMvc · JaCoCo · Docker · GitHub Actions

## Author
**Safa Jelassi** - [GitHub](https://github.com/Safa2025)
