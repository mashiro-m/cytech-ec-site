package com.example.cytechecsite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cytechecsite.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Integer> {

}