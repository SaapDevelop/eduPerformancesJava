package com.academy.usecase;  
// 📦 Define el paquete donde está la clase (organiza el proyecto)

// ====== IMPORTS ======
import com.academy.models.Assignment;           // 🧩 Modelo (entidad) de la base de datos
import com.academy.repository.AssignmentRepository; // 💾 Interfaz para operaciones con la BD
import org.springframework.stereotype.Service;  // 🧠 Indica que esta clase es un "servicio" (lógica de negocio)
import java.util.List;                          // 📋 Para listas de datos
import java.util.Optional;                      // ❓ Maneja valores que pueden o no existir

// ====== CLASE DE SERVICIO ======
@Service  // 🚀 Spring detecta esta clase como un servicio
public class AssignmentService {

    // 🔒 Dependencia del repositorio (permite conectar con la BD)
    private final AssignmentRepository repo;

    // ⚙️ Constructor con inyección de dependencias
    // Spring automáticamente pasa el repositorio correcto aquí
    public AssignmentService(AssignmentRepository repo) { 
        this.repo = repo; 
    }

    // ====== MÉTODOS CRUD ======

    // 🟢 CREATE → crea una nueva tarea (Assignment) en la BD
    public Assignment create(Assignment a) { 
        return repo.save(a); 
    }

    // 🔍 READ → busca una tarea por su ID
    // Optional evita errores si no se encuentra
    public Optional<Assignment> findById(String id) { 
        return repo.findById(id); 
    }

    // 📜 READ ALL → devuelve todas las tareas de la BD
    public List<Assignment> findAll() { 
        return repo.findAll(); 
    }

    // 🟡 UPDATE → actualiza una tarea existente
    // (save también sirve para actualizar si el ID ya existe)
    public Assignment update(Assignment a) { 
        return repo.save(a); 
    }

    // 🔴 DELETE → elimina una tarea por su ID
    public void delete(String id) { 
        repo.deleteById(id); 
    }
}
