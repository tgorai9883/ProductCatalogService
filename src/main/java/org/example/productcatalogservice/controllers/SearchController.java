package org.example.productcatalogservice.controllers;

import org.example.productcatalogservice.dtos.ProductDto;
import org.example.productcatalogservice.dtos.SearchRequestDto;
import org.example.productcatalogservice.models.Product;
import org.example.productcatalogservice.services.SearchService;
import org.example.productcatalogservice.utils.ProductMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/search")
public class SearchController {
    @Autowired
    private SearchService searchService;

    @PostMapping
    public Page<ProductDto> searchProducts(@RequestBody SearchRequestDto searchRequestDto) {
        return searchService.searchProducts(searchRequestDto.getQuery(), searchRequestDto.getPageNumber(), searchRequestDto.getPageSize(), searchRequestDto.getSortParams())
                .map(ProductMapper::toDto);
    }

    @GetMapping
    public Page<ProductDto> searchProducts(@RequestParam String query, @PageableDefault(page = 0, size = 10) Pageable pageable) {
        return searchService.searchProducts(query, pageable).map(ProductMapper::toDto);
    }
}
