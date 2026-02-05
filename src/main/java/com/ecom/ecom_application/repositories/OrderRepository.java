package com.ecom.ecom_application.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ecom.ecom_application.models.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long> {
    
}
