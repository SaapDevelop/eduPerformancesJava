package com.academy.models;

import jakarta.persistence.*;

@Entity
@Table(name = "professors")
public class Professor extends User {
    @Id
    private String id;
    private String department;
    private String specialty;

    public Professor() {}

    public Professor(String id, String fullName, String email, String department, String specialty) {
        super(fullName, email);
        this.id = id;
        this.department = department;
        this.specialty = specialty;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getSpecialty() { return specialty; }
    public void setSpecialty(String specialty) { this.specialty = specialty; }
}
