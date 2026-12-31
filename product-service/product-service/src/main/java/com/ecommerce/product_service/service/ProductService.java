package com.ecommerce.product_service.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ecommerce.product_service.model.Product;
import com.ecommerce.product_service.repository.ProductRepository;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<Product> getAllProducts() {

        // Product product = new Product();
        List<Product> products = productRepository.findAll();
        return products;
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }

    public Product createProduct(Product product) {
        return productRepository.save(product);
    }

    public boolean isAvailable(Long id) {
        Product product = getProductById(id);

        return product != null && product.getAvailableQuantity() > 0;
    }
}