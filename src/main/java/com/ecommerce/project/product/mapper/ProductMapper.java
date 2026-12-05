package com.ecommerce.project.product.mapper;

import com.ecommerce.project.product.dto.CreateProductDto;
import com.ecommerce.project.product.dto.ProductDto;
import com.ecommerce.project.product.dto.ProductResponseDto;
import com.ecommerce.project.product.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

import java.util.List;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    ProductEntity toProductEntity(CreateProductDto createProductDto);

    default List<ProductDto> toDtoList(List<ProductEntity> productEntities) {
        return productEntities.stream()
                .map(this::toDto)
                .toList();
    }

    default ProductResponseDto toResponseDto(
            List<ProductEntity> productEntities,
            int pageNumber,
            int pageSize,
            long totalElements,
            int totalPages,
            boolean isLastPage
    ) {
        return new ProductResponseDto(toDtoList(productEntities), pageNumber, pageSize, totalElements, totalPages, isLastPage);
    }

    @Mapping(
            target = "discountedPrice",
            expression = "java(productEntity.getPrice() - (productEntity.getPrice() * productEntity.getDiscount() / 100))"
    )
    ProductDto toDto(ProductEntity productEntity);
}
