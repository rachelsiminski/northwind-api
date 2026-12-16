package com.pluralsight.northwind_api.repository;

import com.pluralsight.northwind_api.model.Product;
import com.pluralsight.northwind_api.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
    List<Supplier> findBySupplierNameContainingIgnoreCase(String supplierName);
}