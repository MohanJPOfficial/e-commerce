package com.ecommerce.project.product.repository;

import com.ecommerce.project.category.model.CategoryEntity;
import com.ecommerce.project.product.entity.ProductEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, Long> {

    Page<ProductEntity> findAllByCategoryOrderByPriceDesc(CategoryEntity category, Pageable pageable);

    Page<ProductEntity> findByProductNameLikeIgnoreCase(String keyword, Pageable pageable);
}
