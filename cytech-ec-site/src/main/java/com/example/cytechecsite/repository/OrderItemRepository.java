package com.example.cytechecsite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cytechecsite.entity.OrderItem;

public interface OrderItemRepository extends JpaRepository<OrderItem, Integer> {

}