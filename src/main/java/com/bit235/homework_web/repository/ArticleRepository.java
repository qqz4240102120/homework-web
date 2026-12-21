/**
 * Article data access: in-memory storage with full CRUD operations
 * Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.repository;

import com.bit235.homework_web.model.Article;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class ArticleRepository {
    private final List<Article> articleList = new ArrayList<>();
    private int nextId = 4;

    // Initialize sample articles
    public ArticleRepository() {
        articleList.add(new Article(1, "Welcome to the community",
                "Welcome to our wiki community. Here you can browse articles across different categories, learn new knowledge and share ideas with other users.",
                1, LocalDate.of(2023, 3, 15)));
        articleList.add(new Article(2, "Getting started with Java",
                "Java is a general-purpose programming language with a virtual machine that runs on many devices. It follows object-oriented programming principles.",
                2, LocalDate.of(2023, 4, 2)));
        articleList.add(new Article(3, "A brief history of the web",
                "The World Wide Web began as a way to share information between users and services around the globe. It has evolved into the core of modern life.",
                3, LocalDate.of(2023, 5, 10)));
    }

    public List<Article> findAll() {
        return new ArrayList<>(articleList);
    }

    public Optional<Article> findById(Integer id) {
        return articleList.stream()
                .filter(a -> a.getId().equals(id))
                .findFirst();
    }

    public List<Article> findByCategoryId(Integer categoryId) {
        return articleList.stream()
                .filter(a -> a.getCategoryId().equals(categoryId))
                .toList();
    }

    public void save(Article article) {
        article.setId(nextId++);
        article.setCreateDate(LocalDate.now());
        articleList.add(article);
    }

    public void update(Article updatedArticle) {
        for (int i = 0; i < articleList.size(); i++) {
            if (articleList.get(i).getId().equals(updatedArticle.getId())) {
                Article original = articleList.get(i);
                updatedArticle.setCreateDate(original.getCreateDate());
                articleList.set(i, updatedArticle);
                return;
            }
        }
    }

    public void deleteById(Integer id) {
        articleList.removeIf(a -> a.getId().equals(id));
    }
}
