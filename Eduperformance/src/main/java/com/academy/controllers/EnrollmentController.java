package com.academy.controllers;

import com.academy.models.Enrollment;
import com.academy.usecase.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/enrollments")
public class EnrollmentController {
    private final EnrollmentService service;
    public EnrollmentController(EnrollmentService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Enrollment> enroll(@RequestBody Enrollment e) {
        Enrollment created = service.enroll(e);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Enrollment> get(@PathVariable String id) {
        Optional<Enrollment> e = service.findById(id);
        return e.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Enrollment> list() { return service.findAll(); }

    @PutMapping("/{id}")
    public ResponseEntity<Enrollment> update(@PathVariable String id, @RequestBody Enrollment e) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        e.setId(id);
        return ResponseEntity.ok(service.update(e));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
