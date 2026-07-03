# Hospital Management System

A Spring Boot REST API with JWT-based authentication and role-based access control (RBAC) for three user roles: **ADMIN**, **DOCTOR**, and **PATIENT**.

---

## Stack

- Java 21, Spring Boot 4.x
- Spring Security 6 (stateless JWT)
- Spring Data JPA + PostgreSQL
- Springdoc OpenAPI (Swagger UI)

---

## Setup

1. Create a PostgreSQL database named `hospital_management`
2. Update `src/main/resources/application.properties`:
   ```
   spring.datasource.username=<your_username>
   spring.datasource.password=<your_password>
   jwt.secret=<at-least-32-character-random-string>
   ```
3. Run: `mvn spring-boot:run`
4. Swagger UI: http://localhost:8080/swagger-ui.html

---

## RBAC Rules

| Endpoint | Method | Access |
|---|---|---|
| `/api/hospitals/register` | POST | Public |
| `/api/auth/login` | POST | Public |
| `/api/patients/register` | POST | Public |
| `/api/patients/{id}` | GET / PUT / PATCH / DELETE | Authenticated PATIENT — own record only |
| `/api/doctors` | POST | ADMIN only |
| `/api/doctors/{id}` | GET | DOCTOR — own record only |

**Ownership rule:** A patient or doctor can only read/modify their own record. The JWT's `sub` claim (email) is compared against the record's email on every protected operation. A valid token for a different user will receive `403 Forbidden`.

---

## Testing in Swagger

1. `POST /api/hospitals/register` — creates a hospital and its admin account
2. `POST /api/auth/login` — returns a JWT token
3. Click **Authorize** (top right) → enter `Bearer <token>`
4. Protected endpoints now respond based on the role embedded in the token

---

## Auth Flow

```
POST /api/auth/login
{ "email": "admin@hospital.com", "password": "secret123" }

→ 200 OK
{ "token": "<jwt>", "email": "admin@hospital.com", "role": "ADMIN" }
```

All subsequent requests include:
```
Authorization: Bearer <jwt>
```
