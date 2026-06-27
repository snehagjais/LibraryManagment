package com.example.demo;

import jakarta.persistence.*;
import lombok.Data;


@Data                       // Lombok: generates getters, setters, toString
@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String address;


    // Default constructor
    public User() {}

    // Parameterized constructor
    public User(Long id, String name, String email,String address) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.address = address;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address= address;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name='" + name + "', email='" + email+ "', address='" + address + "'}";
    }
}
