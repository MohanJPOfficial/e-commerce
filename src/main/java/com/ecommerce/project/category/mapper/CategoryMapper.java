package com.ecommerce.project.category.mapper;

import com.ecommerce.project.category.model.*;
import org.mapstruct.*;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface CategoryMapper {
    List<CategoryDto> toDtoList(List<CategoryEntity> category);

    default CategoryResponseDto toResponseDto(
            List<CategoryEntity> category,
            int pageNumber,
            int pageSize,
            int totalPages,
            long totalElements,
            boolean isLastPage
    ) {
        return new CategoryResponseDto(toDtoList(category), pageNumber, pageSize, totalPages, totalElements, isLastPage);
    }

    CategoryEntity toRequestDto(CreateCategoryRequestDto category);

    void updateCategory(UpdateCategoryRequestDto category, @MappingTarget CategoryEntity savedCategory);

    CategoryDto toDto(CategoryEntity savedCategory);
}
