package com.example.insecure_app.controller;

import com.example.insecure_app.entity.User;
import com.example.insecure_app.repository.UserRepositoryCustom;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class AuthController {

    private final UserRepositoryCustom userRepository;

    public AuthController(UserRepositoryCustom userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/")
    public String loginPage() {
        return "login";
    }

    @PostMapping("/login")
    public String login(
            @RequestParam String username,
            @RequestParam String password,
            Model model) {

        User user;

        try {
            user = userRepository.insecureLogin(username, password);
        } catch (Exception e) {
            user = null;
        }

        if (user != null) {
            // ✅ تمرير جميع المستخدمين
            model.addAttribute("users", userRepository.findAll());
            return "dashboard";
        }

        model.addAttribute("error", "Invalid credentials");
        return "login";
    }
}
