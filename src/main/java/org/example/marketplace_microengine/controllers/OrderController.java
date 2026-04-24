package org.example.marketplace_microengine.controllers;

import lombok.RequiredArgsConstructor;
import org.example.marketplace_microengine.dto.OrderRequest;
import org.example.marketplace_microengine.entities.Order;
import org.example.marketplace_microengine.services.OrderService;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public Order create(@RequestBody OrderRequest request){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return orderService.createOrder(username, request.getProductIds());
    }
}
