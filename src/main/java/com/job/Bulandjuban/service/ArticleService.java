package com.job.Bulandjuban.service;

import com.job.Bulandjuban.dto.ArticleRequest;
import com.job.Bulandjuban.dto.ArticleResponse;
import com.job.Bulandjuban.dto.PageResponse;
import com.job.Bulandjuban.entity.Article;
import com.job.Bulandjuban.entity.ArticleStatus;
import com.job.Bulandjuban.entity.Author;
import com.job.Bulandjuban.entity.Category;
import com.job.Bulandjuban.exception.ResourceNotFoundException;
import com.job.Bulandjuban.repository.ArticleRepository;
import com.job.Bulandjuban.util.SlugUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
@Transactional
public class ArticleService {

    private final ArticleRepository articleRepository;
    private final CategoryService categoryService;
    private final AuthorService authorService;

    @Transactional(readOnly = true)
    public PageResponse<ArticleResponse> getPublishedArticles(int page, int size) {
        Page<Article> result = articleRepository.findByStatus(
                ArticleStatus.PUBLISHED,
                PageRequest.of(page, size)
        );
        return toPageResponse(result);
    }

    @Transactional(readOnly = true)
    public PageResponse<ArticleResponse> getByCategorySlug(String slug, int page, int size) {
        Page<Article> result = articleRepository.findByCategorySlug(slug, PageRequest.of(page, size));
        return toPageResponse(result);
    }

    @Transactional(readOnly = true)
    public ArticleResponse getBySlug(String slug) {
        Article article = articleRepository.findBySlug(slug)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found: " + slug));
        return toResponse(article);
    }

    public ArticleResponse create(ArticleRequest request) {
        Category category = categoryService.findEntityById(request.getCategoryId());
        Author author = authorService.findEntityById(request.getAuthorId());

        Article article = Article.builder()
                .title(request.getTitle())
                .slug(SlugUtil.toSlug(request.getTitle()))
                .content(request.getContent())
                .summary(request.getSummary())
                .imageUrl(request.getImageUrl())
                .status(ArticleStatus.DRAFT)
                .category(category)
                .author(author)
                .build();

        return toResponse(articleRepository.save(article));
    }

    public ArticleResponse update(Long id, ArticleRequest request) {
        Article article = findEntityById(id);
        Category category = categoryService.findEntityById(request.getCategoryId());
        Author author = authorService.findEntityById(request.getAuthorId());

        article.setTitle(request.getTitle());
        article.setSlug(SlugUtil.toSlug(request.getTitle()));
        article.setContent(request.getContent());
        article.setSummary(request.getSummary());
        article.setImageUrl(request.getImageUrl());
        article.setCategory(category);
        article.setAuthor(author);

        return toResponse(articleRepository.save(article));
    }

    public ArticleResponse publish(Long id) {
        Article article = findEntityById(id);
        article.setStatus(ArticleStatus.PUBLISHED);
        article.setPublishedAt(LocalDateTime.now());
        return toResponse(articleRepository.save(article));
    }

    public void delete(Long id) {
        if (!articleRepository.existsById(id)) {
            throw new ResourceNotFoundException("Article not found: " + id);
        }
        articleRepository.deleteById(id);
    }

    public Article findEntityById(Long id) {
        return articleRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Article not found: " + id));
    }

    private PageResponse<ArticleResponse> toPageResponse(Page<Article> page) {
        return PageResponse.<ArticleResponse>builder()
                .content(page.getContent().stream().map(this::toResponse).toList())
                .page(page.getNumber())
                .size(page.getSize())
                .totalElements(page.getTotalElements())
                .totalPages(page.getTotalPages())
                .build();
    }

    private ArticleResponse toResponse(Article article) {
        return ArticleResponse.builder()
                .id(article.getId())
                .title(article.getTitle())
                .slug(article.getSlug())
                .content(article.getContent())
                .summary(article.getSummary())
                .imageUrl(article.getImageUrl())
                .status(article.getStatus())
                .publishedAt(article.getPublishedAt())
                .category(categoryService.toResponse(article.getCategory()))
                .author(authorService.toResponse(article.getAuthor()))
                .createdAt(article.getCreatedAt())
                .updatedAt(article.getUpdatedAt())
                .build();
    }
}
