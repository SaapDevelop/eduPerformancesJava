package com.academy.models;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "courses")
public class Course {
    @Id
    private String id;
    private String name;
    private int credits;
    private String schedule;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "professor_id")
    private Professor professor;

    @ElementCollection
    private List<String> studentIds = new ArrayList<>();

    public Course() {}

    public Course(String id, String name, int credits, Professor professor, String schedule) {
        this.id = id;
        this.name = name;
        this.credits = credits;
        this.professor = professor;
        this.schedule = schedule;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }

    public Professor getProfessor() { return professor; }
    public void setProfessor(Professor professor) { this.professor = professor; }

    public String getSchedule() { return schedule; }
    public void setSchedule(String schedule) { this.schedule = schedule; }

    public List<String> getStudentIds() { return studentIds; }
    public void enrollStudent(String studentId) { if(!studentIds.contains(studentId)) studentIds.add(studentId); }
    public void removeStudent(String studentId) { studentIds.remove(studentId); }
}
