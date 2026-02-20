package com.learn.bookstore.exception;

import java.time.LocalDateTime;

// A simple record to structure error responses sent to the API client
public record ErrorResponse(
        int status,
        String error,
        String message,
        LocalDateTime timestamp
) {
    public static ErrorResponse of(int status, String error, String message) {
        return new ErrorResponse(status, error, message, LocalDateTime.now());
    }
}
