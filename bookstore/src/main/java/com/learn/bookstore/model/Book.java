package com.learn.bookstore.model;

import jakarta.persistence.*;
import lombok.*;

// ============================================================================
// LESSON: ENTITY CLASS with ALL key Java concepts in one place
// ============================================================================
// This class demonstrates:
// 1. Inheritance (extends BaseEntity)
// 2. Encapsulation (private fields + public getters/setters via Lombok)
// 3. Enums as field types (Genre)
// 4. Relationships (ManyToOne with Author)
// 5. Annotations (metadata that changes behavior)
// ============================================================================

@Entity
@Table(name = "books")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Book extends BaseEntity {

    // LESSON: ENCAPSULATION
    // Fields are PRIVATE (hidden from outside). Access is via getters/setters.
    // This protects data — you can add validation in setters later without
    // changing every place that uses this class.

    @Column(nullable = false)
    private String title;

    @Column(length = 2000)
    private String description;

    @Column(unique = true)
    private String isbn;

    private Double price;

    private Integer pageCount;

    // LESSON: @Enumerated stores the enum as a STRING in the database
    // Without this, it would store the ordinal (0, 1, 2...) which is fragile.
    @Enumerated(EnumType.STRING)
    private Genre genre;

    private Boolean available;

    // LESSON: MANY-TO-ONE RELATIONSHIP
    // Many Books belong to ONE Author.
    // @JoinColumn creates a foreign key column "author_id" in the books table.
    // FetchType.LAZY = don't load the Author until we actually access it (performance!)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "author_id")
    private Author author;

    // ========================================================================
    // LESSON: toString() — OVERRIDING a method from Object class
    // ========================================================================
    // Every Java class secretly extends Object. Object has toString(), equals(),
    // hashCode() methods. We can OVERRIDE them to customize behavior.
    @Override
    public String toString() {
        return "Book{title='%s', isbn='%s', genre=%s}".formatted(title, isbn, genre);
    }
}
