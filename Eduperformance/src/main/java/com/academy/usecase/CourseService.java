package com.academy.usecase;  
// 📦 Paquete donde se ubica la clase (organiza la estructura del proyecto)


// ====== IMPORTS ======
import com.academy.models.Course;               // 📘 Modelo del curso (entidad principal)
import com.academy.models.Professor;            // 👨‍🏫 Modelo del profesor (entidad relacionada)
import com.academy.repository.CourseRepository; // 💾 Repositorio para manejar los cursos en la BD
import com.academy.repository.ProfessorRepository; // 💾 Repositorio para manejar profesores
import org.springframework.stereotype.Service;  // 🧠 Marca esta clase como "servicio" (lógica de negocio)
import java.util.List;                          // 📋 Para manejar listas de datos
import java.util.Optional;                      // ❓ Para manejar valores opcionales (pueden ser nulos)


// ====== CLASE DE SERVICIO ======
@Service  // 🚀 Indica que esta clase es un componente de servicio de Spring
public class CourseService {

    // ====== DEPENDENCIAS ======
    // 💾 Repositorio para cursos
    private final CourseRepository repo;

    // 💾 Repositorio para profesores (relación entre curso y profesor)
    private final ProfessorRepository professorRepo;

    // ⚙️ Constructor: Spring inyecta automáticamente los repositorios
    public CourseService(CourseRepository repo, ProfessorRepository professorRepo) {
        this.repo = repo;
        this.professorRepo = professorRepo;
    }

    // ====== MÉTODOS CRUD ======

    // 🟢 CREATE → Crea un nuevo curso y lo guarda en la base de datos
    public Course create(Course c) { 
        return repo.save(c); 
    }

    // 🔍 READ → Busca un curso por su ID
    public Optional<Course> findById(String id) { 
        return repo.findById(id); 
    }

    // 📜 READ ALL → Obtiene todos los cursos registrados
    public List<Course> findAll() { 
        return repo.findAll(); 
    }

    // 🟡 UPDATE → Actualiza los datos de un curso existente
    // (save() detecta si el curso ya existe y lo actualiza)
    public Course update(Course c) { 
        return repo.save(c); 
    }

    // 🔴 DELETE → Elimina un curso por su ID
    public void delete(String id) { 
        repo.deleteById(id); 
    }

    // ====== MÉTODOS ADICIONALES ======

    // 👨‍🏫 Busca un profesor específico por su ID usando el repositorio de profesores
    public Optional<Professor> findProfessor(String professorId) {
        return professorRepo.findById(professorId);
    }
}

