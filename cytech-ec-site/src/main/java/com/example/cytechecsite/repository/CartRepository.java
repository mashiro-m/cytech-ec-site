package com.example.cytechecsite.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cytechecsite.entity.Cart;

public interface CartRepository extends JpaRepository<Cart, Integer> {
	List<Cart> findByUserIdAndProduct_ProductId(Integer userId, Integer productId);
	List<Cart> findByUserId(Integer userId);
}