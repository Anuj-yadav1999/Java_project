package com.learn.bookstore.dto;

import com.learn.bookstore.model.Author;
import java.util.List;

public record AuthorResponse(
        Long id,
        String name,
        String biography,
        List<String> bookTitles
) {
    public static AuthorResponse fromEntity(Author author) {
        // LESSON: STREAMS + LAMBDA + MAP
        // author.getBooks() returns a List<Book>
        // .stream()          converts it to a Stream (a pipeline for processing)
        // .map(b -> ...)      transforms each Book → its title (a Lambda expression)
        // .toList()           collects results back into a List<String>
        List<String> titles = author.getBooks().stream()
                .map(book -> book.getTitle())
                .toList();

        return new AuthorResponse(
                author.getId(),
                author.getName(),
                author.getBiography(),
                titles
        );
    }
}
