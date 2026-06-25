package com.example.orderservice.client;

import com.example.orderservice.dto.ProductResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "product-service"
)
public interface ProductClient {

    @GetMapping("/products/{id}")
    ProductResponse getProductById(
            @PathVariable Long id
    );
}