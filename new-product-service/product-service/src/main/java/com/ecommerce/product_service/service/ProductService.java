package com.ecommerce.product_service.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.ecommerce.product_service.model.Product;

@Service
public class ProductService {

    private final Map<Long, Product> products = new HashMap<>();

    public ProductService() {
        products.put(1L,
                new Product(1L, "MacBook Air", 1200, 10));

        products.put(2L,
                new Product(2L, "iPhone", 999, 5));

        products.put(3L,
                new Product(3L, "iPad", 799, 0));
    }

    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    public Product getProductById(Long id) {
        return products.get(id);
    }

    public boolean isAvailable(Long id) {
        Product product = products.get(id);

        return product != null &&
                product.getAvailableQuantity() > 0;
    }
}
