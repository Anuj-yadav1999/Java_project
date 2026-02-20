package com.learn.bookstore.service;

import com.learn.bookstore.dto.BookRequest;
import com.learn.bookstore.dto.BookResponse;
import com.learn.bookstore.exception.DuplicateResourceException;
import com.learn.bookstore.exception.ResourceNotFoundException;
import com.learn.bookstore.model.Author;
import com.learn.bookstore.model.Book;
import com.learn.bookstore.model.Genre;
import com.learn.bookstore.repository.AuthorRepository;
import com.learn.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

// ============================================================================
// LESSON: DEPENDENCY INJECTION (DI) — The Heart of Spring
// ============================================================================
// DI means: instead of a class CREATING its own dependencies,
// they are PROVIDED (injected) from outside.
//
// WITHOUT DI (tight coupling):
//   class BookServiceImpl {
//       BookRepository repo = new BookRepository(); // creates its own dependency
//   }
//
// WITH DI (loose coupling):
//   class BookServiceImpl {
//       private final BookRepository repo; // injected by Spring!
//       BookServiceImpl(BookRepository repo) { this.repo = repo; }
//   }
//
// Spring manages the lifecycle of these objects (called "Beans") and
// injects them wherever needed. @RequiredArgsConstructor generates
// a constructor for all 'final' fields — Spring uses it for injection.
// ============================================================================

@Service             // Marks this as a Spring-managed service bean
@RequiredArgsConstructor // Lombok: generates constructor for final fields (enables DI)
@Slf4j               // Lombok: creates a logger → log.info("message")
@Transactional       // All methods run inside a database transaction
public class BookServiceImpl implements BookService {

    // These are INJECTED by Spring (constructor injection via @RequiredArgsConstructor)
    private final BookRepository bookRepository;
    private final AuthorRepository authorRepository;

    @Override
    public BookResponse createBook(BookRequest request) {
        // Check for duplicate ISBN
        if (bookRepository.existsByIsbn(request.isbn())) {
            throw new DuplicateResourceException(
                "Book with ISBN '%s' already exists".formatted(request.isbn())
            )
        }
        
        // Find the author (or throw exception)
        Author author = authorRepository.findById(request.authorId())
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Author", request.authorId()));

        // LESSON: BUILDER PATTERN (via Lombok @Builder)
        // Creates objects step by step instead of a giant constructor.
        // Much more readable when a class has many fields.
        Book book = Book.builder()
                .title(request.title())
                .description(request.description())
                .isbn(request.isbn())
                .price(request.price())
                .pageCount(request.pageCount())
                .genre(request.genre())
                .available(true)
                .author(author)
                .build();

        Book savedBook = bookRepository.save(book);
        log.info("Created book: {}", savedBook);

        return BookResponse.fromEntity(savedBook);
    }

    @Override
    @Transactional(readOnly = true)
    public BookResponse getBookById(Long id) {
        // ====================================================================
        // LESSON: Optional<T>
        // ====================================================================
        // findById returns Optional<Book>, not Book.
        // This FORCES you to handle the "not found" case:
        //
        //   .orElseThrow() → throws exception if empty
        //   .orElse(default) → returns a default value if empty
        //   .isPresent() → checks if value exists
        //   .ifPresent(b -> ...) → runs code only if value exists
        //   .map(b -> ...) → transforms the value if present
        // ====================================================================
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Book", id));

        return BookResponse.fromEntity(book);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getAllBooks() {
        // ====================================================================
        // LESSON: STREAMS, LAMBDAS & FUNCTIONAL PROGRAMMING
        // ====================================================================
        // Java Streams process collections in a functional pipeline style.
        //
        // .stream()    → creates a Stream from the List
        // .map(...)    → transforms each element (Book → BookResponse)
        // .toList()    → collects results into a new List
        //
        // LAMBDA: (book) -> BookResponse.fromEntity(book)
        // This is a short inline function. Equivalent to:
        //   new Function<Book, BookResponse>() {
        //       public BookResponse apply(Book book) {
        //           return BookResponse.fromEntity(book);
        //       }
        //   }
        //
        // METHOD REFERENCE: BookResponse::fromEntity
        // An even shorter form when the lambda just calls one method.
        // book -> BookResponse.fromEntity(book)  ←→  BookResponse::fromEntity
        // ====================================================================
        return bookRepository.findAll().stream()
                .map(BookResponse::fromEntity)  // method reference
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getBooksByGenre(Genre genre) {
        return bookRepository.findByGenre(genre).stream()
                .map(BookResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> searchBooks(String keyword) {
        // LESSON: MORE STREAM OPERATIONS
        return bookRepository.findByTitleContainingIgnoreCase(keyword).stream()
                .filter(book -> book.getAvailable())  // filter: keep only matching items
                .sorted((a, b) -> a.getTitle().compareToIgnoreCase(b.getTitle())) // sort
                .map(BookResponse::fromEntity)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookResponse> getBooksByPriceRange(Double min, Double max) {
        return bookRepository.findBooksInPriceRange(min, max).stream()
                .map(BookResponse::fromEntity)
                .toList();
    }

    @Override
    public BookResponse updateBook(Long id, BookRequest request) {
        Book existingBook = bookRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Book", id));

        Author author = authorRepository.findById(request.authorId())
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Author", request.authorId()));

        // Update fields
        existingBook.setTitle(request.title());
        existingBook.setDescription(request.description());
        existingBook.setIsbn(request.isbn());
        existingBook.setPrice(request.price());
        existingBook.setPageCount(request.pageCount());
        existingBook.setGenre(request.genre());
        existingBook.setAuthor(author);

        // JPA auto-saves changes to managed entities within a transaction,
        // but explicit save makes intent clear.
        Book updatedBook = bookRepository.save(existingBook);
        log.info("Updated book: {}", updatedBook);

        return BookResponse.fromEntity(updatedBook);
    }

    @Override
    public void deleteBook(Long id) {
        if (!bookRepository.existsById(id)) {
            throw ResourceNotFoundException.forEntity("Book", id);
        }
        bookRepository.deleteById(id);
        log.info("Deleted book with id: {}", id);
    }
}
