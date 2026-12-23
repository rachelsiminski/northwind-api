package com.pluralsight.northwind_api.repository;

import com.pluralsight.northwind_api.model.OrderDetail;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Integer> {

}
