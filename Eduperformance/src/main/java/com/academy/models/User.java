package com.academy.models;

import jakarta.persistence.MappedSuperclass;

@MappedSuperclass
public abstract class User {
    protected String fullName;
    protected String email;

    public User() {}

    public User(String fullName, String email) {
        this.fullName = fullName;
        this.email = email;
    }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}
