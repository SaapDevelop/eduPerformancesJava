package com.academy.models;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "students")
public class Student extends User {
    @Id
    private String id;
    private String career;
    private int semester;
    private LocalDate enrollmentDate;

    public Student() {}

    public Student(String id, String fullName, String email, String career, int semester, LocalDate enrollmentDate) {
        super(fullName, email);
        this.id = id;
        this.career = career;
        this.semester = semester;
        this.enrollmentDate = enrollmentDate;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getCareer() { return career; }
    public void setCareer(String career) { this.career = career; }

    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }

    public LocalDate getEnrollmentDate() { return enrollmentDate; }
    public void setEnrollmentDate(LocalDate enrollmentDate) { this.enrollmentDate = enrollmentDate; }
}
