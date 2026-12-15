package com.pluralsight.northwind_api.controller;

import com.pluralsight.northwind_api.model.Product;
import com.pluralsight.northwind_api.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("")
    public List<Product> getProducts() {
        return productService.getProducts();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Optional<Product> product = productService.getProductById(id);
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Product> addProduct(@RequestBody Product product) {
        Product savedProduct = productService.addProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedProduct);
    }

    @PutMapping
    public ResponseEntity<Product> updateProduct(@PathVariable int id, @RequestBody Product product) {
        if (!productService.productExists(id)) {
            return ResponseEntity.notFound().build();
        }
        Product updatedProduct = productService.updateProduct(id, product);
        return ResponseEntity.ok(updatedProduct);
    }

//    @DeleteMapping("/{id}")
//    public void deleteProduct(@PathVariable int id) {
//        // TODO: loop with an index. When the ID matches,
//        //       products.remove(index), then return.
//        for (int i = 0; i < products.size(); i++) {
//            if (products.get(i).getProductId() == id) {
//                products.remove(i);
//                return;
//            }
//        }
//    }
}
