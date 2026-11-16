package com.ecommerce.project.repositories;

import com.ecommerce.project.model.CategoryEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<CategoryEntity,Long> {
    CategoryEntity findByCategoryName(String categoryName);
    Page<CategoryEntity> findAll(Pageable pageable);
}
