package org.example.productcatalogservice.services;

import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.models.Status;
import org.example.productcatalogservice.repos.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
@Primary
public class StorageProductService implements IProductService{
    @Autowired
    private ProductRepo productRepo;

    @Override
    public Product getProductById(Long id) {
        Optional<Product> optionalProduct = productRepo.findById(id);
        return optionalProduct.orElse(null);
    }

    @Override
    public Product createProduct(Product product) {
        product.setLastUpdatedAt(Date.from(Instant.now()));
        product.setCreatedAt(Date.from(Instant.now()));
        return productRepo.save(product);
    }

    @Override
    public List<Product> getAllProcducts() {
        return productRepo.findAll();
    }

    @Override
    public Product replaceProduct(Product product, Long id) {
        product.setId(id);
        return productRepo.save(product);
    }

    @Override
    public void deleteProduct(Long productId) {
        Product product = productRepo.findById(productId).orElse(null);
        if (product != null) {
            product.setStatus(Status.DELETED);
            product.setLastUpdatedAt(Date.from(Instant.now()));
        }
    }
}
