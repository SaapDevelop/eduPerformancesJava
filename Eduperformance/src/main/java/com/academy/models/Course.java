package com.academy.models;  

// ====== IMPORTS ======
import jakarta.persistence.*;         // ⚙️ Anotaciones JPA para mapear datos a la base
import java.util.ArrayList;
import java.util.List;


// ====== ENTIDAD (Entity) ======
@Entity                               // 🏛️ Indica que esta clase será una tabla en la BD
@Table(name = "courses")              // 🏷️ Define el nombre de la tabla ("courses")
public class Course {

    // ====== CAMPOS / COLUMNAS ======
    @Id                                // 🔑 Clave primaria de la entidad
    private String id;

    private String name;              
    private int credits;              
    private String schedule;          

    // ====== RELACIÓN CON OTRA ENTIDAD ======
    @ManyToOne(fetch = FetchType.LAZY)   // 👥 Muchos cursos pueden tener un solo profesor
    @JoinColumn(name = "professor_id")   // 🏷️ FK apuntando a la tabla de profesores
    private Professor professor;

    // ====== COLECCIÓN BÁSICA ======
    @ElementCollection                    // 🧾 Lista de IDs simples (sin entidad propia)
    private List<String> studentIds = new ArrayList<>();   // 🧑‍🎓 IDs de estudiantes inscritos


    // ====== CONSTRUCTORES ======
    public Course() {}
    // 🧱 Constructor vacío (obligatorio para JPA por reflexión)

    public Course(String id, String name, int credits, Professor professor, String schedule) {
        // ⚙️ Constructor completo → permite crear cursos con todas sus propiedades
        this.id = id;
        this.name = name;
        this.credits = credits;
        this.professor = professor;
        this.schedule = schedule;
    }

    // ====== GETTERS & SETTERS ======
    // 🔄 Métodos de acceso (encapsulamiento) ─ permiten leer y modificar campos priv.
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public List<String> getStudentIds() { return studentIds; }

}