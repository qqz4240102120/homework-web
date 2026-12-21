/**
 * Article service: business logic for article CRUD operations
 * Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.service;

import com.bit235.homework_web.model.Article;
import com.bit235.homework_web.repository.ArticleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ArticleService {

    @Autowired
    private ArticleRepository articleRepository;

    public List<Article> getAllArticles() {
        return articleRepository.findAll();
    }

    public Optional<Article> getArticleById(Integer id) {
        return articleRepository.findById(id);
    }

    public List<Article> getArticlesByCategoryId(Integer categoryId) {
        return articleRepository.findByCategoryId(categoryId);
    }

    /**
     * Generate preview text (first 130 characters) for article list
     * @param content full article content
     * @return truncated preview string
     */
    public String getContentPreview(String content) {
        if (content.length() <= 130) {
            return content;
        }
        return content.substring(0, 130) + "...";
    }

    public void createArticle(Article article) {
        articleRepository.save(article);
    }

    public void updateArticle(Article article) {
        articleRepository.update(article);
    }

    public void deleteArticle(Integer id) {
        articleRepository.deleteById(id);
    }
}
