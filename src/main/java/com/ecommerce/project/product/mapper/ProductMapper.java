package com.ecommerce.project.product.mapper;

import com.ecommerce.project.product.dto.CreateProductDto;
import com.ecommerce.project.product.dto.ProductDto;
import com.ecommerce.project.product.entity.ProductEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingConstants;

@Mapper(componentModel = MappingConstants.ComponentModel.SPRING)
public interface ProductMapper {

    ProductEntity toProductEntity(CreateProductDto createProductDto);

    @Mapping(
            target = "discountedPrice",
            expression = "java(productEntity.getPrice() - (productEntity.getPrice() * productEntity.getDiscount() / 100))"
    )
    ProductDto toDto(ProductEntity productEntity);
}
