package com.example.cytechecsite.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.cytechecsite.repository.ProductRepository;

@Controller
public class ProductController {

    @Autowired
    private ProductRepository productRepository;

    @GetMapping("/products")
    public String showProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) Integer categoryId,
            Model model) {

        model.addAttribute("products",
                productRepository.search(keyword, categoryId));

        model.addAttribute("keyword", keyword);

        return "product_list";
    }
    
    @GetMapping("/products/{id}")
    public String showProductDetail(@PathVariable Integer id, Model model) {

        model.addAttribute("product", productRepository.findById(id).get());

        return "product_detail";
    }
    
    
}