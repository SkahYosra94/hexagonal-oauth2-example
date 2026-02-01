package com.archi.hexagonal.oauth.infrastructure.adapters.output.mapper;

import com.archi.hexagonal.oauth.domain.model.Product;
import com.archi.hexagonal.oauth.infrastructure.adapters.output.entity.ProductEntity;
import org.springframework.stereotype.Component;

@Component
public class ProductPersistenceMapper {

    public ProductEntity toEntity(Product product){
        ProductEntity entity=new ProductEntity();
        entity.setName(product.name());
        entity.setDescription(product.description());
        return entity;
    }

    public Product toProduct(ProductEntity productEntity){
        return new Product(productEntity.getId(), productEntity.getName(), productEntity.getDescription());
    }
}
