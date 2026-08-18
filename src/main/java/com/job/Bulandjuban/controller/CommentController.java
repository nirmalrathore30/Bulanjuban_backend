package com.job.Bulandjuban.controller;

import com.job.Bulandjuban.dto.CommentRequest;
import com.job.Bulandjuban.dto.CommentResponse;
import com.job.Bulandjuban.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
@RequiredArgsConstructor
public class CommentController {

    private final CommentService commentService;

    @GetMapping("/articles/{articleId}/comments")
    public List<CommentResponse> getByArticleId(@PathVariable Long articleId) {
        return commentService.getByArticleId(articleId);
    }

    @PostMapping("/articles/{articleId}/comments")
    @ResponseStatus(HttpStatus.CREATED)
    public CommentResponse create(
            @PathVariable Long articleId,
            @Valid @RequestBody CommentRequest request) {
        return commentService.create(articleId, request);
    }

    @DeleteMapping("/comments/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        commentService.delete(id);
    }
}
