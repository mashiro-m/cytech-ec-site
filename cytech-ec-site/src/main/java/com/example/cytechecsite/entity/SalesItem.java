package com.example.cytechecsite.entity;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "sales_items")
public class SalesItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer saleItemId;

    @Column(name = "product_id")
    private Integer productId;

    @Column(name = "company_id")
    private Integer companyId;

    @Column(name = "sale_name")
    private String saleName;

    private String description;

    @Column(name = "discount_rate")
    private Integer discountRate;

    @Column(name = "sales_img_path")
    private String salesImgPath;

    @Column(name = "start_month")
    private LocalDateTime startMonth;

    @Column(name = "end_month")
    private LocalDateTime endMonth;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;
}