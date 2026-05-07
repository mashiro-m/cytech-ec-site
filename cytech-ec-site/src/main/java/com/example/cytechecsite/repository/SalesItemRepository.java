package com.example.cytechecsite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cytechecsite.entity.SalesItem;

public interface SalesItemRepository extends JpaRepository<SalesItem, Integer> {
}