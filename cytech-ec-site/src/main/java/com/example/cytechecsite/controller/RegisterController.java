package com.example.cytechecsite.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.cytechecsite.entity.User;
import com.example.cytechecsite.repository.UserRepository;

@Controller
public class RegisterController {
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    UserRepository userRepository;

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String registerUser(
            @RequestParam String email,
            @RequestParam String password) {
        User user = new User();

        user.setUserName("テストユーザー");
        user.setUserNameKana("テスト");
        user.setEmail(email);
        user.setPhone("0000000000");
        user.setUserAddress("未設定");

        user.setPasswords(passwordEncoder.encode(password));
        userRepository.save(user);
        return "redirect:/login";
    }
}