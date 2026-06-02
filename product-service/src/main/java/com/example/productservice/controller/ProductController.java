package com.example.productservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import com.example.productservice.event.ProductCreatedEvent;
import com.example.productservice.event.ProductEventProducer;
import com.example.productservice.product.Product;
import com.example.productservice.product.ProductRequest;
import com.example.productservice.repository.ProductRepository;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {
    
     private final ProductRepository productRepository;
     private final ProductEventProducer productEventProducer;

 @PostMapping
public Product create(@RequestBody ProductRequest request) {
    Product product = Product.builder()
            .name(request.name())
            .price(request.price())
            .build();

    Product savedProduct = productRepository.save(product);

    productEventProducer.sendProductCreatedEvent(
            new ProductCreatedEvent(
                    savedProduct.getId(),
                    savedProduct.getName(),
                    savedProduct.getPrice()
            )
    );

    return savedProduct;
}

    @GetMapping
    public List<Product> findAll() {
        return productRepository.findAll();
    }

    @GetMapping("/{id}")
    public Product findById(@PathVariable Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));
    }

    @PutMapping("/{id}")
    public Product update(@PathVariable Long id, @RequestBody ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setName(request.name());
        product.setPrice(request.price());

        return productRepository.save(product);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        productRepository.deleteById(id);
    }
}
