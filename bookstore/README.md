# Bookstore REST API — Learn Java + Spring Boot

A complete project to learn **Java** and **Spring Boot** by building a real REST API.

## Quick Start

```bash
# Make sure you have Java 17+ and Maven installed
java -version
mvn -version

# Run the application
cd bookstore
mvn spring-boot:run

# The API starts at http://localhost:8080
# H2 Database Console at http://localhost:8080/h2-console (JDBC URL: jdbc:h2:mem:bookstoredb)
```

## Java Concepts Covered (Read Files in This Order)

### 1. Enums — `model/Genre.java`
- Fixed set of constants (type-safe alternatives to magic strings)
- Enum fields, constructors, and methods

### 2. Abstract Classes & Inheritance — `model/BaseEntity.java`
- Abstract class as a reusable blueprint
- Fields shared across entities (id, timestamps)
- JPA lifecycle hooks (`@PrePersist`, `@PreUpdate`)

### 3. Classes & OOP — `model/Author.java`, `model/Book.java`
- Encapsulation (private fields, public accessors)
- Inheritance (`extends BaseEntity`)
- Relationships (`@OneToMany`, `@ManyToOne`)
- Generics (`List<Book>`)
- Method overriding (`toString()`)
- Builder pattern (via Lombok `@Builder`)

### 4. Records (Modern Java) — `dto/BookRequest.java`, `dto/BookResponse.java`
- Immutable data carriers (auto-generates constructor, getters, equals, hashCode, toString)
- DTO pattern (separate API shape from database shape)
- Validation annotations (`@NotBlank`, `@Size`, `@Positive`)
- Static factory methods (`BookResponse.fromEntity()`)

### 5. Interfaces — `repository/BookRepository.java`, `service/BookService.java`
- Contracts that define behavior without implementation
- Spring Data JPA's derived query methods
- Programming to an interface (loose coupling)

### 6. Optional — `service/BookServiceImpl.java`
- Safe handling of potentially null values
- `orElseThrow()`, `orElse()`, `map()`, `ifPresent()`

### 7. Streams & Lambdas — `service/BookServiceImpl.java`
- `stream()`, `map()`, `filter()`, `sorted()`, `collect()`
- Lambda expressions: `book -> book.getTitle()`
- Method references: `BookResponse::fromEntity`

### 8. Exception Handling — `exception/` package
- Exception hierarchy (checked vs unchecked)
- Custom exceptions
- `@RestControllerAdvice` for global error handling

### 9. Dependency Injection — `service/BookServiceImpl.java`, `controller/BookController.java`
- Constructor injection (via `@RequiredArgsConstructor`)
- Spring IoC Container manages object creation and wiring

### 10. REST APIs & Annotations — `controller/BookController.java`
- HTTP methods → CRUD operations
- `@GetMapping`, `@PostMapping`, `@PutMapping`, `@DeleteMapping`
- `@PathVariable`, `@RequestParam`, `@RequestBody`, `@Valid`

### 11. Configuration & Beans — `config/AppConfig.java`, `application.yml`
- `@Configuration`, `@Bean` definitions
- Bean lifecycle and singleton scope
- YAML-based externalized configuration

---

## API Endpoints — Try These!

### Authors
| Method | URL                  | Description       |
|--------|----------------------|-------------------|
| POST   | `/api/authors`       | Create an author  |
| GET    | `/api/authors`       | List all authors  |
| GET    | `/api/authors/{id}`  | Get author by ID  |

### Books
| Method | URL                          | Description              |
|--------|------------------------------|--------------------------|
| POST   | `/api/books`                 | Create a book            |
| GET    | `/api/books`                 | List all books           |
| GET    | `/api/books/{id}`            | Get book by ID           |
| GET    | `/api/books/genre/{genre}`   | Filter by genre          |
| GET    | `/api/books/search?keyword=` | Search by title          |
| GET    | `/api/books/price?min=&max=` | Filter by price range    |
| PUT    | `/api/books/{id}`            | Update a book            |
| DELETE | `/api/books/{id}`            | Delete a book            |

---

## Test with cURL

```bash
# Get all books (pre-seeded data)
curl http://localhost:8080/api/books | json_pp

# Get all authors
curl http://localhost:8080/api/authors | json_pp

# Create a new author
curl -X POST http://localhost:8080/api/authors \
  -H "Content-Type: application/json" \
  -d '{"name": "Joshua Bloch", "biography": "Author of Effective Java"}'

# Create a new book (use authorId from the response above)
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{
    "title": "Effective Java",
    "description": "Best practices for the Java platform",
    "isbn": "9780134685991",
    "price": 45.99,
    "pageCount": 416,
    "genre": "TECHNOLOGY",
    "authorId": 4
  }'

# Search books by title
curl "http://localhost:8080/api/books/search?keyword=clean"

# Filter by genre
curl http://localhost:8080/api/books/genre/FANTASY

# Filter by price range
curl "http://localhost:8080/api/books/price?min=10&max=30"

# Test validation (missing required field → 400 error)
curl -X POST http://localhost:8080/api/books \
  -H "Content-Type: application/json" \
  -d '{"title": "", "genre": null, "authorId": null}'
```

## Project Structure

```
src/main/java/com/learn/bookstore/
├── BookstoreApplication.java          ← Entry point
├── model/                             ← Database entities (Java OOP)
│   ├── BaseEntity.java                   Abstract class, inheritance
│   ├── Genre.java                        Enum
│   ├── Author.java                       Entity, relationships
│   └── Book.java                         Entity, encapsulation
├── dto/                               ← Data Transfer Objects (Records)
│   ├── BookRequest.java                  Input validation
│   ├── BookResponse.java                 Static factory method
│   ├── AuthorRequest.java
│   └── AuthorResponse.java              Streams & lambdas
├── repository/                        ← Data access (Interfaces)
│   ├── BookRepository.java               Spring Data JPA, Optional
│   └── AuthorRepository.java
├── service/                           ← Business logic (DI, Streams)
│   ├── BookService.java                  Service interface
│   ├── BookServiceImpl.java              Streams, Optional, DI
│   └── AuthorService.java
├── controller/                        ← REST endpoints (Annotations)
│   ├── BookController.java               Full CRUD REST API
│   └── AuthorController.java
├── exception/                         ← Error handling
│   ├── ResourceNotFoundException.java    Custom exception
│   ├── DuplicateResourceException.java
│   ├── ErrorResponse.java                Error DTO
│   └── GlobalExceptionHandler.java       @ControllerAdvice
└── config/                            ← Spring configuration
    ├── AppConfig.java                    @Bean definitions
    └── DataSeeder.java                   Sample data on startup
```
