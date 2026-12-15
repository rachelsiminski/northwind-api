package com.pluralsight.northwind_api.controller;

import com.pluralsight.northwind_api.model.Product;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/products")
public class ProductController {
    private List<Product> products;

    public ProductController() {
        products = new ArrayList<>();
        products.add(new Product(1, "Chai", new BigDecimal("18.00")));
        products.add(new Product(2, "Chang", new BigDecimal("19.00")));
        products.add(new Product(3, "Aniseed Syrup", new BigDecimal("10.00")));
        products.add(new Product(4, "Chef Anton's Cajun Seasoning", new BigDecimal("22.00")));
    }

    @GetMapping("")
    public List<Product> getProducts() {
        return products;
    }

    @GetMapping("/{id}")
    public Product getProductById(@PathVariable int id) {
        for (Product product : products) {
            if (product.getProductId() == id) {
                return product;
            }
        }
        return null;
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product) {
        product.setProductId(products.size() + 1);
        products.add(product);
        return product;
    }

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
