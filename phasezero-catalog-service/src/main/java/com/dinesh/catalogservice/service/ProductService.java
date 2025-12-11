package com.dinesh.catalogservice.service;

import com.dinesh.catalogservice.dto.ProductRequest;
import com.dinesh.catalogservice.exception.BadRequestException;
import com.dinesh.catalogservice.exception.ResourceAlreadyExistsException;
import com.dinesh.catalogservice.model.Product;
import com.dinesh.catalogservice.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // 1. Add new product
    public Product addProduct(ProductRequest request) {

        if (productRepository.findByPartNumber(request.getPartNumber()).isPresent()) {
            throw new ResourceAlreadyExistsException("Product with partNumber already exists");
        }

        if (request.getPrice() < 0 || request.getStock() < 0) {
            throw new BadRequestException("Price and stock must be non-negative");
        }

        // Normalize partName to lowercase
        String normalizedName = request.getPartName().toLowerCase();

        Product product = new Product(
                request.getPartNumber(),
                normalizedName,
                request.getCategory(),
                request.getPrice(),
                request.getStock()
        );

        return productRepository.save(product);
    }

    // 2. List all products
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // 3. Search by name (contains, ignore case)
    public List<Product> searchByName(String name) {
        return productRepository.findByPartNameContainingIgnoreCase(name);
    }

    // 4. Filter by category
    public List<Product> filterByCategory(String category) {
        return productRepository.findByCategoryIgnoreCase(category);
    }

    // 5. Sort by price ascending
    public List<Product> sortByPrice() {
        return productRepository.findAllByOrderByPriceAsc();
    }

    // 6. Inventory value = sum(price * stock)
    public double getInventoryValue() {
        return productRepository.findAll()
                .stream()
                .mapToDouble(p -> p.getPrice() * p.getStock())
                .sum();
    }
}
