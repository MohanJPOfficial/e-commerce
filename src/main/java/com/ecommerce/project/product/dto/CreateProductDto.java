package com.ecommerce.project.product.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CreateProductDto {

    @NotBlank
    @Size(min = 3, message = "Product name must contain at-least 3 characters")
    private String productName;

    @NotBlank
    @Size(min = 6, message = "Product description must contain at-least 6 characters")
    private String description;

    private String imageUrl;
    private Integer quantity;
    private double price;
    private double discount;
}
