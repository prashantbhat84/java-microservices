package com.ecommerce.order_service.model;

public class Order {

    private Long id;
    private Long productId;
    private int quantity;
    private double totalPrice;
    private String status;

    public Order(Long id, Long productId, int quantity,
            double totalPrice, String status) {
        this.id = id;
        this.productId = productId;
        this.quantity = quantity;
        this.totalPrice = totalPrice;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public Long getProductId() {
        return productId;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getTotalPrice() {
        return totalPrice;
    }

    public String getStatus() {
        return status;
    }
}
