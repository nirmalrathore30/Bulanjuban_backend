package com.job.Bulandjuban.service;

import com.job.Bulandjuban.dto.CommentRequest;
import com.job.Bulandjuban.dto.CommentResponse;
import com.job.Bulandjuban.entity.Article;
import com.job.Bulandjuban.entity.Comment;
import com.job.Bulandjuban.exception.ResourceNotFoundException;
import com.job.Bulandjuban.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class CommentService {

    private final CommentRepository commentRepository;
    private final ArticleService articleService;

    @Transactional(readOnly = true)
    public List<CommentResponse> getByArticleId(Long articleId) {
        articleService.findEntityById(articleId);
        return commentRepository.findByArticleIdOrderByCreatedAtDesc(articleId).stream()
                .map(this::toResponse)
                .toList();
    }

    public CommentResponse create(Long articleId, CommentRequest request) {
        Article article = articleService.findEntityById(articleId);
        Comment comment = Comment.builder()
                .authorName(request.getAuthorName())
                .content(request.getContent())
                .article(article)
                .build();
        return toResponse(commentRepository.save(comment));
    }

    public void delete(Long id) {
        if (!commentRepository.existsById(id)) {
            throw new ResourceNotFoundException("Comment not found: " + id);
        }
        commentRepository.deleteById(id);
    }

    private CommentResponse toResponse(Comment comment) {
        return CommentResponse.builder()
                .id(comment.getId())
                .authorName(comment.getAuthorName())
                .content(comment.getContent())
                .articleId(comment.getArticle().getId())
                .createdAt(comment.getCreatedAt())
                .build();
    }
}
