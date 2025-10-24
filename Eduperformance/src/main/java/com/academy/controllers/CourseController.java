package com.academy.controllers;

import com.academy.models.Course;
import com.academy.models.Professor;
import com.academy.usecase.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService service;
    public CourseController(CourseService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Course> create(@RequestBody Course c) {
        Optional<Professor> prof = Optional.ofNullable(c.getProfessor());
        if (prof.isEmpty() || prof.get().getId() == null) return ResponseEntity.badRequest().build();
        Course created = service.create(c);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Course> get(@PathVariable String id) {
        Optional<Course> c = service.findById(id);
        return c.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Course> list() { return service.findAll(); }

    @PutMapping("/{id}")
    public ResponseEntity<Course> update(@PathVariable String id, @RequestBody Course c) {
        if (!service.findById(id).isPresent()) return ResponseEntity.notFound().build();
        c.setId(id);
        return ResponseEntity.ok(service.update(c));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
