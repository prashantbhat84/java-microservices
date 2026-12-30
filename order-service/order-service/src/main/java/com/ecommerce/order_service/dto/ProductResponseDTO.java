package com.ecommerce.order_service.dto;

public class ProductResponseDTO {

    private Long id;
    private String name;
    private double price;
    private int availableQuantity;

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getAvailableQuantity() {
        return availableQuantity;
    }
}
