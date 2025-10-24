package com.academy.controllers;

import com.academy.models.Professor;
import com.academy.usecase.ProfessorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/professors")
public class ProfessorController {
    private final ProfessorService service;
    public ProfessorController(ProfessorService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Professor> create(@RequestBody Professor p) {
        if (p.getId() == null) return ResponseEntity.badRequest().build();
        Professor created = service.create(p);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Professor> get(@PathVariable String id) {
        Optional<Professor> p = service.findById(id);
        return p.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Professor> list() { return service.findAll(); }

    @PutMapping("/{id}")
    public ResponseEntity<Professor> update(@PathVariable String id, @RequestBody Professor p) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        p.setId(id);
        return ResponseEntity.ok(service.update(p));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
