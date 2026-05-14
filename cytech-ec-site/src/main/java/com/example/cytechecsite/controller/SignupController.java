package com.example.cytechecsite.controller;
import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.cytechecsite.entity.User;
import com.example.cytechecsite.repository.UserRepository;

@Controller
public class SignupController {
	@Autowired
	private PasswordEncoder passwordEncoder;
    @Autowired
    private UserRepository userRepository;
    @GetMapping("/signup")
    public String showSignup() {
        return "signup";
    }
    @PostMapping("/signup")
    public String signup(
            @RequestParam String name,
            @RequestParam String email,
            @RequestParam String password,
            @RequestParam(required = false) String phone,
            Model model
    ) {
        if (userRepository.findByEmail(email).isPresent()) {
            model.addAttribute("error", "このメールは既に登録されています");
            return "signup";
        }
        User user = new User();
        user.setUserName(name);
        user.setEmail(email);
        user.setPasswords(passwordEncoder.encode(password));
        user.setPhone(phone != null ? phone : "");
        user.setUserNameKana("");
        user.setUserAddress("");
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());
        userRepository.save(user);
        return "redirect:/login";
    }
   
}