package com.learn.bookstore.exception;

// ============================================================================
// LESSON: EXCEPTION HANDLING in Java
// ============================================================================
// Exceptions are Java's way of handling errors gracefully.
//
// Exception hierarchy:
//   Throwable
//   ├── Error (serious, don't catch: OutOfMemoryError)
//   └── Exception
//       ├── Checked Exceptions (MUST handle: IOException, SQLException)
//       └── RuntimeException — Unchecked (optional to handle)
//           ├── NullPointerException
//           ├── IllegalArgumentException
//           └── ResourceNotFoundException (our custom one!)
//
// LESSON: CUSTOM EXCEPTIONS
// Create your own exceptions for domain-specific error cases.
// Extend RuntimeException (unchecked) for errors that indicate bugs or
// invalid client input (no need to force callers to catch them).
// ============================================================================

public class ResourceNotFoundException extends RuntimeException {

    // LESSON: CONSTRUCTOR CHAINING — calling parent class constructor with super()
    public ResourceNotFoundException(String message) {
        super(message);
    }

    // Convenience factory method for common pattern
    public static ResourceNotFoundException forEntity(String entityName, Long id) {
        return new ResourceNotFoundException(
                "%s not found with id: %d".formatted(entityName, id)
        );
    }
}
