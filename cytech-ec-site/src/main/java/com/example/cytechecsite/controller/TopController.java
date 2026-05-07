package com.example.cytechecsite.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.example.cytechecsite.entity.Product;
import com.example.cytechecsite.repository.ProductRepository;

@Controller
public class TopController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/")
    public String top(Model model) {

        List<Product> products = productRepository.findAll();

        model.addAttribute("products", products);

        return "top";
    }
}