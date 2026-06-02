package com.ecommerce.demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.ecommerce.demo.entity.Product;
import com.ecommerce.demo.service.ProductService;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @PostMapping
    public Product createProduct(
            @RequestBody Product product) {
        return service.saveProduct(product);
    }

    @GetMapping
    public List<Product> getAllProducts() {
        return service.getAllProducts();
    }

    @GetMapping("/{id}")
    public Product getProduct(
            @PathVariable Long id) {
        return service.getProductById(id);
    }

    @GetMapping("/category/{category}")
    public List<Product> getCategoryProducts(
            @PathVariable String category) {
        return service.getByCategory(category);
    }

    @PutMapping("/{id}")
    public Product updateProduct(
            @PathVariable Long id,
            @RequestBody Product product) {
        return service.updateProduct(id, product);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(
            @PathVariable Long id) {

        service.deleteProduct(id);

        return "Product Deleted Successfully";
    }
}