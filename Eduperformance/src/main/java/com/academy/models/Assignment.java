package com.academy.models;  
// 📦 Paquete que agrupa las clases del modelo (representan tablas en la BD)


// ====== IMPORTS ======
import jakarta.persistence.*;      // ⚙️ Anotaciones JPA para el mapeo a la base de datos
import java.time.LocalDate;        // 📅 Tipo de dato para manejar fechas sin hora


// ====== ENTIDAD (Entity) ======
@Entity                        // 🏛️ Indica que esta clase representa una tabla en la base de datos
@Table(name = "assignments")   // 🧩 Define el nombre de la tabla ("assignments")
public class Assignment {

    // ====== CAMPOS / COLUMNAS ======
    @Id                        // 🔑 Marca el campo como la clave primaria (Primary Key)
    private String id;          // 🪪 Identificador único de la tarea

    private String courseId;    // 📘 ID del curso al que pertenece la tarea
    private String title;       // 🏷️ Título de la tarea
    private String description; // 📝 Descripción de la tarea
    private LocalDate dueDate;  // ⏰ Fecha límite de entrega

    // ====== CONSTRUCTORES ======
    public Assignment() {}  
    // 🧱 Constructor vacío → Necesario para que JPA cree instancias automáticamente

    public Assignment(String id, String courseId, String title, String description, LocalDate dueDate) {
        // ⚙️ Constructor completo → permite crear tareas con todos los campos
        this.id = id;
        this.courseId = courseId;
        this.title = title;
        this.description = description;
        this.dueDate = dueDate;
    }

    // ====== GETTERS & SETTERS ======
    // 🔄 Métodos para acceder y modificar los atributos (encapsulamiento)
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public LocalDate getDueDate() { return dueDate; }
    public void setDueDate(LocalDate dueDate) { this.dueDate = dueDate; }
}

