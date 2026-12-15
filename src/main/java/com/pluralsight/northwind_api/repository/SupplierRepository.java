package com.pluralsight.northwind_api.repository;

import com.pluralsight.northwind_api.model.Supplier;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SupplierRepository extends JpaRepository<Supplier, Integer> {
}