package com.archi.hexagonal.oauth.infrastructure.adapters.output.repository;

import com.archi.hexagonal.oauth.infrastructure.adapters.output.entity.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<ProductEntity,Long> {
}
