/**
 * Public article controller: article and category browsing
 * Name:  Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.controller;

import com.bit235.homework_web.model.Article;
import com.bit235.homework_web.model.Category;
import com.bit235.homework_web.service.ArticleService;
import com.bit235.homework_web.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.Optional;

@Controller
public class ArticleController {

    private final ArticleService articleService;

    private final CategoryService categoryService;

    ArticleController(CategoryService categoryService, ArticleService articleService) {
        this.categoryService = categoryService;
        this.articleService = articleService;
    }

    // All articles list page
    @GetMapping("/articles")
    public String allArticles(Model model) {
        List<Article> articles = articleService.getAllArticles();
        model.addAttribute("articles", articles);
        model.addAttribute("articleService", articleService);
        model.addAttribute("categoryService", categoryService);
        return "articles";
    }

    // Single article detail page
    @GetMapping("/article/{id}")
    public String articleDetail(@PathVariable Integer id, Model model) {
        Optional<Article> articleOpt = articleService.getArticleById(id);
        if (articleOpt.isEmpty()) {
            return "redirect:/articles";
        }
        Article article = articleOpt.get();
        model.addAttribute("article", article);

        Optional<Category> categoryOpt = categoryService.getCategoryById(article.getCategoryId());
        categoryOpt.ifPresent(category -> model.addAttribute("category", category));

        return "article-detail";
    }

    // All categories page
    @GetMapping("/categories")
    public String allCategories(Model model) {
        model.addAttribute("categories", categoryService.getAllCategories());
        return "categories";
    }

    // Single category page with related articles
    @GetMapping("/category/{id}")
    public String categoryArticles(@PathVariable Integer id, Model model) {
        Optional<Category> categoryOpt = categoryService.getCategoryById(id);
        if (categoryOpt.isEmpty()) {
            return "redirect:/categories";
        }
        List<Article> articles = articleService.getArticlesByCategoryId(id);
        model.addAttribute("category", categoryOpt.get());
        model.addAttribute("articles", articles);
        model.addAttribute("articleService", articleService);
        return "category-detail";
    }
}
