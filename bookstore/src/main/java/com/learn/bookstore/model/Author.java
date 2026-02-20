package com.learn.bookstore.model;

import jakarta.persistence.*;
import lombok.*;
import java.util.ArrayList;
import java.util.List;

// ============================================================================
// LESSON: CLASSES, OBJECTS & RELATIONSHIPS
// ============================================================================
// A class is a BLUEPRINT. An object is an INSTANCE of that class.
//   Author author = new Author();  // 'Author' is the class, 'author' is the object
//
// INHERITANCE: Author EXTENDS BaseEntity, so it automatically gets
// id, createdAt, updatedAt fields without writing them again.
//
// LESSON: @Entity tells JPA "this class maps to a database table"
// ============================================================================

@Entity
@Table(name = "authors")
@Getter
@Setter
@NoArgsConstructor   // Lombok: generates a no-argument constructor (JPA requires it)
@AllArgsConstructor  // Lombok: generates a constructor with ALL fields
@Builder             // Lombok: enables the Builder pattern (shown in service layer)
public class Author extends BaseEntity {

    @Column(nullable = false)
    private String name;

    private String biography;

    // ========================================================================
    // LESSON: ONE-TO-MANY RELATIONSHIP
    // ========================================================================
    // One Author can write MANY Books.
    // mappedBy = "author" means the Book entity owns the relationship
    // (Book table has the foreign key column).
    //
    // cascade = ALL means: if we save/delete an Author, also save/delete their Books.
    // orphanRemoval = true means: if a Book is removed from this list, delete it from DB.
    //
    // LESSON: GENERICS - List<Book> means "a List that holds Book objects only"
    // Without generics: List list = new ArrayList(); list.add("oops, a string!")
    // With generics:    List<Book> books; books.add("string") → COMPILER ERROR!
    // ========================================================================
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Book> books = new ArrayList<>();

    // Helper method to maintain bidirectional relationship
    public void addBook(Book book) {
        books.add(book);
        book.setAuthor(this); // 'this' refers to the current Author object
    }
}
