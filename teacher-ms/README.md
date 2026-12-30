# TEACHER-MS

Teacher microservice providing CRUD operations for managing teachers.

## Overview

`TEACHER-MS` is a Spring Boot application that exposes a REST API to manage teacher records. It uses Spring Data JPA with an H2 database and is documented with OpenAPI / Swagger UI.

## Tech Stack

- Java 25
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Data JPA
- H2 Database (file-based, persisted under `src/main/resources/teacherdb`)
- Lombok
- Springdoc OpenAPI (Swagger UI)

## Project Structure

```
teacher-ms/
├── src/
│   └── main/
│       ├── java/com/example/teacherms/
│       │   ├── TeacherMsApplication.java
│       │   ├── controller/
│       │   │   └── TeacherController.java
│       │   ├── entity/
│       │   │   └── Teacher.java
│       │   ├── enums/
│       │   │   └── Subjects.java
│       │   ├── repository/
│       │   │   └── TeacherRepository.java
│       │   └── service/
│       │       └── TeacherService.java
│       └── resources/
│           └── application.properties
├── build.gradle
├── settings.gradle
├── gradlew / gradlew.bat
├── HELP.md
└── README.md
```

## Entity: Teacher

| Field | Type | Description |
|-------|------|-------------|
| `id` | `Long` | Primary key, auto-generated |
| `teacherId` | `String` | Teacher identifier |
| `name` | `String` | Teacher's full name |
| `age` | `int` | Teacher's age |
| `specializedSubjects` | `List<Subjects>` | Subjects the teacher specializes in |

### Subjects Enum

`MATHEMATICS`, `PHYSICS`, `CHEMISTRY`, `BIOLOGY`, `ENGLISH`, `HISTORY`, `GEOGRAPHY`, `COMPUTER_SCIENCE`, `ART`, `MUSIC`

## REST API

Base URL: `http://localhost:8002/teachers`

| Operation | Method | Endpoint | Request Body | Response |
|-----------|--------|----------|--------------|----------|
| Create | `POST` | `/teachers` | `Teacher` JSON | `Teacher` (200 OK) |
| Find all | `GET` | `/teachers` | — | `List<Teacher>` (200 OK) |
| Find by ID | `GET` | `/teachers/{id}` | — | `Teacher` (200 OK) or 404 |
| Update by ID | `PUT` | `/teachers/{id}` | `Teacher` JSON | `Teacher` (200 OK) |
| Delete all | `DELETE` | `/teachers` | — | 204 No Content |

### Example Request (Create)

```json
POST /teachers
Content-Type: application/json

{
  "teacherId": "TCH-001",
  "name": "John Doe",
  "age": 42,
  "specializedSubjects": ["MATHEMATICS", "PHYSICS"]
}
```

### Example Response

```json
{
  "id": 1,
  "teacherId": "TCH-001",
  "name": "John Doe",
  "age": 42,
  "specializedSubjects": ["MATHEMATICS", "PHYSICS"]
}
```

## Configuration

See `src/main/resources/application.properties`. Key settings:

- `spring.application.name=[ TEACHER-MS ]`
- `server.port=8002`
- `spring.datasource.url=jdbc:h2:file:./src/main/resources/teacherdb`
- `spring.jpa.hibernate.ddl-auto=update`
- `spring.h2.console.enabled=true` (path: `/h2-console`)

## Build & Run

### Prerequisites

- Java 25 (or configure the toolchain in `build.gradle`)
- Gradle wrapper (`gradlew` / `gradlew.bat`)

### Compile

```powershell
.\gradlew.bat compileJava
```

### Run

```powershell
.\gradlew.bat bootRun
```

The application starts on port **8002**.

### Test

```powershell
.\gradlew.bat test
```

## API Documentation

Once the app is running:

- Swagger UI: `http://localhost:8002/swagger-ui/index.html`
- OpenAPI docs: `http://localhost:8002/v3/api-docs`
- H2 Console: `http://localhost:8002/h2-console` (JDBC URL: `jdbc:h2:file:./src/main/resources/teacherdb`, user: `sa`, no password)

## License

This project is part of the `mini-ms-services` learning repository.