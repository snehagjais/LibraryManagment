package com.example.demo;


import jakarta.persistence.*;
import lombok.Data;

public class Author {


    private Long id;
    private String firstName;
    private String lastName;

    // Default constructor
    public Author() {}

    // Parameterized constructor
    public Author(Long id, String firstName, String lastName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
    }

    // Convenience method to get full name
    public String getFullName() {
        return firstName + " " + lastName;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    @Override
    public String toString() {
        return "Author{id=" + id + ", name='" + getFullName() + "'}";
    }
}
