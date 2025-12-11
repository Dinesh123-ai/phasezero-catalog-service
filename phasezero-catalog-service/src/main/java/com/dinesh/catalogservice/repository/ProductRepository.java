package com.dinesh.catalogservice.repository;

import com.dinesh.catalogservice.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProductRepository extends JpaRepository<Product, Long> {

    Optional<Product> findByPartNumber(String partNumber);

    List<Product> findByPartNameContainingIgnoreCase(String partName);

    List<Product> findByCategoryIgnoreCase(String category);

    List<Product> findAllByOrderByPriceAsc();
}
