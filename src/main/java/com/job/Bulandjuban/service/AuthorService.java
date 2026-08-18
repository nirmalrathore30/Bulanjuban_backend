package com.job.Bulandjuban.service;

import com.job.Bulandjuban.dto.AuthorRequest;
import com.job.Bulandjuban.dto.AuthorResponse;
import com.job.Bulandjuban.entity.Author;
import com.job.Bulandjuban.exception.ResourceNotFoundException;
import com.job.Bulandjuban.repository.AuthorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class AuthorService {

    private final AuthorRepository authorRepository;

    @Transactional(readOnly = true)
    public List<AuthorResponse> getAll() {
        return authorRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public AuthorResponse getById(Long id) {
        return toResponse(findEntityById(id));
    }

    public AuthorResponse create(AuthorRequest request) {
        Author author = Author.builder()
                .name(request.getName())
                .bio(request.getBio())
                .avatarUrl(request.getAvatarUrl())
                .build();
        return toResponse(authorRepository.save(author));
    }

    public Author findEntityById(Long id) {
        return authorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Author not found: " + id));
    }

    AuthorResponse toResponse(Author author) {
        return AuthorResponse.builder()
                .id(author.getId())
                .name(author.getName())
                .bio(author.getBio())
                .avatarUrl(author.getAvatarUrl())
                .createdAt(author.getCreatedAt())
                .build();
    }
}
