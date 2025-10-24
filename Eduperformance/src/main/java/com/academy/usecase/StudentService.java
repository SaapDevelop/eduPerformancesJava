package com.academy.usecase;  
// 📦 Paquete donde se encuentra la clase (organiza la estructura del proyecto)


// ====== IMPORTS ======
import com.academy.models.Student;             // 🎓 Modelo que representa al estudiante
import com.academy.repository.StudentRepository; // 💾 Repositorio para manejar datos de estudiantes
import org.springframework.stereotype.Service; // 🧠 Marca esta clase como un "servicio" (lógica de negocio)
import java.util.List;                         // 📋 Para manejar listas de estudiantes
import java.util.Optional;                     // ❓ Para manejar valores opcionales (pueden no existir)


// ====== CLASE DE SERVICIO ======
@Service  // 🚀 Indica a Spring que esta clase pertenece a la capa de servicios
public class StudentService {

    // ====== DEPENDENCIA ======
    private final StudentRepository repo; // 💾 Permite acceder al repositorio de estudiantes

    // ⚙️ Constructor → Spring inyecta automáticamente el repositorio
    public StudentService(StudentRepository repo) { 
        this.repo = repo; 
    }

    // ====== MÉTODOS CRUD ======

    // 🟢 CREATE → Crea un nuevo estudiante y lo guarda en la base de datos
    public Student create(Student s) { 
        return repo.save(s); 
    }

    // 🔍 READ → Busca un estudiante por su ID
    // Optional evita errores si el estudiante no se encuentra
    public Optional<Student> findById(String id) { 
        return repo.findById(id); 
    }

    // 📜 READ ALL → Devuelve todos los estudiantes registrados en la base de datos
    public List<Student> findAll() { 
        return repo.findAll(); 
    }

    // 🟡 UPDATE → Actualiza la información de un estudiante existente
    // (save() también sirve para actualizar si el ID ya existe)
    public Student update(Student s) { 
        return repo.save(s); 
    }

    // 🔴 DELETE → Elimina un estudiante por su ID
    public void delete(String id) { 
        repo.deleteById(id); 
    }
}

