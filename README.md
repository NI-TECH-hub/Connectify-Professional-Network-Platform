# Connectify — Professional Network Platform

A production-grade LinkedIn clone built with Java Spring Boot microservices.

## Architecture
![Architecture](architecture.png)

## Tech Stack
- **Backend:** Java, Spring Boot, Spring Security, JWT
- **Microservices:** API Gateway, Eureka Discovery, Resilience4j
- **Messaging:** Apache Kafka
- **Database:** PostgreSQL (DB per service)
- **Observability:** Zipkin, ELK Stack
- **DevOps:** Docker, Docker Compose

## Services
| Service | Port | Description |
|---------|------|-------------|
| api-gateway | 8080 | Single entry point |
| user-service | 8081 | Auth, profiles |
| posts-service | 8082 | Posts, likes |
| connections-service | 8083 | Connection requests |
| discovery-service | 8761 | Eureka registry |

## API Endpoints
**User Service:** POST /auth/signup, POST /auth/login, GET /users/{userId}/profile

**Post Service:** POST /posts, GET /posts/{postId}, POST /posts/{postId}/like

**Connections:** POST /connections/request, POST /connections/accept

**Notifications:** GET /notifications/{userId}, POST /notifications/mark-as-read

## Run Locally
```bash
docker-compose up
