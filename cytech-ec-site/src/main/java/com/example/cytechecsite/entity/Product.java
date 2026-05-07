package com.example.cytechecsite.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Data;


@Data
@Entity
@Table(name = "products")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer productId;

    @Column(name = "product_name")
    private String productName;

    private Integer price;

    @Column(name = "tax_price")
    private Integer taxPrice;

    private Integer stock;

    private String comment;

    @Column(name = "img_path")
    private String imgPath;

    @ManyToOne
    @JoinColumn(name = "company_id")
    private Company company;

    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "include_tax")
    private Integer includeTax;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
    
    public Integer getTaxPrice() {
        if (price == null) return 0;
        return (int)(price * 1.1);
    }
}
