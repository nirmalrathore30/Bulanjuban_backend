package com.job.Bulandjuban.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CommentRequest {

    @NotBlank(message = "Author name is required")
    @Size(max = 100, message = "Author name must be at most 100 characters")
    private String authorName;

    @NotBlank(message = "Content is required")
    private String content;
}
