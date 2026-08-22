# Task Tracker – Spring Boot REST API

A backend Task Management REST API built with **Java 17 and Spring Boot**. The project provides CRUD operations for tasks and includes user registration, login, JWT-based authentication, and role-based authorization.

## 🚀 Features

- User registration and login
- JWT-based authentication
- Role-based authorization with `USER` and `ADMIN` roles
- Create, read, update, and delete tasks
- Request validation using Jakarta Validation
- DTO-based request/response handling
- Entity-to-DTO mapping using a dedicated mapper
- PostgreSQL database integration
- Spring Data JPA / Hibernate persistence
- Centralized exception handling
- Layered architecture using Controller → Service → Repository
- Spring Security integration

## 🛠️ Tech Stack

| Technology | Usage |
|---|---|
| Java 17 | Programming language |
| Spring Boot 3.5.5 | Backend framework |
| Spring Web | REST APIs |
| Spring Security | Authentication & authorization |
| JWT (JJWT 0.12.6) | Stateless authentication |
| Spring Data JPA | Persistence layer |
| Hibernate | ORM |
| PostgreSQL | Relational database |
| Gradle | Build & dependency management |
| Jakarta Validation | Request validation |

## 🏗️ Project Architecture

```text
src/main/java/com/univest/task_tracker
│
├── controller
│   ├── TaskController.java
│   ├── AuthController.java
│   └── AdminController.java
│
├── service
│   ├── TaskService.java
│   └── AuthService.java
│
├── repository
│   ├── TaskRepository.java
│   └── UserRepository.java
│
├── domain
│   ├── Task.java
│   ├── Status.java
│   ├── User.java
│   └── Role.java
│
├── dto
│   ├── TaskRequestDTO.java
│   ├── TaskResponseDTO.java
│   ├── LoginRequestDTO.java
│   └── RegisterRequestDTO.java
│
├── mapper
│   └── TaskMapper.java
│
├── security
│   ├── SecurityConfig.java
│   ├── JwtService.java
│   ├── JwtAuthenticationFilter.java
│   ├── CustomUserDetails.java
│   └── CustomUserDetailsService.java
│
├── exception
│   └── ...
│
└── TaskTrackerApplication.java
```

## 🔐 Authentication Flow

### Registration

```text
Client
  ↓
POST /auth/register
  ↓
AuthController
  ↓
AuthService
  ↓
UserRepository
  ↓
User stored in PostgreSQL
```

### Login

```text
Client
  ↓
POST /auth/login
  ↓
AuthController
  ↓
AuthService
  ↓
Spring Security AuthenticationManager
  ↓
JwtService
  ↓
JWT returned to client
```

### Authenticated Request

```text
Client
  │
  │ Authorization: Bearer <JWT>
  ↓
JwtAuthenticationFilter
  ↓
JwtService
  ↓
CustomUserDetailsService
  ↓
Authentication object
  ↓
SecurityContext
  ↓
Spring Security authorization
  ↓
Controller
```

The JWT allows the application to authenticate requests without maintaining a server-side session.

## 🔑 Authentication APIs

### Register

```http
POST /auth/register
Content-Type: application/json
```

Example request:

```json
{
  "username": "keshav",
  "password": "password"
}
```

### Login

```http
POST /auth/login
Content-Type: application/json
```

Example request:

```json
{
  "username": "keshav",
  "password": "password"
}
```

The login endpoint returns a JWT token.

For protected APIs, send the token using:

```http
Authorization: Bearer <your-jwt-token>
```

## 📋 Task APIs

Base URL:

```text
/tasks
```

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/tasks` | Get all tasks |
| GET | `/tasks/{id}` | Get a task by ID |
| POST | `/tasks` | Create a task |
| PUT | `/tasks/{id}` | Update a task |
| DELETE | `/tasks/{id}` | Delete a task |

Task creation and update requests use DTO validation.

The project also contains business validation to prevent a task's title and description from being identical.

## 👥 Roles

The application supports:

```text
USER
ADMIN
```

Role-based access is handled through Spring Security. Administrative functionality is separated into `AdminController`, while authentication is handled by `AuthController`.

## 🗄️ Database

The application uses **PostgreSQL** with **Spring Data JPA/Hibernate**.

The main persistent domain objects include:

- `Task`
- `User`

Before running the application, configure your PostgreSQL connection in your application configuration.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/task_tracker
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
```

> Never commit real database passwords or JWT secrets to GitHub. Use environment variables or another secure configuration mechanism for production.

## ▶️ Running the Project

### 1. Clone the repository

```bash
git clone https://github.com/keshavkinger/task-tracker-springboot.git
cd task-tracker-springboot
```

### 2. Configure PostgreSQL

Create a PostgreSQL database:

```sql
CREATE DATABASE task_tracker;
```

Then configure the database credentials in your Spring Boot configuration.

### 3. Run with Gradle

On macOS/Linux:

```bash
./gradlew bootRun
```

Or build the project:

```bash
./gradlew build
```

The application will start on the default Spring Boot port:

```text
http://localhost:8080
```

## 🧪 Testing the APIs

You can test the REST APIs using tools such as:

- Postman
- IntelliJ HTTP Client
- cURL

A typical flow is:

```text
1. Register user
       ↓
2. Login
       ↓
3. Receive JWT
       ↓
4. Add JWT as Bearer token
       ↓
5. Access protected task APIs
```

## 🧠 Design Concepts Demonstrated

This project demonstrates practical backend concepts including:

- RESTful API design
- Dependency Injection
- Layered architecture
- DTO pattern
- Mapper pattern
- Repository pattern
- JPA/Hibernate ORM
- Input validation
- Exception handling
- Authentication vs Authorization
- JWT authentication
- Spring Security filter chain
- `UserDetails` and `SecurityContext`
- Role-based access control
- Stateless authentication
- PostgreSQL persistence

## 🔒 Security

The project uses Spring Security with JWT to protect authenticated endpoints.

The security layer contains:

- `SecurityConfig` – configures HTTP security and authorization rules
- `JwtAuthenticationFilter` – extracts and validates JWTs for incoming requests
- `JwtService` – handles JWT creation and validation
- `CustomUserDetailsService` – loads users for Spring Security
- `CustomUserDetails` – adapts the application user to Spring Security's `UserDetails`

## 📌 Future Improvements

Potential next steps:

- Add Swagger / OpenAPI documentation
- Add comprehensive unit and integration tests
- Add pagination and sorting for tasks
- Add task filtering by status
- Add refresh tokens
- Move all secrets to environment variables
- Add Docker support
- Add CI/CD with GitHub Actions
- Add API rate limiting
- Add production-ready logging and monitoring

## 👨‍💻 Author

**Keshav Kinger**

GitHub: https://github.com/keshavkinger

## 📄 License

This project is currently intended for learning and portfolio purposes.
