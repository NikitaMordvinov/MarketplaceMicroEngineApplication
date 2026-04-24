package org.example.marketplace_microengine.controllers;


import lombok.RequiredArgsConstructor;
import org.example.marketplace_microengine.entities.Product;
import org.example.marketplace_microengine.repository.ProductRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductRepository productRepository;

    @GetMapping
    public List<Product> getAll(){
        return productRepository.findAll();
    };

    @PostMapping
    public Product create(@RequestBody Product product){
      return productRepository.save(product);
    };
}
