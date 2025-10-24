package com.academy.repository;  
// 📦 Paquete donde se ubica la interfaz (organiza el código dentro del proyecto)


// ====== IMPORTS ======
import com.academy.models.Assignment;     // 🧩 Modelo que representa una tarea o asignación
import org.springframework.data.jpa.repository.JpaRepository; // ⚙️ Interfaz base de Spring Data JPA


// ====== REPOSITORIO ======

// 💾 Esta interfaz extiende JpaRepository, lo que le da acceso automático a todas las
// operaciones CRUD (Create, Read, Update, Delete) sin necesidad de implementarlas manualmente.
//
// 👇 Qué significa cada parte:
// - Assignment → Tipo de entidad (modelo) con el que trabaja el repositorio.
// - String → Tipo de dato del ID (clave primaria) de la entidad.
public interface AssignmentRepository extends JpaRepository<Assignment, String> { }

