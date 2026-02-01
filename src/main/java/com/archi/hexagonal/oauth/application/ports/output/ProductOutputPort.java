package com.archi.hexagonal.oauth.application.ports.output;

import com.archi.hexagonal.oauth.domain.model.Product;

import java.util.List;
import java.util.Optional;

public interface ProductOutputPort {
    Product saveProduct(Product product);
    Optional<Product> getProductById(Long id);
    List<Product> getAllProduct();
    void deleteProductById(Long id);
}
