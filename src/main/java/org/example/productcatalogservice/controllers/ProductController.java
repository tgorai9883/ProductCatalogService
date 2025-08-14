package org.example.productcatalogservice.controllers;

import org.example.productcatalogservice.dtos.CategoryDto;
import org.example.productcatalogservice.dtos.ProductDto;
import org.example.productcatalogservice.models.Category;
import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.services.IProductService;
import org.example.productcatalogservice.utils.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
public class ProductController {

    @Autowired
//    @Qualifier("storageProductService")
    private IProductService productService;

//    public ProductController(IProductService productService) {
//        this.productService = productService;
//    }

    @GetMapping("/products")
    public List<ProductDto> getAllProducts() {
        List<ProductDto> productDtos = new ArrayList<>();
        List<Product> products = productService.getAllProcducts();
        for(Product product : products) {
            productDtos.add(ProductMapper.toDto(product));
        }
        return productDtos;
    }

    @GetMapping("/products/{id}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable("id") Long productId) {
        if(productId <= 0) {
            throw new IllegalArgumentException("Product Id not found");
        }
        Product product = productService.getProductById(productId);
        if(product != null) {
            ProductDto productDto = ProductMapper.toDto(product);
            return new ResponseEntity<>(productDto,HttpStatus.OK);
        }
        return null;
    }

    @PostMapping("/products")
    public ProductDto createProduct(@RequestBody ProductDto productDto) {
        Product product = ProductMapper.toEntity(productDto);
        Product output = productService.createProduct(product);
        if(output != null) {
            return ProductMapper.toDto(output);
        }
        return null;
    }

    @PutMapping("/products/{id}")
    public ProductDto replaceProduct(@PathVariable Long id, @RequestBody ProductDto productDto) {
        Product productInput = ProductMapper.toEntity(productDto);
        Product productOutput = productService.replaceProduct(productInput, id);
        if(productOutput == null) {
            return null;
        }
        return ProductMapper.toDto(productOutput);
    }

    @DeleteMapping("products/{id}")
    public void deleteProduct(@PathVariable("id") Long productId) {
        productService.deleteProduct(productId);
    }

    @GetMapping("/products/{userId}/{productId}")
    public ProductDto getProductDetailsBasedOnUserScope(@PathVariable Long userId, @PathVariable Long productId) {
        Product product = productService.getProductDetailsBasedOnUserScope(userId, productId);
        return ProductMapper.toDto(product);
    }

}
