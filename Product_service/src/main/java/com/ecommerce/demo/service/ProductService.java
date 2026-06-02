package com.ecommerce.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.demo.entity.Product;
import com.ecommerce.demo.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository repository;

    public ProductService(ProductRepository repository) {
        this.repository = repository;
    }

    public Product saveProduct(Product product) {
        return repository.save(product);
    }

    public List<Product> getAllProducts() {
        return repository.findAll();
    }

    public Product getProductById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Product Not Found"));
    }

    public List<Product> getByCategory(String category) {
        return repository.findByCategory(category);
    }

    public Product updateProduct(Long id,
                                 Product product) {

        Product existing = getProductById(id);

        existing.setName(product.getName());
        existing.setDescription(product.getDescription());
        existing.setPrice(product.getPrice());
        existing.setCategory(product.getCategory());
        existing.setImageUrl(product.getImageUrl());

        return repository.save(existing);
    }

    public void deleteProduct(Long id) {
        repository.deleteById(id);
    }
}