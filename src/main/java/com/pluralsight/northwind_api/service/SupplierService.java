package com.pluralsight.northwind_api.service;

import com.pluralsight.northwind_api.model.Product;
import com.pluralsight.northwind_api.model.Supplier;
import com.pluralsight.northwind_api.repository.SupplierRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;
import java.util.Optional;

@Service
public class SupplierService {
    private final SupplierRepository supplierRepository;

    public SupplierService(SupplierRepository supplierRepository) {
        this.supplierRepository = supplierRepository;
    }

    public List<Supplier> getSuppliers() {
        return supplierRepository.findAll();
    }

    public Optional<Supplier> getSupplierById(@PathVariable int id) {
        return supplierRepository.findById(id);
    }

    public Supplier addSupplier(@RequestBody Supplier supplier) {
        return supplierRepository.save(supplier);
    }

    public boolean supplierExists(int id) {
        return supplierRepository.existsById(id);
    }

    public Supplier updateSupplier(int id, Supplier supplier) {
        supplier.setSupplierId(id);
        return supplierRepository.save(supplier);
    }

    public void deleteSupplier(int id) {
        supplierRepository.deleteById(id);
    }

    public List<Supplier> searchByName(String supplierName) {
        return supplierRepository.findBySupplierNameContainingIgnoreCase(supplierName);
    }
}
