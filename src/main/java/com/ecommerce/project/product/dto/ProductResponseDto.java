package com.ecommerce.project.product.dto;

import java.util.List;

public record ProductResponseDto(
    List<ProductDto> products,
    int pageNumber,
    int pageSize,
    long totalElements,
    int totalPages,
    boolean isLastPage
) {
}
