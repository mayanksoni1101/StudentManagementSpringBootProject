# Student Management System

A backend application built with **Java and Spring Boot** to manage student records through RESTful APIs. The project demonstrates layered application design, Spring Data JPA, PostgreSQL persistence, DTO-based request/response handling, entity relationships, and pagination.

## Tech Stack

- **Language:** Java 25
- **Framework:** Spring Boot 4.2.0
- **Web:** Spring MVC / REST APIs
- **Persistence:** Spring Data JPA, Hibernate
- **Database:** PostgreSQL
- **Validation:** Jakarta Bean Validation
- **Boilerplate reduction:** Project Lombok
- **API documentation:** Springdoc OpenAPI
- **Build tool:** Maven

## Features

- Create, retrieve, update, and delete student records
- Retrieve a student by ID
- Search students by name
- Retrieve student records with pagination
- Use request and response DTOs to separate API payloads from entity classes
- Check for duplicate student email addresses
- Model relationships between students, addresses, courses, and enrollments
- Use enums for values such as gender, course status, and enrollment status
- Define validation constraints on student request fields

## Project Structure

The main application code is organized into the following areas:

```text
src/main/java/
└── in/student/
    ├── dto/
    │   ├── AddressRequest.java
    │   ├── AddressResponse.java
    │   ├── CourseRequest.java
    │   ├── CourseResponse.java
    │   ├── EnrollmentRequest.java
    │   ├── EnrollmentResponse.java
    │   ├── StudentRequest.java
    │   └── StudentResponse.java
    ├── entity/
    │   ├── Address.java
    │   ├── Course.java
    │   ├── Enrollment.java
    │   └── Student.java
    ├── enums/
    │   ├── CourseStatus.java
    │   ├── EnrollmentStatus.java
    │   └── Gender.java
    ├── exception/
    │   └── DuplicateEmailException.java
    ├── repository/
    │   ├── AddressRepository.java
    │   ├── CourseRepository.java
    │   ├── EnrollmentRepositroy.java
    │   └── StudentRepository.java
    └── service/
        ├── StudentController.java
        └── StudentService.java

src/main/resources/
└── application.properties

pom.xml
```

> The structure above highlights the main packages and files. Your repository may contain additional application and test files.

## Getting Started

### Prerequisites

Make sure you have the following installed:

- JDK 25
- Maven
- PostgreSQL
- Git (to clone the repository)

### 1. Clone the repository

```bash
git clone https://github.com/mayanksoni1101/StudentManagementSpringBootProject.git
cd StudentManagementSpringBootProject
```

### 2. Create the database

Create a PostgreSQL database named:

```sql
CREATE DATABASE student_db;
```

### 3. Configure the database connection

Open `src/main/resources/application.properties` and configure the PostgreSQL connection for your local environment.

Example:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/student_db
spring.datasource.username=YOUR_POSTGRES_USERNAME
spring.datasource.password=YOUR_POSTGRES_PASSWORD
```

Use your own local database credentials. Do not commit real passwords or other secrets to GitHub.

### 4. Run the application

From the project root, run:

```bash
mvn spring-boot:run
```

Alternatively, build the project and run the generated JAR:

```bash
mvn clean package
java -jar target/<generated-jar-name>.jar
```

The application will use the port configured in `application.properties` (Spring Boot's default is `8080` if no other port is configured).

## REST API Endpoints

The student API base path is:

```text
/api/v1/students
```

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/api/v1/students` | Create a student |
| GET | `/api/v1/students` | Get students with pagination |
| GET | `/api/v1/students/{id}` | Get a student by ID |
| PUT | `/api/v1/students/{id}` | Update a student |
| DELETE | `/api/v1/students/{id}` | Delete a student |
| GET | `/api/v1/students/search` | Search students by name |

You can test the endpoints using Postman or another REST client. Send JSON request bodies with the appropriate `Content-Type: application/json` header for create and update requests.

## API Documentation

The project includes Springdoc OpenAPI. Once the application is running, try opening the Swagger UI at:

```text
http://localhost:8080/swagger-ui/index.html
```

If the configured server port or API documentation path is different in your local configuration, use that configured value.

## Concepts Practiced

- Building RESTful APIs with Spring Boot
- Separating controller, service, repository, DTO, and entity responsibilities
- CRUD operations with Spring Data JPA
- Mapping DTOs to entities and entities to response DTOs
- Defining JPA entity relationships
- Using derived query methods in Spring Data repositories
- Checking for duplicate data before saving
- Pagination with Spring Data JPA
- Configuring PostgreSQL connectivity
- Using Jakarta Bean Validation annotations

## Future Improvements

- Add automated unit and integration tests
- Add centralized exception handling with consistent API error responses
- Ensure request validation is triggered at controller boundaries
- Add authentication and authorization
- Add API examples and screenshots

## Author

**Mayank Soni**

GitHub: [mayanksoni1101](https://github.com/mayanksoni1101)

---

If you find this project useful, feel free to explore the code and share feedback.
