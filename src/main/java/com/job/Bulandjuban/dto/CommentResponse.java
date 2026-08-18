package com.job.Bulandjuban.dto;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Builder
public class CommentResponse {

    private Long id;
    private String authorName;
    private String content;
    private Long articleId;
    private LocalDateTime createdAt;
}
