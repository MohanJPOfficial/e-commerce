package com.ecommerce.project.category.controller;

import com.ecommerce.project.category.model.CategoryDto;
import com.ecommerce.project.category.model.CategoryResponseDto;
import com.ecommerce.project.category.model.CreateCategoryRequestDto;
import com.ecommerce.project.category.model.UpdateCategoryRequestDto;
import com.ecommerce.project.config.AppConstants;
import com.ecommerce.project.category.service.CategoryService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    @GetMapping("/public/categories1")
    //@RequestMapping(value = "/public/categories", method = RequestMethod.GET)
    public Page<CategoryDto> getAllCategories(@PageableDefault(size = 20) Pageable pageable) {
        return categoryService.getAllCategories(pageable);
    }

    @GetMapping("/public/categories")
    //@RequestMapping(value = "/public/categories", method = RequestMethod.GET)
    public ResponseEntity<CategoryResponseDto> getAllCategories(
            @RequestParam (
                    value = "pageNumber",
                    defaultValue = AppConstants.DEFAULT_PAGE_NUMBER,
                    required = false
            ) int pageNumber,
            @RequestParam (
                    value = "pageSize",
                    defaultValue = AppConstants.DEFAULT_PAGE_SIZE,
                    required = false
            ) int pageSize,
            @RequestParam (
                    value = "sortBy",
                    defaultValue = AppConstants.DEFAULT_SORT_CATEGORY_BY,
                    required = false
            ) String sortBy,
            @RequestParam (
                    value = "sortOrder",
                    defaultValue = AppConstants.DEFAULT_SORT_DIRECTION,
                    required = false
            ) String sortOrder
    ) {
        CategoryResponseDto categories = categoryService.getAllCategories(pageNumber, pageSize, sortBy, sortOrder);
        return new ResponseEntity<>(categories, HttpStatus.OK);
    }

    @PostMapping("/public/categories")
    //@RequestMapping(value = "/public/categories", method = RequestMethod.POST)
    public ResponseEntity<CategoryDto> createCategory(@Valid @RequestBody CreateCategoryRequestDto category) {
        var categoryResponse = categoryService.createCategory(category);
        return new ResponseEntity<>(categoryResponse, HttpStatus.CREATED);
    }

    @DeleteMapping("/admin/categories/{categoryId}")
    public ResponseEntity<CategoryDto> deleteCategory(@PathVariable Long categoryId){
            CategoryDto deletedCategory = categoryService.deleteCategory(categoryId);
            return new ResponseEntity<>(deletedCategory, HttpStatus.OK);
    }


    @PutMapping("/public/categories/{categoryId}")
    public ResponseEntity<CategoryDto> updateCategory(@Valid @RequestBody UpdateCategoryRequestDto category,
                                                 @PathVariable Long categoryId) {
            CategoryDto savedCategory = categoryService.updateCategory(category, categoryId);
            return new ResponseEntity<>(savedCategory, HttpStatus.OK);
    }
}
