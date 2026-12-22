package com.pluralsight.northwind_api.service;

import com.pluralsight.northwind_api.model.Product;
import com.pluralsight.northwind_api.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class ProductService {
    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getProducts() {
        return productRepository.findAllWithCategory();
    }

    public Optional<Product> getProductById(@PathVariable int id) {
        return productRepository.findById(id);
    }

    public Product addProduct(@RequestBody Product product) {
        return productRepository.save(product);
    }

    public boolean productExists(int id) {
        return productRepository.existsById(id);
    }

    public Product updateProduct(int id, Product product) {
        product.setProductId(id);
        return productRepository.save(product);
    }

    public void deleteProduct(int id) {
        productRepository.deleteById(id);
    }

    public List<Product> searchByName(String productName) {
        return productRepository.findByProductNameContainingIgnoreCase(productName);
    }

    public List<Product> getProductsByCategory(int categoryId) {
        return productRepository.findByCategoryId(categoryId);
    }
}
