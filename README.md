## About the Project

Task Management API is a REST API developed with Java and Spring Boot to practice backend development fundamentals.

The application allows users to create, retrieve, update, and delete tasks, using PostgreSQL for data persistence.

## Technologies

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- PostgreSQL
- Maven
- Lombok
- Bean Validation
- Postman

## Features

- Create tasks.
- Retrieve all tasks.
- Retrieve a task by ID.
- Update existing tasks.
- Delete tasks.
- Validate incoming data.
- Handle exceptions globally.

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/tasks` | Create a task |
| GET | `/api/tasks` | Retrieve all tasks |
| GET | `/api/tasks/{id}` | Retrieve a task by ID |
| PUT | `/api/tasks/{id}` | Update a task |
| DELETE | `/api/tasks/{id}` | Delete a task |

## Project Structure

```text
task_management_api/
├── controller/
├── service/
├── repository/
├── entity/
├── dto/
└── exception/
```

The project follows a layered architecture, separating responsibilities between controllers, services, repositories, entities, DTOs, and exception handling.

## Database Configuration

The application uses PostgreSQL and environment variables to protect database credentials.

Required environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Learning Objectives

This project was developed to practice:

- REST API development.
- Spring Boot fundamentals.
- Object-Relational Mapping (ORM).
- Database integration with PostgreSQL.
- Dependency Injection.
- DTOs and layered architecture.
- Bean Validation.
- Global exception handling.
- HTTP methods and status codes.

## Project Purpose

This project represents an important step in my Java backend learning journey, providing practical experience in building and structuring REST APIs with Spring Boot.
