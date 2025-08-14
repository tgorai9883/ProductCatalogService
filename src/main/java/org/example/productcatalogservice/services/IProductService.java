package org.example.productcatalogservice.services;

import org.example.productcatalogservice.models.Product;

import java.util.List;

public interface IProductService {
    Product getProductById(Long id);

    Product createProduct(Product product);

    List<Product> getAllProcducts();

    Product replaceProduct(Product product, Long id);

    void deleteProduct(Long productId);

    Product getProductDetailsBasedOnUserScope(Long userId, Long productId);
}
