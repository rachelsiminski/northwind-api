package com.pluralsight.northwind_api.repository;

import com.pluralsight.northwind_api.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

// JpaRepository<the entity, the type of its ID>: Spring writes the class for us
public interface ProductRepository extends JpaRepository<Product, Integer> {
}
