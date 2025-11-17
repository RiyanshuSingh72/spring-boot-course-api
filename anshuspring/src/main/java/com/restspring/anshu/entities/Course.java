package com.restspring.anshu.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// @Entity tells JPA that this class should be mapped to a database table
@Entity
public class Course {

    // @Id marks primary key
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto increment id
    private Long id;

    private String title;
    private String description;

    // Default constructor
    public Course() {}

    // Parameterized constructor
    public Course(Long id, String title, String description) {
        this.id = id;
        this.title = title;
        this.description = description;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }
}
