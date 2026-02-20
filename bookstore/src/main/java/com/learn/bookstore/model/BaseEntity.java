package com.learn.bookstore.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

// ============================================================================
// LESSON: ABSTRACT CLASSES & INHERITANCE
// ============================================================================
// Abstract class = a class that CANNOT be instantiated directly.
// It serves as a BLUEPRINT for other classes.
//
// Why use it here?
// - Every database entity needs an id, createdAt, updatedAt.
// - Instead of repeating these fields in every entity, we define them ONCE here.
// - Other entities will EXTEND (inherit from) this class.
//
// Abstract vs Interface:
// - Abstract class: can have state (fields) + partial implementation
// - Interface: defines a contract (what methods must exist), no state
// ============================================================================

// LESSON: @MappedSuperclass tells JPA "don't create a table for this class,
// but include its fields in child entity tables"
@MappedSuperclass
@Getter  // Lombok: auto-generates all getter methods
@Setter  // Lombok: auto-generates all setter methods
public abstract class BaseEntity {

    // LESSON: @Id marks the primary key. @GeneratedValue auto-increments it.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    // LESSON: @PrePersist runs BEFORE the entity is first saved to the database
    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    // LESSON: @PreUpdate runs BEFORE the entity is updated in the database
    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
