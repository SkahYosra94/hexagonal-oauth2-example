package com.archi.hexagonal.oauth.application.ports.input;

import com.archi.hexagonal.oauth.domain.model.Product;

import java.util.List;

public interface ProductInputPort {
    Product createProduct(Product product);
    Product getProductById(Long id);
    List<Product> getAllProducts();
    void deleteProductById(Long id);
}
