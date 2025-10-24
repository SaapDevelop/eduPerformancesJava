package com.academy.usecase;  
// 📦 Paquete donde se encuentra la clase (organiza la estructura del proyecto)


// ====== IMPORTS ======
import com.academy.models.Submission;             // 📄 Modelo que representa una entrega de tarea
import com.academy.repository.SubmissionRepository; // 💾 Repositorio para manejar las entregas
import com.academy.repository.AssignmentRepository; // 💾 Repositorio para manejar las asignaciones
import com.academy.models.Assignment;             // 🧩 Modelo de la asignación (tarea)
import org.springframework.stereotype.Service;    // 🧠 Marca esta clase como un "servicio" de negocio
import java.util.List;                            // 📋 Para manejar listas de entregas
import java.util.Optional;                        // ❓ Para manejar valores opcionales (pueden no existir)


// ====== CLASE DE SERVICIO ======
@Service  // 🚀 Indica que esta clase pertenece a la capa de servicios (lógica del negocio)
public class SubmissionService {

    // ====== DEPENDENCIAS ======
    private final SubmissionRepository repo;       // 💾 Repositorio para guardar y consultar entregas
    private final AssignmentRepository assignmentRepo; // 💾 Repositorio para validar la existencia de tareas

    // ⚙️ Constructor → Spring inyecta automáticamente los repositorios
    public SubmissionService(SubmissionRepository repo, AssignmentRepository assignmentRepo) {
        this.repo = repo;
        this.assignmentRepo = assignmentRepo;
    }

    // ====== MÉTODOS PRINCIPALES ======

    // 🟢 SUBMIT → Registra una nueva entrega de tarea
    public Submission submit(Submission s) {
        // 🔍 Verifica si la tarea (assignment) asociada a esta entrega existe
        Optional<Assignment> a = assignmentRepo.findById(s.getAssignmentId());

        // ❌ Si no se encuentra la tarea, lanza un error (no permite guardar la entrega)
        if (a.isEmpty()) {
            throw new IllegalArgumentException("Assignment not found: " + s.getAssignmentId());
        }

        // 💾 Si existe, guarda la entrega en la base de datos
        return repo.save(s);
    }

    // 🔍 READ → Busca una entrega específica por su ID
    public Optional<Submission> findById(String id) { 
        return repo.findById(id); 
    }

    // 📜 READ ALL → Devuelve todas las entregas registradas
    public List<Submission> findAll() { 
        return repo.findAll(); 
    }

    // 🟡 UPDATE → Actualiza los datos de una entrega
    public Submission update(Submission s) { 
        return repo.save(s); 
    }

    // 🔴 DELETE → Elimina una entrega por su ID
    public void delete(String id) { 
        repo.deleteById(id); 
    }
}

