package com.job.Bulandjuban.repository;

import com.job.Bulandjuban.entity.Article;
import com.job.Bulandjuban.entity.ArticleStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ArticleRepository extends JpaRepository<Article, Long> {

    Optional<Article> findBySlug(String slug);

    Page<Article> findByStatus(ArticleStatus status, Pageable pageable);

    Page<Article> findByCategorySlug(String slug, Pageable pageable);
}
