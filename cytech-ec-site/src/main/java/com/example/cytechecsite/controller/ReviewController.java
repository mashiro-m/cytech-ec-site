package com.example.cytechecsite.controller;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.example.cytechecsite.entity.Review;
import com.example.cytechecsite.repository.ReviewRepository;

@Controller
public class ReviewController {
    @Autowired
    private ReviewRepository reviewRepository;
    @GetMapping("/review")
    public String reviewForm() {
        return "review_form";
    }
    @PostMapping("/review/create")
    public String createReview(
            @RequestParam Integer productId,
            @RequestParam String dummyUserName,
            @RequestParam Integer rating,
            @RequestParam String comment
    ) {
        Review review = new Review();
        review.setUserId(3);
        review.setProductId(productId);
        review.setDummyUserName(dummyUserName);
        review.setRating(rating);
        review.setComment(comment);
        review.setReviewImgPath("");
        review.setCreatedAt(LocalDateTime.now());
        review.setUpdatedAt(LocalDateTime.now());
        reviewRepository.save(review);
        return "redirect:/products";
    }
}