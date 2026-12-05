package com.ecommerce.project.category.service;

import com.ecommerce.project.category.model.CategoryDto;
import com.ecommerce.project.category.model.CategoryResponseDto;
import com.ecommerce.project.category.model.CreateCategoryRequestDto;
import com.ecommerce.project.category.model.UpdateCategoryRequestDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {
    Page<CategoryDto> getAllCategories(Pageable pageable);

    CategoryResponseDto getAllCategories(int pageNumber, int pageSize, String sortBy, String sortOrder);

    CategoryDto createCategory(CreateCategoryRequestDto category);

    CategoryDto deleteCategory(Long categoryId);

    CategoryDto updateCategory(UpdateCategoryRequestDto category, Long categoryId);
}
