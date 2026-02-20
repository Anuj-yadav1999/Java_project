package com.learn.bookstore.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(

        @NotBlank(message = "Author name is required")
        String name,

        @Size(max = 1000, message = "Biography cannot exceed 1000 characters")
        String biography
) {}
