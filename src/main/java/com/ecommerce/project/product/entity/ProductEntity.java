package com.ecommerce.project.product.entity;

import com.ecommerce.project.category.model.CategoryEntity;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "products")
@Data
public class ProductEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productId;

    private String productName;
    private String description;
    private String imageUrl;
    private Integer quantity;
    private double price;
    private double discount;

    @ManyToOne
    @JoinColumn(name = "category_id")
    private CategoryEntity category;
}
