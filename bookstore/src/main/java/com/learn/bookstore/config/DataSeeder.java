package com.learn.bookstore.config;

import com.learn.bookstore.model.Author;
import com.learn.bookstore.model.Book;
import com.learn.bookstore.model.Genre;
import com.learn.bookstore.repository.AuthorRepository;
import com.learn.bookstore.repository.BookRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

// ============================================================================
// LESSON: CommandLineRunner — runs code AFTER Spring Boot starts up
// ============================================================================
// This is a FUNCTIONAL INTERFACE (an interface with exactly one abstract method).
// We implement it to seed the database with sample data on startup.
// ============================================================================

@Component
@RequiredArgsConstructor
@Slf4j
public class DataSeeder implements CommandLineRunner {

    private final AuthorRepository authorRepository;
    private final BookRepository bookRepository;

    @Override
    public void run(String... args) {
        if (authorRepository.count() > 0) {
            return; // already seeded
        }

        log.info("Seeding database with sample data...");

        Author tolkien = authorRepository.save(Author.builder()
                .name("J.R.R. Tolkien")
                .biography("English writer and philologist, author of The Lord of the Rings")
                .build());

        Author martin = authorRepository.save(Author.builder()
                .name("Robert C. Martin")
                .biography("Software engineer and author, known as 'Uncle Bob'")
                .build());

        Author rowling = authorRepository.save(Author.builder()
                .name("J.K. Rowling")
                .biography("British author, best known for the Harry Potter series")
                .build());

        bookRepository.save(Book.builder()
                .title("The Lord of the Rings")
                .description("An epic fantasy novel about the quest to destroy the One Ring")
                .isbn("9780544003415")
                .price(29.99)
                .pageCount(1178)
                .genre(Genre.FANTASY)
                .available(true)
                .author(tolkien)
                .build());

        bookRepository.save(Book.builder()
                .title("The Hobbit")
                .description("A fantasy novel about Bilbo Baggins' adventure")
                .isbn("9780547928227")
                .price(14.99)
                .pageCount(310)
                .genre(Genre.FANTASY)
                .available(true)
                .author(tolkien)
                .build());

        bookRepository.save(Book.builder()
                .title("Clean Code")
                .description("A handbook of agile software craftsmanship")
                .isbn("9780132350884")
                .price(39.99)
                .pageCount(464)
                .genre(Genre.TECHNOLOGY)
                .available(true)
                .author(martin)
                .build());

        bookRepository.save(Book.builder()
                .title("Clean Architecture")
                .description("A guide to software structure and design")
                .isbn("9780134494166")
                .price(34.99)
                .pageCount(432)
                .genre(Genre.TECHNOLOGY)
                .available(true)
                .author(martin)
                .build());

        bookRepository.save(Book.builder()
                .title("Harry Potter and the Philosopher's Stone")
                .description("The first book in the Harry Potter series")
                .isbn("9780747532699")
                .price(19.99)
                .pageCount(332)
                .genre(Genre.FANTASY)
                .available(true)
                .author(rowling)
                .build());

        log.info("Database seeded with {} authors and {} books",
                authorRepository.count(), bookRepository.count());
    }
}
