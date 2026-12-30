package com.ecommerce.product_service.model;

public class Product {

    private Long id;
    private String name;
    private double price;
    private int availableQuantity;

    public Product(Long id, String name,
            double price, int availableQuantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.availableQuantity = availableQuantity;
    }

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
