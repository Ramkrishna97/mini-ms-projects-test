# mini-ms-services

A collection of small Spring Boot microservices for learning and demonstration purposes.

## Overview

This repository contains independent Spring Boot microservices, each exposing a REST API backed by Spring Data JPA and an H2 database. The services are designed to be simple, self-contained, and easy to run individually.

## Modules

| Module | Description | Port | Base Path |
|--------|-------------|------|-----------|
| `student-ms` | Student management microservice | 8001 | `/students` |
| `teacher-ms` | Teacher management microservice | 8002 | `/teachers` |

## Tech Stack (common to all modules)

- Java 25
- Spring Boot 4.2.1
- Spring Web MVC
- Spring Data JPA
- H2 Database (file-based, persisted under each module's `src/main/resources`)
- Lombok
- Springdoc OpenAPI (Swagger UI)

## Module: student-ms (STUDENT-MS)

Manages student records.

### Entity: Student

| Field | Type | Description |
|-------|------|-------------|
| `id` | `Long` | Primary key, auto-generated |
| `name` | `String` | Student's full name |
| `age` | `int` | Student's age |
| `rollNo` | `String` | Roll number |
| `designation` | `String` | Class designation (e.g., class1, class2, ..., class12) |
| `grade` | `String` | Grade (e.g., A, B, ..., F) |

### REST API (`/students`)

| Operation | Method | Endpoint | Description |
|-----------|--------|----------|-------------|
| Create | `POST` | `/students` | Create a new student |
| Find all | `GET` | `/students` | Retrieve all students |
| Find by ID | `GET` | `/students/{id}` | Retrieve a student by ID (404 if not found) |
| Update by ID | `PUT` | `/students/{id}` | Update an existing student |
| Delete all | `DELETE` | `/students` | Delete all students (204 No Content) |

### Configuration

- `server.port=8001`
- `spring.datasource.url=jdbc:h2:file:./src/main/resources/studentdb`
- H2 Console: `http://localhost:8001/h2-console`

## Module: teacher-ms (TEACHER-MS)

Manages teacher records.

### Entity: Teacher

| Field | Type | Description |
|-------|------|-------------|
| `id` | `Long` | Primary key, auto-generated |
| `teacherId` | `String` | Teacher identifier |
| `name` | `String` | Teacher's full name |
| `age` | `int` | Teacher's age |
| `specializedSubjects` | `List<Subjects>` | Subjects the teacher specializes in |

### Subjects Enum

`MATHEMATICS`, `PHYSICS`, `CHEMISTRY`, `BIOLOGY`, `ENGLISH`, `HISTORY`, `GEOGRAPHY`, `COMPUTER_SCIENCE`, `ART`, `MUSIC`

### REST API (`/teachers`)

| Operation | Method | Endpoint | Description |
|-----------|--------|----------|-------------|
| Create | `POST` | `/teachers` | Create a new teacher |
| Find all | `GET` | `/teachers` | Retrieve all teachers |
| Find by ID | `GET` | `/teachers/{id}` | Retrieve a teacher by ID (404 if not found) |
| Update by ID | `PUT` | `/teachers/{id}` | Update an existing teacher |
| Delete all | `DELETE` | `/teachers` | Delete all teachers (204 No Content) |

### Configuration

- `server.port=8002`
- `spring.datasource.url=jdbc:h2:file:./src/main/resources/teacherdb`
- H2 Console: `http://localhost:8002/h2-console`

## Project Structure

```
mini-ms-services/
├── student-ms/                 # STUDENT-MS module
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/studentms/
│   │       │   ├── controller/StudentController.java
│   │       │   ├── entity/Student.java
│   │       │   ├── repository/StudentRepository.java
│   │       │   ├── service/StudentService.java
│   │       │   └── StudentMsApplication.java
│   │       └── resources/
│   │           └── application.properties
│   ├── build.gradle
│   ├── settings.gradle
│   ├── gradlew / gradlew.bat
│   ├── HELP.md
│   └── README.md
├── teacher-ms/                 # TEACHER-MS module
│   ├── src/
│   │   └── main/
│   │       ├── java/com/example/teacherms/
│   │       │   ├── controller/TeacherController.java
│   │       │   ├── entity/Teacher.java
│   │       │   ├── enums/Subjects.java
│   │       │   ├── repository/TeacherRepository.java
│   │       │   ├── service/TeacherService.java
│   │       │   └── TeacherMsApplication.java
│   │       └── resources/
│   │           └── application.properties
│   ├── build.gradle
│   ├── settings.gradle
│   ├── gradlew / gradlew.bat
│   ├── HELP.md
│   └── README.md
├── .github/
├── .idea/
└── README.md                   # This file
```

## Build & Run

Each module is a standalone Gradle project. Run commands from within the module directory.

### Prerequisites

- Java 25 (configured via Gradle toolchain in each `build.gradle`)
- Gradle wrapper (`gradlew` / `gradlew.bat`) is included in each module

### Compile

```powershell
# From within student-ms or teacher-ms directory
.\gradlew.bat compileJava
```

### Run a module

```powershell
# Runs STUDENT-MS on port 8001
cd student-ms
.\gradlew.bat bootRun

# Runs TEACHER-MS on port 8002
cd teacher-ms
.\gradlew.bat bootRun
```

### Run tests

```powershell
.\gradlew.bat test
```

## API Documentation (while running)

| Module | Swagger UI | OpenAPI Docs | H2 Console |
|--------|-----------|--------------|------------|
| student-ms | `http://localhost:8001/swagger-ui/index.html` | `http://localhost:8001/v3/api-docs` | `http://localhost:8001/h2-console` |
| teacher-ms | `http://localhost:8002/swagger-ui/index.html` | `http://localhost:8002/v3/api-docs` | `http://localhost:8002/h2-console` |

H2 Console credentials: user `sa`, no password. JDBC URLs are configured in each module's `application.properties`.

## License

This project is part of the `mini-ms-services` learning repository.