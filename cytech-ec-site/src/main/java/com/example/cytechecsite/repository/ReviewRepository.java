package com.example.cytechecsite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cytechecsite.entity.Review;

public interface ReviewRepository extends JpaRepository<Review, Integer> {

}