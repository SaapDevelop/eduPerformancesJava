package com.academy.repository;  

// ====== IMPORTS ======
import com.academy.models.Assignment;     // 🧩 Modelo que representa una tarea o asignación
import org.springframework.data.jpa.repository.JpaRepository; // ⚙️ Interfaz base de Spring Data JPA


// ====== REPOSITORIO ======

// 💾 Esta interfaz extiende JpaRepository, lo que le da acceso automático a todas las
// operaciones CRUD (Create, Read, Update, Delete) sin necesidad de implementarlas manualmente.

public interface AssignmentRepository extends JpaRepository<Assignment, String> { }

// 👇 Qué significa cada parte:
// - Assignment → Tipo de entidad (modelo) con el que trabaja el repositorio.
// - String → Tipo de dato del ID (clave primaria) de la entidad.

