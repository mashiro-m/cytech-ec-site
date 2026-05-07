package com.example.cytechecsite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cytechecsite.entity.Category;

public interface CategoryRepository extends JpaRepository<Category, Integer> {

}