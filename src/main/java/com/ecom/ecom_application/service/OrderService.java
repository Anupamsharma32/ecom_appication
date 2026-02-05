package com.ecom.ecom_application.service;


import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collector;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

import com.ecom.ecom_application.dtos.OrderItemDTO;
import com.ecom.ecom_application.dtos.OrderResponse;
import com.ecom.ecom_application.models.CartItem;
import com.ecom.ecom_application.models.Order;
import com.ecom.ecom_application.models.OrderItem;
import com.ecom.ecom_application.models.OrderStatus;
import com.ecom.ecom_application.models.User;
import com.ecom.ecom_application.repositories.OrderRepository;
import com.ecom.ecom_application.repositories.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final CartService cartService;
    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    public Optional<OrderResponse> createOrder(String userId) {
        // validate for cart items
        List<CartItem> cartItems = cartService.getCart(userId);
        if (cartItems.isEmpty()) {
            return Optional.empty();
        }
        // validate for users
        Optional<User> userOptional = userRepository.findById(Long.valueOf(userId));
        if (userOptional.isEmpty()) {
            return Optional.empty();
        }
        User user = userOptional.get();

        // calculate total price

        BigDecimal totalAmount = BigDecimal.ZERO;

        for (CartItem item : cartItems) {
            totalAmount = totalAmount.add(item.getPrice());
        }

        // create order

        Order order = new Order();
        order.setUser(user);
        order.setStatus(OrderStatus.CONFIRMED);
        order.setTotalAmount(totalAmount);
        List<OrderItem> orderItems = cartItems.stream().map(item -> new OrderItem(
                null,
                item.getProduct(),
                item.getQuantity(),
                item.getPrice(),
                order)).toList();
        order.setItems(orderItems);
        Order savedOrder = orderRepository.save(order);
        // clear the cart (order is placed then cart should be clear)
        cartService.clearCart(userId);
        return Optional.of(mapToOrderResponse(savedOrder));
    }

    private OrderResponse mapToOrderResponse(Order order) {
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getStatus(),
                order.getItems().stream()
                        .map(orderItem -> new OrderItemDTO(
                                orderItem.getId(),
                                orderItem.getProduct().getId(),
                                orderItem.getQuantity(),
                                orderItem.getPrice(),
                                orderItem.getPrice()
                                        .multiply(BigDecimal.valueOf(orderItem.getQuantity()))))
                        .collect(Collectors.toList()),
                order.getCreatedAt());
    }

}
