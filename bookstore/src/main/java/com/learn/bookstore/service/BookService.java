package com.learn.bookstore.service;

import com.learn.bookstore.dto.BookRequest;
import com.learn.bookstore.dto.BookResponse;
import com.learn.bookstore.model.Genre;
import java.util.List;

// ============================================================================
// LESSON: INTERFACE as a SERVICE CONTRACT
// ============================================================================
// Why define a service interface?
//   1. ABSTRACTION — the controller doesn't know (or care) about implementation
//   2. TESTABILITY — easy to create mock implementations for testing
//   3. FLEXIBILITY — swap implementations without changing controllers
//      (e.g., BookServiceImpl → BookServiceCachedImpl)
//
// In real projects, Spring's Dependency Injection will automatically
// wire the implementation to wherever this interface is used.
// ============================================================================

public interface BookService {

    BookResponse createBook(BookRequest request);

    BookResponse getBookById(Long id);

    List<BookResponse> getAllBooks();

    List<BookResponse> getBooksByGenre(Genre genre);

    List<BookResponse> searchBooks(String keyword);

    List<BookResponse> getBooksByPriceRange(Double min, Double max);

    BookResponse updateBook(Long id, BookRequest request);

    void deleteBook(Long id);
}
