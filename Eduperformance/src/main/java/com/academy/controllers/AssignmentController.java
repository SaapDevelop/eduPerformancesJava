package com.academy.controllers;  
// 📦 Paquete donde se agrupan los controladores (manejan las peticiones HTTP)


// ====== IMPORTS ======
import com.academy.models.Assignment;               // 🧩 Modelo que representa la entidad "Assignment"
import com.academy.usecase.AssignmentService;       // ⚙️ Servicio que contiene la lógica de negocio
import org.springframework.http.ResponseEntity;     // 📨 Manejo de respuestas HTTP
import org.springframework.web.bind.annotation.*;   // 🌐 Anotaciones REST (GET, POST, etc.)

import java.util.List;
import java.util.Optional;


// ====== CONTROLADOR REST ======
@RestController                                 // 🌍 Indica que esta clase maneja solicitudes HTTP tipo REST
@RequestMapping("/api/assignments")             // 📡 Define la ruta base del endpoint (URL principal)
public class AssignmentController {

    // ====== INYECCIÓN DE DEPENDENCIA ======
    private final AssignmentService service;    
    // 🔌 Conexión con la capa de servicio (AssignmentService)

    public AssignmentController(AssignmentService service) {
        // 🧱 Constructor que recibe el servicio (Spring lo inyecta automáticamente)
        this.service = service;
    }


    // ====== CREAR (POST) ======
    @PostMapping                              // ➕ POST /api/assignments
    public ResponseEntity<Assignment> create(@RequestBody Assignment a) {
        // 📥 @RequestBody → convierte el JSON recibido en un objeto Assignment
        Assignment created = service.create(a);          // 💾 Llama al servicio para guardar la tarea
        return ResponseEntity.ok(created);               // ✅ Devuelve la tarea creada con código 200 OK
    }


    // ====== BUSCAR POR ID (GET) ======
    @GetMapping("/{id}")                      // 🔍 GET /api/assignments/{id}
    public ResponseEntity<Assignment> get(@PathVariable String id) {
        // 🏷️ @PathVariable → toma el valor del ID desde la URL
        Optional<Assignment> a = service.findById(id);   // 🔎 Busca la tarea por su ID
        // 🧠 Si la tarea existe, retorna 200 OK, si no, 404 Not Found
        return a.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }


    // ====== LISTAR TODAS (GET) ======
    @GetMapping                               // 📋 GET /api/assignments
    public List<Assignment> list() {
        // 📚 Retorna una lista con todas las tareas almacenadas
        return service.findAll();
    }


    // ====== ACTUALIZAR (PUT) ======
    @PutMapping("/{id}")                      // ✏️ PUT /api/assignments/{id}
    public ResponseEntity<Assignment> update(@PathVariable String id, @RequestBody Assignment a) {
        // 📦 Verifica si la tarea existe antes de actualizar
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        a.setId(id);                           // 🔄 Se asegura de que el ID no cambie
        return ResponseEntity.ok(service.update(a)); // 💾 Actualiza y devuelve la tarea modificada
    }


    // ====== ELIMINAR (DELETE) ======
    @DeleteMapping("/{id}")                   // ❌ DELETE /api/assignments/{id}
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);                   // 🗑️ Llama al servicio para eliminar la tarea
        return ResponseEntity.noContent().build(); // ✅ Retorna 204 No Content (eliminación exitosa)
    }
}

