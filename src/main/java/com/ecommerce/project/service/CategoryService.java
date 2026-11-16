package com.ecommerce.project.service;

import com.ecommerce.project.model.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<CategoryDto> getAllCategories(Pageable pageable);

    CategoryResponseDto getAllCategories(int pageNumber, int pageSize, String sortBy, String sortOrder);

    CategoryDto createCategory(CreateCategoryRequestDto category);

    CategoryDto deleteCategory(Long categoryId);

    CategoryDto updateCategory(UpdateCategoryRequestDto category, Long categoryId);
}
