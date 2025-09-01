package org.example.productcatalogservice.services;

import org.example.productcatalogservice.clients.FakeStoreApiClient;
import org.example.productcatalogservice.dtos.FakeStoreProductDto;
import org.example.productcatalogservice.models.Category;
import org.example.productcatalogservice.models.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Primary;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Primary
public class FakeStoreProductService implements IProductService {
    @Autowired
    private FakeStoreApiClient fakeStoreApiClient;

    @Autowired
    private RedisTemplate<String, Object> redisTemplate;

    @Override
    public Product getProductById(Long id) {

        FakeStoreProductDto fakeStoreProductDto = null;

        fakeStoreProductDto = (FakeStoreProductDto) redisTemplate.opsForHash().get("PRODUCT_BY_ID", id);

        if (fakeStoreProductDto == null) {
            fakeStoreProductDto = fakeStoreApiClient.getFakeStoreProductById(id);
            if(fakeStoreProductDto == null) return null;
            redisTemplate.opsForHash().put("PRODUCT_BY_ID", id, fakeStoreProductDto);
        }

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
