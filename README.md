# Employee Management REST API

A Spring Boot 3 REST API for managing employees, built with Java 21, Spring Data JPA, H2, Validation, and Lombok.

## Tech Stack

| Technology | Version / Notes |
|------------|-----------------|
| Java | 21 |
| Spring Boot | 3.5.14 |
| Spring Data JPA | Hibernate |
| H2 Database | In-memory |
| Lombok | Boilerplate reduction |
| Jakarta Validation | Request validation |

## Project Structure

```
employee-management/
├── pom.xml
├── README.md
├── mvnw / mvnw.cmd
└── src/
    ├── main/
    │   ├── java/com/nandini/employeemanagement/
    │   │   ├── EmployeeManagementApplication.java
    │   │   ├── controller/
    │   │   │   └── EmployeeController.java
    │   │   ├── service/
    │   │   │   ├── EmployeeService.java
    │   │   │   └── EmployeeServiceImpl.java
    │   │   ├── repository/
    │   │   │   └── EmployeeRepository.java
    │   │   ├── entity/
    │   │   │   └── Employee.java
    │   │   └── exception/
    │   │       ├── EmployeeNotFoundException.java
    │   │       ├── ErrorResponse.java
    │   │       └── GlobalExceptionHandler.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/nandini/employeemanagement/
            └── EmployeeManagementApplicationTests.java
```

## Getting Started

### Prerequisites

- Java 21+ (project runs on Java 22 as well)
- No global Maven install required (use the wrapper)

### Run the application

```bash
cd employee-management
.\mvnw.cmd spring-boot:run
```

Base URL: **http://localhost:8081**

H2 Console: **http://localhost:8081/h2-console**

| Setting | Value |
|---------|-------|
| JDBC URL | `jdbc:h2:mem:employeedb` |
| Username | `sa` |
| Password | *(empty)* |

### Build and test

```bash
.\mvnw.cmd clean install
```

## API Endpoints

| Method | Endpoint | Description | Success Status |
|--------|----------|-------------|----------------|
| POST | `/employees` | Create employee | 201 Created |
| GET | `/employees` | List all employees | 200 OK |
| GET | `/employees/{id}` | Get employee by id | 200 OK |
| PUT | `/employees/{id}` | Update employee | 200 OK |
| DELETE | `/employees/{id}` | Delete employee | 204 No Content |

## Employee Model

```json
{
  "id": 1,
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "department": "Engineering",
  "salary": 75000.0
}
```

### Validation Rules

| Field | Rules |
|-------|-------|
| name | Required, not blank |
| email | Required, valid email format |
| department | Required, not blank |
| salary | Must be positive |

## Postman / cURL Examples

### 1. Create employee — `POST /employees`

**Request**

```http
POST http://localhost:8081/employees
Content-Type: application/json

{
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "department": "Engineering",
  "salary": 75000
}
```

**Response — 201 Created**

```json
{
  "id": 1,
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "department": "Engineering",
  "salary": 75000.0
}
```

---

### 2. Get all employees — `GET /employees`

**Request**

```http
GET http://localhost:8081/employees
```

**Response — 200 OK**

```json
[
  {
    "id": 1,
    "name": "Jane Doe",
    "email": "jane.doe@example.com",
    "department": "Engineering",
    "salary": 75000.0
  }
]
```

---

### 3. Get employee by id — `GET /employees/{id}`

**Request**

```http
GET http://localhost:8081/employees/1
```

**Response — 200 OK**

```json
{
  "id": 1,
  "name": "Jane Doe",
  "email": "jane.doe@example.com",
  "department": "Engineering",
  "salary": 75000.0
}
```

**Response — 404 Not Found** (invalid id)

```json
{
  "timestamp": "2026-05-26T22:00:00",
  "status": 404,
  "error": "Not Found",
  "message": "Employee not found with id: 99",
  "path": "/employees/99",
  "validationErrors": null
}
```

---

### 4. Update employee — `PUT /employees/{id}`

**Request**

```http
PUT http://localhost:8081/employees/1
Content-Type: application/json

{
  "name": "Jane Smith",
  "email": "jane.smith@example.com",
  "department": "Product",
  "salary": 82000
}
```

**Response — 200 OK**

```json
{
  "id": 1,
  "name": "Jane Smith",
  "email": "jane.smith@example.com",
  "department": "Product",
  "salary": 82000.0
}
```

---

### 5. Delete employee — `DELETE /employees/{id}`

**Request**

```http
DELETE http://localhost:8081/employees/1
```

**Response — 204 No Content** *(empty body)*

---

### 6. Validation error — `POST /employees` (invalid body)

**Request**

```http
POST http://localhost:8081/employees
Content-Type: application/json

{
  "name": "",
  "email": "not-an-email",
  "department": "",
  "salary": -100
}
```

**Response — 400 Bad Request**

```json
{
  "timestamp": "2026-05-26T22:00:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Validation failed",
  "path": "/employees",
  "validationErrors": {
    "name": "Name must not be blank",
    "email": "Email must be valid",
    "department": "Department must not be blank",
    "salary": "Salary must be a positive value"
  }
}
```

## Architecture

```
Client (Postman)
      │
      ▼
EmployeeController  ──►  EmployeeService  ──►  EmployeeRepository  ──►  H2 DB
      │
      ▼
GlobalExceptionHandler
```

- **Constructor injection** throughout (no field `@Autowired`)
- **`@RestControllerAdvice`** for centralized error handling
- **`ResponseEntity`** for explicit HTTP status codes

## License

This project is open source and available for learning and portfolio use.
