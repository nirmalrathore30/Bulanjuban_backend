package com.job.Bulandjuban.dto;

import com.job.Bulandjuban.entity.ArticleStatus;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class ArticleResponse {

    private Long id;
    private String title;
    private String slug;
    private String content;
    private String summary;
    private String imageUrl;
    private ArticleStatus status;
    private LocalDateTime publishedAt;
    private CategoryResponse category;
    private AuthorResponse author;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
