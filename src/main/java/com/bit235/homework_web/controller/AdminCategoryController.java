/**
 * Admin category controller: create category (login required)
 * Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.controller;

import com.bit235.homework_web.model.Category;
import com.bit235.homework_web.service.CategoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/admin/categories")
public class AdminCategoryController {

    @Autowired
    private CategoryService categoryService;

    private boolean isLoggedIn(HttpSession session) {
        return session.getAttribute("loggedInUser") != null;
    }

    @GetMapping("/new")
    public String showCreateForm(Model model, HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        model.addAttribute("category", new Category());
        return "admin/category-form";
    }

    @PostMapping("/new")
    public String createCategory(Category category,
                                 RedirectAttributes redirectAttributes,
                                 HttpSession session) {
        if (!isLoggedIn(session)) {
            return "redirect:/login";
        }
        categoryService.createCategory(category);
        redirectAttributes.addFlashAttribute("message", "Category created successfully.");
        return "redirect:/admin/articles";
    }
}
