package com.ecommerce.project.product.service;

import com.ecommerce.project.category.model.CategoryEntity;
import com.ecommerce.project.category.repository.CategoryRepository;
import com.ecommerce.project.common.exceptions.ResourceNotFoundException;
import com.ecommerce.project.product.dto.CreateProductDto;
import com.ecommerce.project.product.dto.ProductDto;
import com.ecommerce.project.product.dto.ProductResponseDto;
import com.ecommerce.project.product.mapper.ProductMapper;
import com.ecommerce.project.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final ProductMapper productMapper;

    public ProductDto createProduct(CreateProductDto createProductDto, Long categoryId) {

        CategoryEntity category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));

        var productEntity = productMapper.toProductEntity(createProductDto);
        productEntity.setCategory(category);

        var savedProduct = productRepository.save(productEntity);
        return productMapper.toDto(savedProduct);
    }

    public ProductResponseDto getAllProducts(
            int pageNumber, int pageSize, String sortBy, String sortOrder
    ) {
        Sort sort = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        var pageable = PageRequest.of(pageNumber, pageSize, sort);
        var productPage = productRepository.findAll(pageable);

        var productDtos = productPage.getContent().stream()
                .map(productMapper::toDto)
                .toList();

        return new ProductResponseDto(
                productDtos,
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isLast()
        );
    }

    public ProductResponseDto getAllProductsByCategoryId(
            long categoryId,
            int pageNumber, int pageSize, String sortBy, String sortOrder
    ) {

        CategoryEntity category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));

        Sort sort = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        var pageable = PageRequest.of(pageNumber, pageSize, sort);
        var productPage = productRepository.findAllByCategoryOrderByPriceDesc(category, pageable);

        var productDtos = productPage.getContent().stream()
                .map(productMapper::toDto)
                .toList();

        return new ProductResponseDto(
                productDtos,
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isLast()
        );
    }

    public ProductResponseDto getAllProductsByKeyword(
            String keyword,
            int pageNumber, int pageSize, String sortBy, String sortOrder
    ) {

        Sort sort = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();

        var pageable = PageRequest.of(pageNumber, pageSize, sort);
        var productPage = productRepository.findByProductNameLikeIgnoreCase('%' + keyword + '%', pageable);

        var productDtos = productPage.getContent().stream()
                .map(productMapper::toDto)
                .toList();

        return new ProductResponseDto(
                productDtos,
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isLast()
        );
    }
}
