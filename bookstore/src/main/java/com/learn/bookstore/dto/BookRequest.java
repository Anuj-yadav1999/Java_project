package com.learn.bookstore.dto;

import com.learn.bookstore.model.Genre;
import jakarta.validation.constraints.*;

// ============================================================================
// LESSON: RECORDS (Java 14+)
// ============================================================================
// A Record is an IMMUTABLE data carrier class.
// This single line auto-generates:
//   - private final fields for each parameter
//   - a constructor with all parameters
//   - getter methods (title(), isbn() — no "get" prefix)
//   - equals(), hashCode(), toString()
//
// Perfect for DTOs (Data Transfer Objects) — objects that just carry data
// between layers (controller ↔ service).
//
// LESSON: DTO PATTERN
// Why not use the Entity (Book) directly in the API?
//   1. Security: You don't want to expose internal fields (like id, createdAt)
//   2. Flexibility: API shape can differ from database shape
//   3. Validation: You can validate input separately from entity rules
// ============================================================================

// LESSON: VALIDATION ANNOTATIONS
// These annotations validate incoming data BEFORE your code processes it.
// Spring checks them automatically when you use @Valid in the controller.
public record BookRequest(

        @NotBlank(message = "Title is required")
        String title,

        @Size(max = 2000, message = "Description cannot exceed 2000 characters")
        String description,

        @Pattern(regexp = "^\\d{10,13}$", message = "ISBN must be 10-13 digits")
        String isbn,

        @Positive(message = "Price must be positive")
        Double price,

        @Min(value = 1, message = "Page count must be at least 1")
        Integer pageCount,

        @NotNull(message = "Genre is required")
        Genre genre,

        @NotNull(message = "Author ID is required")
        Long authorId
) {
    // Records can have custom methods too!
    public boolean isPremium() {
        return price != null && price > 50.0;
    }
}
