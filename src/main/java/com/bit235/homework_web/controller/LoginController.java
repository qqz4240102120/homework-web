/**
 * Login controller: handles authentication and session management
 * Name:  Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.controller;

import com.bit235.homework_web.service.AuthService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class LoginController {

    @Autowired
    private AuthService authService;

    // Display login page
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }

    // Process login form submission
    @PostMapping("/login")
    public String handleLogin(
            @RequestParam String username,
            @RequestParam String password,
            Model model,
            HttpSession session
    ) {
        boolean isValid = authService.validateLogin(username, password);

        if (isValid) {
            // Store login status in session for page access control
            session.setAttribute("loggedInUser", username);
            return "redirect:/admin/articles";
        } else {
            model.addAttribute("errorMsg", "Invalid username or password, please try again.");
            return "login";
        }
    }

    // Logout: clear session and redirect to login
    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }
}
