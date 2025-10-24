package com.academy.usecase;  
// 📦 Paquete donde se encuentra la clase (organiza el proyecto)


// ====== IMPORTS ======
import com.academy.models.Enrollment;           // 🧾 Modelo de inscripción (relación estudiante-curso)
import com.academy.models.Course;               // 📘 Modelo del curso
import com.academy.repository.EnrollmentRepository; // 💾 Repositorio para guardar inscripciones
import com.academy.repository.CourseRepository;     // 💾 Repositorio para acceder a los cursos
import org.springframework.stereotype.Service;  // 🧠 Marca la clase como "servicio" de lógica de negocio
import java.util.List;                          // 📋 Para listas de datos
import java.util.Optional;                      // ❓ Para manejar valores opcionales (pueden ser nulos)


// ====== CLASE DE SERVICIO ======
@Service  // 🚀 Spring detecta esta clase como un componente de servicio
public class EnrollmentService {

    // ====== DEPENDENCIAS ======
    private final EnrollmentRepository repo; // 💾 Maneja las operaciones CRUD de inscripciones
    private final CourseRepository courseRepo; // 💾 Permite acceder y actualizar cursos

    // ⚙️ Constructor → Spring inyecta automáticamente las dependencias (repositorios)
    public EnrollmentService(EnrollmentRepository repo, CourseRepository courseRepo) {
        this.repo = repo;
        this.courseRepo = courseRepo;
    }

    // ====== MÉTODOS PRINCIPALES ======

    // 🟢 ENROLL → Inscribe un estudiante a un curso
    public Enrollment enroll(Enrollment e) {
        // 🔍 Busca el curso al que se quiere inscribir el estudiante
        Optional<Course> c = courseRepo.findById(e.getCourseId());

        // ✅ Si el curso existe...
        if (c.isPresent()) {
            Course course = c.get();                // Obtiene el curso
            course.enrollStudent(e.getStudentId()); // ➕ Agrega el estudiante al curso
            courseRepo.save(course);                // 💾 Guarda los cambios del curso (actualiza lista de inscritos)
        }

        // 💾 Guarda la inscripción en la base de datos
        return repo.save(e);
    }

    // 🔍 READ → Busca una inscripción por su ID
    public Optional<Enrollment> findById(String id) { 
        return repo.findById(id); 
    }

    // 📜 READ ALL → Lista todas las inscripciones existentes
    public List<Enrollment> findAll() { 
        return repo.findAll(); 
    }

    // 🟡 UPDATE → Actualiza la información de una inscripción
    public Enrollment update(Enrollment e) { 
        return repo.save(e); 
    }

    // 🔴 DELETE → Elimina una inscripción por su ID
    public void delete(String id) { 
        repo.deleteById(id); 
    }
}
