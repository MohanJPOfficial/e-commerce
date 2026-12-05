package com.ecommerce.project.category.model;

import java.util.List;

public record CategoryResponseDto(
    List<CategoryDto> categories,
    int pageNumber,
    int pageSize,
    int totalPages,
    long totalElements,
    boolean isLastPage
) {
}
