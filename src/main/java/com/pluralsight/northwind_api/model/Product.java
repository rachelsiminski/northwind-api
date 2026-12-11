package com.pluralsight.northwind_api.model;

import java.math.BigDecimal;

public class Product {
    private Integer productId;
    private String productName;
    private BigDecimal unitPrice;

    public Product(Integer productId, String productName, BigDecimal unitPrice) {
        this.productId = productId;
        this.productName = productName;
        this.unitPrice = unitPrice;
    }
}
