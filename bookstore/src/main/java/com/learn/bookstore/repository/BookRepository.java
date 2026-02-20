package com.learn.bookstore.repository;

import com.learn.bookstore.model.Book;
import com.learn.bookstore.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

// ============================================================================
// LESSON: INTERFACES
// ============================================================================
// An Interface is a CONTRACT — it says WHAT methods must exist,
// but NOT how they work. The implementation is provided by whoever
// "implements" the interface.
//
// Think of it like a job description:
//   Interface = "Must be able to: save books, find books, delete books"
//   Implementation = the actual person doing the work
//
// LESSON: GENERICS in action — JpaRepository<Book, Long>
//   Book = the entity type this repository manages
//   Long = the type of the entity's primary key (id)
//
// LESSON: SPRING DATA JPA MAGIC
// You DON'T need to write SQL or implement these methods!
// Spring automatically generates the implementation at runtime by:
//   1. Looking at the method NAME (findByGenre → SELECT * WHERE genre = ?)
//   2. Using the entity's field names to build queries
// ============================================================================

@Repository  // Marks this as a Spring-managed data access component
public interface BookRepository extends JpaRepository<Book, Long> {

    // Spring auto-generates: SELECT * FROM books WHERE genre = ?
    List<Book> findByGenre(Genre genre);

    // Spring auto-generates: SELECT * FROM books WHERE available = true
    List<Book> findByAvailableTrue();

    // Derived query: finds by title, case-insensitive, partial match
    List<Book> findByTitleContainingIgnoreCase(String keyword);

    // LESSON: Optional<T> — a container that may or may not hold a value.
    // Instead of returning null (which causes NullPointerException),
    // Optional forces you to handle the "not found" case explicitly.
    Optional<Book> findByIsbn(String isbn);

    // Custom JPQL query when method naming gets too complex
    @Query("SELECT b FROM Book b WHERE b.price BETWEEN :min AND :max ORDER BY b.price")
    List<Book> findBooksInPriceRange(@Param("min") Double min, @Param("max") Double max);

    // Check existence without loading the entity
    boolean existsByIsbn(String isbn);
}
