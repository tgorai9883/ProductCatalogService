package org.example.productcatalogservice.services;

import org.example.productcatalogservice.clients.FakeStoreApiClient;
import org.example.productcatalogservice.dtos.FakeStoreProductDto;
import org.example.productcatalogservice.models.Category;
import org.example.productcatalogservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FakeStoreProductService implements IProductService {
    @Autowired
    private FakeStoreApiClient fakeStoreApiClient;

    @Override
    public Product getProductById(Long id) {

        FakeStoreProductDto fakeStoreProductDto = fakeStoreApiClient.getFakeStoreProductById(id);
        if(fakeStoreProductDto == null) return null;
        return from(fakeStoreProductDto);
    }

    @Override
    public Product createProduct(Product productInput) {

        FakeStoreProductDto fakeStoreProductDtoInput = from(productInput);
        FakeStoreProductDto fakeStoreProductDtoOutput = fakeStoreApiClient.createFakeStoreProduct(fakeStoreProductDtoInput);
        if(fakeStoreProductDtoOutput == null) return null;
        return from(fakeStoreProductDtoOutput);
    }

    @Override
    public List<Product> getAllProcducts() {
        return List.of();
    }

    @Override
    public Product replaceProduct(Product product, Long id) {

        FakeStoreProductDto fakeStoreProductDtoInput = from(product);
        FakeStoreProductDto fakeStoreProductDtoOutput = fakeStoreApiClient.replaceFakeStoreProduct(fakeStoreProductDtoInput, id);
        if(fakeStoreProductDtoOutput == null) return null;
        return from(fakeStoreProductDtoOutput);
    }

    @Override
    public void deleteProduct(Long productId) {

    }

    @Override
    public Product getProductDetailsBasedOnUserScope(Long userId, Long productId) {
        return null;
    }

    private Product from(FakeStoreProductDto fakeStoreProductDto) {
        Product product = new Product();
        product.setId(fakeStoreProductDto.getId());
        product.setName(fakeStoreProductDto.getTitle());
        product.setPrice(fakeStoreProductDto.getPrice());
        product.setDescription(fakeStoreProductDto.getDescription());
        product.setImageUrl(fakeStoreProductDto.getImage());
        Category category = new Category();
        category.setName(fakeStoreProductDto.getCategory());
        product.setCategory(category);
        return product;
    }

    private FakeStoreProductDto from(Product product) {
        FakeStoreProductDto fakeStoreProductDto = new FakeStoreProductDto();
        fakeStoreProductDto.setId(product.getId());
        fakeStoreProductDto.setTitle(product.getName());
        fakeStoreProductDto.setPrice(product.getPrice());
        fakeStoreProductDto.setDescription(product.getDescription());
        fakeStoreProductDto.setImage(product.getImageUrl());
        if (product.getCategory() != null) {
            fakeStoreProductDto.setCategory(product.getCategory().getName());
        }
        return fakeStoreProductDto;
    }
}
