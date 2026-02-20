package com.learn.bookstore.service;

import com.learn.bookstore.dto.AuthorRequest;
import com.learn.bookstore.dto.AuthorResponse;
import com.learn.bookstore.exception.ResourceNotFoundException;
import com.learn.bookstore.model.Author;
import com.learn.bookstore.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;

    public AuthorResponse createAuthor(AuthorRequest request) {
        Author author = Author.builder()
                .name(request.name())
                .biography(request.biography())
                .build();

        return AuthorResponse.fromEntity(authorRepository.save(author));
    }

    @Transactional(readOnly = true)
    public AuthorResponse getAuthorById(Long id) {
        Author author = authorRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.forEntity("Author", id));
        return AuthorResponse.fromEntity(author);
    }

    @Transactional(readOnly = true)
    public List<AuthorResponse> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(AuthorResponse::fromEntity)
                .toList();
    }
}
