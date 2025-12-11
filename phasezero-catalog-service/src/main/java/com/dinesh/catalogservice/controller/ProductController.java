package com.dinesh.catalogservice.controller;

import com.dinesh.catalogservice.dto.ProductRequest;
import com.dinesh.catalogservice.model.Product;
import com.dinesh.catalogservice.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // 1. Add product
    @PostMapping
    public Product addProduct(@Valid @RequestBody ProductRequest request) {
        return productService.addProduct(request);
    }

    // 2. List all products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // 3. Search by name
    @GetMapping("/search")
    public List<Product> searchByName(@RequestParam String name) {
        return productService.searchByName(name);
    }

    // 4. Filter by category
    @GetMapping("/filter")
    public List<Product> filterByCategory(@RequestParam String category) {
        return productService.filterByCategory(category);
    }

    // 5. Sort by price ascending
    @GetMapping("/sorted-by-price")
    public List<Product> sortByPrice() {
        return productService.sortByPrice();
    }

    // 6. Inventory value
    @GetMapping("/inventory/value")
    public double getInventoryValue() {
        return productService.getInventoryValue();
    }
}
