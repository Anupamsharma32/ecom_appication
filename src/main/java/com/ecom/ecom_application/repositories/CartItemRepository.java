package com.ecom.ecom_application.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.ecom.ecom_application.models.CartItem;
import com.ecom.ecom_application.models.Product;
import com.ecom.ecom_application.models.User;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    CartItem findByUserAndProduct(User user, Product product);
    List<CartItem> findByUser(User user);
    void deleteByUserAndProduct(User user, Product product);
    void deleteByUser(User user);
}
