package com.pluralsight.northwind_api.controller;

import com.pluralsight.northwind_api.model.Product;
import com.pluralsight.northwind_api.repository.ProductRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private final ProductRepository productRepository;

    public ProductController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @GetMapping("")
    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(@PathVariable int id) {
        Optional<Product> product = productRepository.findById(id);
//        if (product.isPresent()) {
//                return ResponseEntity.ok(product.get());
//            }
//            return ResponseEntity.notFound().build();
//        }
        return product.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

//    @PostMapping
//    public Product addProduct(@RequestBody Product product) {
//        product.setProductId(products.size() + 1);
//        products.add(product);
//        return product;
//    }
//
//    @PutMapping("/{id}")
//    public Product updateProduct(@PathVariable int id, @RequestBody Product changes) {
//        // TODO: loop over products. When the ID matches,
//        //       copy the name and price from changes, and return the product.
//        boolean foundAny = false;
//        for (Product product : products) {
//            if (product.getProductId() == id) {
//                product.setProductName(changes.getProductName());
//                product.setUnitPrice(changes.getUnitPrice());
//                foundAny = true;
//                return product;
//            }
//        }
//        // TODO: no match? return null
//        if (!foundAny) {
//            System.out.println("No products matching given product id, please try again.");
//        }
//        return null;
//    }
//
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
