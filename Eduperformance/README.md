
# 🎓 Academic Management System – Spring Boot (CRUD + REST API + MVC + H2)

Bienvenido al **Academic Management System**, un proyecto educativo desarrollado con Spring Boot para gestionar entidades académicas como estudiantes, profesores, cursos, tareas, matrículas y calificaciones.  
Este proyecto demuestra fundamentos sólidos de **POO**, arquitectura limpia, REST API y buenas prácticas backend.

---

## 🚀 Objetivos del Proyecto

✅ Modelado de objetos reales (POO)  
✅ CRUD completo para 6 entidades  
✅ API REST funcional  
✅ Patrón MVC  
✅ Base de datos H2  
✅ Pruebas con Postman  
✅ Arquitectura mantenible

---

## 🧱 Arquitectura del Proyecto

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

### 📦 Models (POO)
- 👤 Student
- 👨‍🏫 Teacher
- 📚 Course
- 📝 Task
- 🧾 Enrollment
- 🎯 Grade

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Propósito |
|------------|-----------|
| ☕ Java 17 | Lenguaje |
| 🌱 Spring Boot | Backend |
| 🔌 Spring Web | API REST |
| 🗄️ H2 Database | BD embebida |
| 📦 Maven | Dependencias |
| 📬 Postman | Pruebas |

---

## ⚙️ Instalación y Ejecución

### ✅ 1. Clonar repositorio
```bash
git clone <ruta-del-repositorio>
cd academic-management
```

### ✅ 2. Ejecutar con Maven
```bash
mvn spring-boot:run
```

### ✅ 3. Abrir servidor
🌍 `http://localhost:8080`

### ✅ 4. H2 Database Console
💻 `http://localhost:8080/h2-console`

**Credenciales:**
- JDBC URL: `jdbc:h2:mem:testdb`
- Usuario: `sa`
- Password: *(vacía)*

---

## 🧠 Flujo de Datos

```mermaid
sequenceDiagram
Client ->> Controller: HTTP Request (JSON)
Controller ->> UseCase: Procesar datos
UseCase ->> Repository: Consultar/Guardar
Repository ->> Database: Persistencia
UseCase ->> Controller: Respuesta procesada
Controller ->> Client: JSON Response
```

Demuestra:
- Encapsulación 🔐
- Abstracción 🎭
- Modularidad 🧩
- Responsabilidad única 🧠

---

## 🔁 Endpoints REST Principales

### 👤 Students
| Método | Endpoint | Acción |
|--------|----------|--------|
| GET | `/students` | Listar |
| POST | `/students` | Crear |
| GET | `/students/{id}` | Detalle |
| PUT | `/students/{id}` | Actualizar |
| DELETE | `/students/{id}` | Eliminar |

*(Similar para Teacher, Course, Task, etc.)*

---

## 📬 Pruebas con Postman

### Crear estudiante
📌 `POST http://localhost:8080/students`

Body (JSON):
```json
{
  "name":"Carlos Lopez",
  "email":"carlos@example.com"
}
```

### Test opcional (pestaña Tests)
```js
let body = pm.response.json();
pm.environment.set("studentId", body.id);
pm.test("student created", () => pm.response.to.have.status(200));
```

---

## 🗃️ Base de Datos H2

🧠 La BD es **in-memory**
- Perfecta para pruebas
- Se reinicia al cerrar la app
- Fácil de usar para demos

---

## 🇺🇸 English Summary

This project demonstrates:
- CRUD REST operations
- Clean architecture
- H2 database integration
- Use case driven logic
- Spring Boot REST controllers

Run:
```bash
mvn spring-boot:run
```

---

## 📜 Licencia
Uso académico y demostrativo.

---

## 🙌 Autor
Creado para fines educativos y de presentación ante docentes.


