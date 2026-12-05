package com.ecommerce.project.product.dto;

public record ProductDto(
        Long productId,
        String productName,
        String imageUrl,
        Integer quantity,
        double price,
        double discount,
        double discountedPrice
) {
}
