package com.ecommerce.project.product.service;

import com.ecommerce.project.category.model.CategoryEntity;
import com.ecommerce.project.category.repository.CategoryRepository;
import com.ecommerce.project.common.exceptions.ResourceNotFoundException;
import com.ecommerce.project.product.dto.CreateProductDto;
import com.ecommerce.project.product.dto.ProductDto;
import com.ecommerce.project.product.dto.ProductResponseDto;
import com.ecommerce.project.product.entity.ProductEntity;
import com.ecommerce.project.product.mapper.ProductMapper;
import com.ecommerce.project.product.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final FileService fileService;
    private final ProductMapper productMapper;

    @Value("${project.image}")
    private String path;

    public ProductDto createProduct(CreateProductDto createProductDto, Long categoryId) {

        CategoryEntity category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));

        var productEntity = productMapper.toProductEntity(createProductDto);
        productEntity.setCategory(category);

        var savedProduct = productRepository.save(productEntity);
        return productMapper.toDto(savedProduct);
    }

    public ProductDto updateProduct(CreateProductDto updateProductDto, long productId) {

        ProductEntity productEntity = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));

        productEntity.setProductName(updateProductDto.getProductName());
        productEntity.setDescription(updateProductDto.getDescription());
        productEntity.setPrice(updateProductDto.getPrice());
        productEntity.setDiscount(updateProductDto.getDiscount());
        productEntity.setImageUrl(updateProductDto.getImageUrl());
        productEntity.setQuantity(updateProductDto.getQuantity());

        var savedProduct = productRepository.save(productEntity);
        return productMapper.toDto(savedProduct);
    }

    public ProductDto updateProductImage(long productId, MultipartFile imageFile) {
        ProductEntity productEntity = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));

        String imageUrl = fileService.uploadImage(path, imageFile);
        productEntity.setImageUrl(imageUrl);

        var savedProduct = productRepository.save(productEntity);
        return productMapper.toDto(savedProduct);
    }

    public ProductDto deleteProduct(long productId) {

        ProductEntity productEntity = productRepository.findById(productId)
                .orElseThrow(() -> new ResourceNotFoundException("Product", "productId", productId));

        productRepository.delete(productEntity);
        return productMapper.toDto(productEntity);
    }

    public ProductResponseDto getAllProducts(
            int pageNumber, int pageSize, String sortBy, String sortOrder
    ) {
        Pageable pageable = createPageable(pageNumber, pageSize, sortBy, sortOrder);
        var productPage = productRepository.findAll(pageable);
        return toProductResponse(productPage);
    }

    public ProductResponseDto getAllProductsByCategoryId(
            long categoryId,
            int pageNumber, int pageSize, String sortBy, String sortOrder
    ) {

        CategoryEntity category = categoryRepository.findById(categoryId)
                .orElseThrow(() -> new ResourceNotFoundException("Category", "categoryId", categoryId));

        Pageable pageable = createPageable(pageNumber, pageSize, sortBy, sortOrder);
        var productPage = productRepository.findAllByCategory(category, pageable);
        return toProductResponse(productPage);
    }

    public ProductResponseDto getAllProductsByKeyword(
            String keyword,
            int pageNumber, int pageSize, String sortBy, String sortOrder
    ) {

        Pageable pageable = createPageable(pageNumber, pageSize, sortBy, sortOrder);
        var productPage = productRepository.findByProductNameLikeIgnoreCase('%' + keyword + '%', pageable);
        return toProductResponse(productPage);
    }

    private Pageable createPageable(int pageNumber, int pageSize, String sortBy, String sortOrder) {
        Sort sort = sortOrder.equalsIgnoreCase("asc")
                ? Sort.by(sortBy).ascending()
                : Sort.by(sortBy).descending();
        return PageRequest.of(pageNumber, pageSize, sort);
    }

    private ProductResponseDto toProductResponse(Page<ProductEntity> productPage) {
        return productMapper.toResponseDto(
                productPage.getContent(),
                productPage.getNumber(),
                productPage.getSize(),
                productPage.getTotalElements(),
                productPage.getTotalPages(),
                productPage.isLast()
        );
    }
}
