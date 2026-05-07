package com.example.cytechecsite.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.cytechecsite.entity.Company;

public interface CompanyRepository extends JpaRepository<Company, Integer> {

}