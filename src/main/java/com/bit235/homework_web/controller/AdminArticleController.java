/**
 * Admin article controller: CRUD operations (login required)
 * Name: Qiu QuanZhang
 * Student ID:S1580571
 */
package com.bit235.homework_web.controller;

import com.bit235.homework_web.model.Article;
import com.bit235.homework_web.service.ArticleService;
import com.bit235.homework_web.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.Optional;

@Controller
@RequestMapping("/admin/articles")
public class AdminArticleController {

    @Autowired
    private ArticleService articleService;

    @Autowired
    private CategoryService categoryService;

    // Check if user is logged in via session
    private boolean isLoggedIn(HttpSession session) {
        return session.getAttribute("loggedInUser") != null;
    }

    // Admin article list page
    @GetMapping
    public String listArticles(Model model, HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        model.addAttribute("articles", articleService.getAllArticles());
        model.addAttribute("categoryService", categoryService);
        return "admin/article-list";
    }

    // Show create article form
    @GetMapping("/new")
    public String showCreateForm(Model model, HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        model.addAttribute("article", new Article());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/article-form";
    }

    // Process new article creation
    @PostMapping("/new")
    public String createArticle(@ModelAttribute Article article,
                                RedirectAttributes redirectAttributes,
                                HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        articleService.createArticle(article);
        redirectAttributes.addFlashAttribute("message", "Article created successfully.");
        return "redirect:/admin/articles";
    }

    // Show edit article form
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Integer id, Model model, HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        Optional<Article> articleOpt = articleService.getArticleById(id);
        if (articleOpt.isEmpty()) {
            return "redirect:/admin/articles";
        }
        model.addAttribute("article", articleOpt.get());
        model.addAttribute("categories", categoryService.getAllCategories());
        return "admin/article-form";
    }

    // Process article update
    @PostMapping("/edit/{id}")
    public String updateArticle(@PathVariable Integer id,
                                @ModelAttribute Article article,
                                RedirectAttributes redirectAttributes,
                                HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        article.setId(id);
        articleService.updateArticle(article);
        redirectAttributes.addFlashAttribute("message", "Article updated successfully.");
        return "redirect:/admin/articles";
    }

    // Show delete confirmation page
    @GetMapping("/delete/{id}")
    public String showDeleteConfirm(@PathVariable Integer id, Model model, HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        Optional<Article> articleOpt = articleService.getArticleById(id);
        if (articleOpt.isEmpty()) {
            return "redirect:/admin/articles";
        }
        model.addAttribute("article", articleOpt.get());
        return "admin/delete-confirm";
    }

    // Process article deletion
    @PostMapping("/delete/{id}")
    public String deleteArticle(@PathVariable Integer id,
                                RedirectAttributes redirectAttributes,
                                HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        articleService.deleteArticle(id);
        redirectAttributes.addFlashAttribute("message", "Article deleted successfully.");
        return "redirect:/admin/articles";
    }
}
