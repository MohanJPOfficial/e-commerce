package com.ecommerce.project.category.service;

import com.ecommerce.project.category.model.*;
import com.ecommerce.project.common.exceptions.APIException;
import com.ecommerce.project.common.exceptions.ResourceNotFoundException;
import com.ecommerce.project.category.mapper.CategoryMapper;
import com.ecommerce.project.category.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {

    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public Page<CategoryDto> getAllCategories(@PageableDefault(size = 20) Pageable pageable) {
        return categoryRepository.findAll(pageable).map(categoryMapper::toDto);
    }

    @Override
    public CategoryResponseDto getAllCategories(int pageNumber, int pageSize, String sortBy, String sortOrder) {
        Sort sort = sortOrder.equalsIgnoreCase("asc") ?
                Sort.by(sortBy).ascending() : Sort.by(sortBy).descending();

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);
        Page<CategoryEntity> categoriesPageable = categoryRepository.findAll(pageable);

        var categories = categoriesPageable.getContent();

        if (categories.isEmpty())
            throw new APIException("No category created till now.");

        return categoryMapper.toResponseDto(
                categories,
                categoriesPageable.getNumber(),
                categoriesPageable.getSize(),
                categoriesPageable.getTotalPages(),
                categoriesPageable.getTotalElements(),
                categoriesPageable.isLast()
        );
    }

    @Override
    public CategoryDto createCategory(CreateCategoryRequestDto category) {
        CategoryEntity savedCategory = categoryRepository.findByCategoryName(category.getCategoryName());
        if (savedCategory != null)
            throw new APIException("Category with the name " + category.getCategoryName() + " already exists !!!");
        var categoryEntity = categoryRepository.save(categoryMapper.toRequestDto(category));
        return categoryMapper.toDto(categoryEntity);
    }

    @Override
    public CategoryDto deleteCategory(Long categoryId) {
        CategoryEntity categoryEntity = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category","categoryId",categoryId));

        categoryRepository.delete(categoryEntity);
        return categoryMapper.toDto(categoryEntity);
    }

    @Override
    public CategoryDto updateCategory(UpdateCategoryRequestDto category, Long categoryId) {
        CategoryEntity savedCategory = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category","categoryId",categoryId));

        categoryMapper.updateCategory(category, savedCategory);
        savedCategory = categoryRepository.save(savedCategory);

        return categoryMapper.toDto(savedCategory);
    }
}
