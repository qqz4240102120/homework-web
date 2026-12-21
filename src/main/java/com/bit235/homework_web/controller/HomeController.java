/**
 * Home page controller: public article preview list
 * Name:  Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.controller;

import com.bit235.homework_web.model.Article;
import com.bit235.homework_web.service.ArticleService;
import com.bit235.homework_web.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ArticleService articleService;

    @Autowired
    private CategoryService categoryService;

    // Home page: show recent articles with preview text
    @GetMapping("/")
    public String homePage(Model model) {
        List<Article> articles = articleService.getAllArticles();
        model.addAttribute("articles", articles);
        model.addAttribute("articleService", articleService);
        model.addAttribute("categoryService", categoryService);
        return "home";
    }
}
