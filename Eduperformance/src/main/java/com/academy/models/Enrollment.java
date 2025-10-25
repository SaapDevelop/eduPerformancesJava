package com.academy.models;  

// ====== IMPORTS ======
import jakarta.persistence.*;     // ⚙️ Anotaciones JPA para mapear esta clase a la base de datos


// ====== ENTIDAD (Entity) ======
@Entity                           // 🏛️ Indica que esta clase será persistida como tabla
@Table(name = "enrollments")     // 🏷️ Nombre de la tabla en la BD ("enrollments")
public class Enrollment {

    // ====== CAMPOS / COLUMNAS ======
    @Id                           // 🔑 Clave primaria de la inscripción
    private String id;            
    private String studentId;     
    private String courseId;      
    private String grade;         
    private String status;        


    // ====== CONSTRUCTORES ======
    public Enrollment() {}
    // 🧱 Constructor vacío → obligatorio para frameworks JPA

    public Enrollment(String id, String studentId, String courseId, String status) {
        // ⚙️ Constructor para crear rápidamente una inscripción
        this.id = id;
        this.studentId = studentId;
        this.courseId = courseId;
        this.status = status;
    }


    // ====== GETTERS & SETTERS ======
    // 🔄 Métodos para acceder y modificar atributos privados

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }

    public String getCourseId() { return courseId; }
    public void setCourseId(String courseId) { this.courseId = courseId; }

    public String getGrade() { return grade; }
    public void setGrade(String grade) { this.grade = grade; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}

