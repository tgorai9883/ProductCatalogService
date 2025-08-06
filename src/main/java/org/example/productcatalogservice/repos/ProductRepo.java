package org.example.productcatalogservice.repos;

import org.example.productcatalogservice.models.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepo extends JpaRepository<Product, Long> {
    Product save(Product product);
    Optional<Product> findById(Long id);
    List<Product> findAll();
    List<Product> findProductByPriceBetween(BigDecimal minPrice, BigDecimal maxPrice);
    Page<Product> findByNameContainingIgnoreCase(String name, Pageable pageable);

    //@Query("SELECT p.name FROM Product p where p.id=?1")
    @Query("SELECT p.name FROM Product p where p.id=:id")
    String getNameById_(Long id);
}
