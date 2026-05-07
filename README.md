# Smart Job Tracker Backend

A production-style backend application built using Java Spring Boot that helps users securely manage and track job applications.

This project demonstrates real-world backend engineering concepts including JWT authentication, Spring Security, DTO architecture, validation, exception handling, Swagger documentation, and user-specific data isolation.

---

# Features

## Authentication & Security
- JWT-based authentication
- Secure login and signup APIs
- Password encryption using BCrypt
- Spring Security integration
- Protected APIs using JWT filters
- User-specific job access (multi-user isolation)

## Job Management
- Create job applications
- Update job applications
- Delete job applications
- Fetch all jobs for logged-in user
- Fetch job by ID
- Filter jobs by status

## Backend Architecture
- DTO-based request/response structure
- Global exception handling
- Validation annotations
- Enum-based job statuses
- Layered architecture (Controller → Service → Repository)
- PostgreSQL database integration

## API Documentation
- Swagger/OpenAPI integration
- JWT authorization support inside Swagger UI

---

# Tech Stack

| Technology | Usage |
|---|---|
| Java 21 | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Authentication & Authorization |
| JWT | Token-based Authentication |
| PostgreSQL | Database |
| Spring Data JPA | ORM & Database Access |
| Hibernate | ORM Implementation |
| Lombok | Boilerplate Reduction |
| Swagger/OpenAPI | API Documentation |
| Maven | Dependency Management |

---

# Project Structure

```text
src/main/java/com/shubham/jobtracker
│
├── controller        # REST Controllers
├── service           # Business Logic
├── repository        # Database Access Layer
├── entity            # Database Entities
├── dto               # Request & Response DTOs
├── security          # JWT & Security Configuration
├── exception         # Global Exception Handling
├── config            # Swagger Configuration
└── JobtrackerApplication.java
```

---

# API Endpoints

## Authentication APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/auth/signup` | Register new user |
| POST | `/auth/login` | Login and receive JWT |

## Job APIs

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/jobs` | Create job |
| GET | `/api/jobs` | Get all jobs |
| GET | `/api/jobs/{id}` | Get job by ID |
| PUT | `/api/jobs/{id}` | Update job |
| DELETE | `/api/jobs/{id}` | Delete job |
| GET | `/api/jobs/filter?status=APPLIED` | Filter jobs by status |

---

# Authentication Flow

1. User signs up using `/auth/signup`
2. User logs in using `/auth/login`
3. Server validates credentials
4. JWT token is generated
5. User sends token in Authorization header:

```text
Bearer your_jwt_token
```

6. JWT Filter validates token for protected APIs
7. User accesses secured endpoints

---

# Validation Features

The application validates incoming requests using Spring Validation.

Examples:
- Company cannot be empty
- Role cannot be empty
- Status cannot be null
- Applied date is required

Invalid requests return structured error responses.

---

# Swagger API Documentation

Swagger UI is integrated for testing and documenting APIs.

## Swagger URL

```text
http://localhost:8080/swagger-ui/index.html
```

## Features
- Interactive API testing
- JWT authorization support
- Request/response schemas
- Live API documentation

---

# Database Configuration

The project uses PostgreSQL.

Example configuration:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/job_tracker_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

---

# Running the Project Locally

## Prerequisites
- Java 21+
- PostgreSQL
- Maven
- IntelliJ IDEA (recommended)

## Steps

### 1. Clone Repository

```bash
git clone https://github.com/Shubh-am15/job-tracker-backend.git
```

### 2. Navigate into Project

```bash
cd job-tracker-backend
```

### 3. Configure PostgreSQL

Create database:

```sql
CREATE DATABASE job_tracker_db;
```

Update `application.properties` with your PostgreSQL credentials.

### 4. Run Application

```bash
./mvnw spring-boot:run
```

Application runs on:

```text
http://localhost:8080
```

---

# Example Login Response

```json
{
  "token": "your_jwt_token"
}
```

---

# Example Protected Request Header

```http
Authorization: Bearer your_jwt_token
```

---

# Future Improvements

- React frontend integration
- Docker support
- Cloud deployment
- Email reminders for applications
- Resume upload feature
- Role-based authorization
- Refresh token support
- Analytics dashboard

---

# Learning Outcomes

This project helped in understanding:

- Spring Boot backend architecture
- JWT authentication flow
- Spring Security filters
- REST API design
- DTO architecture
- Validation handling
- Exception handling
- Database relationships
- Swagger/OpenAPI integration
- Git & GitHub workflow

---

# Author

**Shubham Gupta**

GitHub: https://github.com/Shubh-am15

---

# License

This project is created for learning and portfolio purposes.

