package org.example.productcatalogservice.services;

import org.example.productcatalogservice.dtos.ProductDto;
import org.example.productcatalogservice.dtos.SortParam;
import org.example.productcatalogservice.dtos.SortType;
import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.repos.ProductRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SearchService {
    @Autowired
    private ProductRepo productRepo;

    public Page<Product> searchProducts(String query, Integer pageNumber, Integer pageSize, List<SortParam> sortParams) {

        List<Sort.Order> orders = sortParams.stream()
                .map(p -> new Sort.Order(
                        p.getSortType() == SortType.ASC ? Sort.Direction.ASC : Sort.Direction.DESC,
                        p.getSortCriteria()))
                .toList();

        Sort sort = orders.isEmpty() ? Sort.unsorted() : Sort.by(orders);
        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);

        return searchProducts(query, pageable);
    }

    public Page<Product> searchProducts(String query, Pageable pageable) {
        return productRepo.findByNameContainingIgnoreCase(query, pageable);
    }
}