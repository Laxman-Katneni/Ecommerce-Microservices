package com.ecommerce.microservices.product.controller;

import com.ecommerce.microservices.product.dto.ProductRequest;
import com.ecommerce.microservices.product.dto.ProductResponse;
import com.ecommerce.microservices.product.repository.ProductRepository;
import com.ecommerce.microservices.product.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
    private final ProductRepository productRepository;


    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ProductResponse createProduct(@RequestBody ProductRequest product) {
        return productService.createProduct(product);

    }

    // to read all products
    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<ProductResponse> getAllProducts() {
        return productService.getAllProducts();
    }
}
