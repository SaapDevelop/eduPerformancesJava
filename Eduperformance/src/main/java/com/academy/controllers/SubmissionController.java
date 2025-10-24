package com.academy.controllers;

import com.academy.models.Submission;
import com.academy.usecase.SubmissionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {
    private final SubmissionService service;
    public SubmissionController(SubmissionService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<Submission> submit(@RequestBody Submission s) {
        Submission created = service.submit(s);
        return ResponseEntity.ok(created);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Submission> get(@PathVariable String id) {
        Optional<Submission> s = service.findById(id);
        return s.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    public List<Submission> list() { return service.findAll(); }

    @PutMapping("/{id}")
    public ResponseEntity<Submission> update(@PathVariable String id, @RequestBody Submission s) {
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
