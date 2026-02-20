package com.learn.bookstore.model;

// ============================================================================
// LESSON: ENUMS (Enumeration)
// ============================================================================
// Enums represent a FIXED SET of constants. Use them instead of magic strings.
// Example: Instead of genre = "fiction" (easy to typo), use Genre.FICTION.
//
// Key features:
// - Type-safe (compiler catches invalid values)
// - Can have fields, constructors, and methods (they're special classes!)
// - Each enum value is a singleton instance
// ============================================================================

public enum Genre {

    FICTION("Fiction"),
    NON_FICTION("Non-Fiction"),
    SCIENCE("Science"),
    TECHNOLOGY("Technology"),
    HISTORY("History"),
    BIOGRAPHY("Biography"),
    FANTASY("Fantasy"),
    MYSTERY("Mystery");

    // Enums can have fields just like classes
    private final String displayName;

    // Enum constructor is always private (you can't create new enum instances)
    Genre(String displayName) {
        this.displayName = displayName;
    }

    // Enums can have methods
    public String getDisplayName() {
        return displayName;
    }
}
