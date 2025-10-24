package com.academy.usecase;  
// 📦 Paquete donde se encuentra la clase (organiza el código dentro del proyecto)


// ====== IMPORTS ======
import com.academy.models.Professor;           // 👨‍🏫 Modelo que representa al profesor
import com.academy.repository.ProfessorRepository; // 💾 Repositorio para manejar profesores en la BD
import org.springframework.stereotype.Service; // 🧠 Marca esta clase como un servicio de lógica de negocio
import java.util.List;                         // 📋 Para listas de profesores
import java.util.Optional;                     // ❓ Para manejar valores opcionales (pueden no existir)


// ====== CLASE DE SERVICIO ======
@Service  // 🚀 Indica a Spring que esta clase pertenece a la capa de servicios
public class ProfessorService {

    // ====== DEPENDENCIA ======
    private final ProfessorRepository repo; // 💾 Acceso al repositorio de profesores

    // ⚙️ Constructor → Spring inyecta automáticamente el repositorio
    public ProfessorService(ProfessorRepository repo) { 
        this.repo = repo; 
    }

    // ====== MÉTODOS CRUD ======

    // 🟢 CREATE → Crea un nuevo profesor y lo guarda en la base de datos
    public Professor create(Professor p) { 
        return repo.save(p); 
    }

    // 🔍 READ → Busca un profesor por su ID
    // Optional evita errores si el profesor no existe
    public Optional<Professor> findById(String id) { 
        return repo.findById(id); 
    }

    // 📜 READ ALL → Devuelve la lista completa de profesores registrados
    public List<Professor> findAll() { 
        return repo.findAll(); 
    }

    // 🟡 UPDATE → Actualiza la información de un profesor existente
    // (save() sirve también para actualizar si el ID ya existe)
    public Professor update(Professor p) { 
        return repo.save(p); 
    }

    // 🔴 DELETE → Elimina un profesor por su ID
    public void delete(String id) { 
        repo.deleteById(id); 
    }
}

