package com.ecommerce.order_service.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.ecommerce.order_service.dto.ProductResponseDTO;

@Component
public class ProductClient {

    private final RestClient restClient;

    public ProductClient(RestClient productRestClient) {
        this.restClient = productRestClient;
    }

    public ProductResponseDTO getProductById(Long productId) {

        return restClient.get()
                .uri("/products/{id}", productId)
                .retrieve()
                .body(ProductResponseDTO.class);
    }
}