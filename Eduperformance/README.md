# 📚 Online Tutoring System – Backend (Hexagonal Architecture)

## ✅ Overview
This project implements the backend services for an **online tutoring system**.  
It allows the management of **Students**, **Professors**, **Courses**, and **Enrollments**, using a **Hexagonal (Ports & Adapters)** architecture in **Java Spring Boot**.

The goal is to expose clean domain logic while keeping the infrastructure (HTTP, DB, persistence) decoupled.

---

## 🎯 Core Objectives
- Register and manage **students**.
- Register and manage **professors**.
- Create **courses** and associate them with professors.
- Enroll students into courses.
- Retrieve data about these entities using REST endpoints.

---

## 🧱 Architecture
This project follows **Hexagonal (Onion) Architecture**:

```
domain
 ├─ model (entities)
 ├─ gateway (interfaces/repositories)
 └─ usecases (business rules)

infrastructure
 ├─ controller (REST entry points)
 ├─ configuration (beans/wiring)
 └─ repository (Spring Data adapters)
```

✅ The **domain** remains framework-agnostic.  
✅ The **use cases** implement application logic.  
✅ Controllers & repositories act as **adapters**.

---

## 🗂️ Project Structure
```
src
 └── main
     └── java/com.example.academic
         ├── controllers/   ← Controladores REST
         ├── datasource/    ← Repositorios JPA
         ├── models/        ← Entidades del dominio
         ├── usecase/       ← Lógica de negocio
         └── AcademicApplication.java
```

---

## 🧠 Domain Models
### Student
- ID
- Name
- Email

### Professor
- ID
- Name
- Email
- Expertise

### Course
- ID
- Name
- Professor ID

### Enrollment
- ID
- Student ID
- Course ID

---

## 🧾 Implemented Use Cases (6)

### ✔ CreateStudentUseCase
Creates a new student and stores valid data.

### ✔ GetStudentUseCase
Returns a student by ID.

### ✔ CreateProfessorUseCase
Registers a professor with expertise.

### ✔ CreateCourseUseCase
Creates a course and links it to an existing professor.

### ✔ EnrollStudentUseCase
Enrolls a student into a course.

### ✔ GetEnrollmentUseCase
Retrieves an enrollment record by ID.

Each use case:
- contains business validation
- is wired through Spring configuration
- depends on domain gateways

---

## 🌐 REST Endpoints (examples)

### Students
POST `/student`  
GET  `/student/{id}`

### Professors
POST `/professor`

### Courses
POST `/course`

### Enrollment
POST `/enrollment`  
GET  `/enrollment/{id}`

> For POST requests, ensure **JSON body + Content-Type: application/json**.

---

## 🛢️ Persistence
Uses **H2 in-memory database**.

✅ Automatically created when the app runs  
✅ Visible at:

```
http://localhost:8080/h2-console
```

Default JDBC (from ZIP):
```
jdbc:h2:mem:testdb
```

Driver:
```
org.h2.Driver
```

Dialect:
```
org.hibernate.dialect.H2Dialect
```

User:
```
sa
```
Password:
```
<empty>
```

---

## 🧪 Testing with Postman
Create a POST request:

Headers:
```
Content-Type: application/json
```

Body example:
```json
{
  "name": "Algorithms",
  "professorId": "prof-1"
}
```

If you get:
```
415 Unsupported Media Type
```
→ You forgot `Content-Type: application/json`.

---

## 🚀 Running the Project
Requirements:
- Java 17+
- Maven

### Build:
```
mvn clean install
```

### Run:
```
mvn spring-boot:run
```

Server defaults to:
```
http://localhost:8080
```

---

## 💡 Notable Characteristics
- Clean separation of responsibilities
- Testable domain logic
- Framework-independent core
- Flexible adapters
- Easy future expansion

---

## 🗄️ Database Reset
Because H2 runs in memory:

- when you stop the application → data disappears
- each launch starts fresh

---

## 🔮 Possible Extensions (Optional)
(Not implemented yet, purely suggestions)

- authentication
- grades or assignments
- reporting
- pagination

---

## 👤 Author
Created by a student for academic purposes.

---

## 📄 License
This project is intended for educational use.

---

## 🧾 Instructor Presentation Notes
Highlight:
- Hexagonal decoupling benefits
- Business logic stored in use cases
- Domain integrity
- Reusable ports (gateways)

---

## ✅ Status
✅ Core functionality working  
✅ Tested via Postman  
✅ H2 database accessible  
✅ Domain rules enforced
