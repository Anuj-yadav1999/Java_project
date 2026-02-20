package com.learn.bookstore.dto;

import com.learn.bookstore.model.Book;
import com.learn.bookstore.model.Genre;
import java.time.LocalDateTime;

// ============================================================================
// LESSON: RESPONSE DTO + STATIC FACTORY METHOD
// ============================================================================
// This record shapes what the API sends BACK to the client.
// We control exactly which fields are exposed (no internal details leaked).
// ============================================================================

public record BookResponse(
        Long id,
        String title,
        String description,
        String isbn,
        Double price,
        Integer pageCount,
        Genre genre,
        Boolean available,
        String authorName,
        LocalDateTime createdAt
) {
    // ========================================================================
    // LESSON: STATIC FACTORY METHOD
    // ========================================================================
    // A static method that creates an instance. Benefits over constructors:
    //   - Has a descriptive name (fromEntity is clearer than new BookResponse(...))
    //   - Can contain transformation logic
    //   - Can return cached instances or subtype instances
    //
    // LESSON: STATIC means this method belongs to the CLASS, not an instance.
    // You call it as: BookResponse.fromEntity(book)  — no "new" needed!
    // ========================================================================
    public static BookResponse fromEntity(Book book) {
        return new BookResponse(
                book.getId(),
                book.getTitle(),
                book.getDescription(),
                book.getIsbn(),
                book.getPrice(),
                book.getPageCount(),
                book.getGenre(),
                book.getAvailable(),
                book.getAuthor() != null ? book.getAuthor().getName() : "No author",
                book.getCreatedAt()
        );
    }
}
