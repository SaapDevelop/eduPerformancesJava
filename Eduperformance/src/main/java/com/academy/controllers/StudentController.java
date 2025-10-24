package com.academy.controllers;

import com.academy.models.Student;
import com.academy.usecase.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Student> create(@RequestBody Student s) {
        if (s.getId() == null) return ResponseEntity.badRequest().build();
        if (s.getEnrollmentDate() == null) s.setEnrollmentDate(LocalDate.now());
        Student created = service.create(s);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> get(@PathVariable String id) {
        Optional<Student> s = service.findById(id);
        return s.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Student> list() { return service.findAll(); }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable String id, @RequestBody Student s) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        s.setId(id);
        return ResponseEntity.ok(service.update(s));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
