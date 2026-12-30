package com.ecommerce.order_service.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ecommerce.order_service.dto.CreateOrderRequest;
import com.ecommerce.order_service.model.Order;

@Service
public class OrderService {

    private final Map<Long, Order> orders = new HashMap<>();

    private Long nextOrderId = 1L;

    public Order createOrder(CreateOrderRequest request) {

        Order order = new Order(
                nextOrderId,
                request.getProductId(),
                request.getQuantity(),
                0,
                "PENDING");

        orders.put(nextOrderId, order);

        nextOrderId++;

        return order;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }

    public Order getOrderById(Long id) {
        return orders.get(id);
    }
}
