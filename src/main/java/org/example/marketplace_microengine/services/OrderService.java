package org.example.marketplace_microengine.services;


import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.marketplace_microengine.entities.Order;
import org.example.marketplace_microengine.entities.Product;
import org.example.marketplace_microengine.entities.User;
import org.example.marketplace_microengine.repository.OrderRepository;
import org.example.marketplace_microengine.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;
    private final UserService userService;

    @Transactional
    public Order createOrder(String username, List<Long> productsIds){
        User user = userService.findByUsername(username);

        List<Product> products = productRepository.findAllById(productsIds);
        if (products.isEmpty()){
            throw new RuntimeException("No products found");
        }

        for (Product product : products) {
            if (product.getQuantity() <= 0){
                throw new RuntimeException("Product" + product.getName() + "is out of Stock!");
            }
            product.setQuantity(product.getQuantity()-1);
        }

        double total = products.stream().mapToDouble(Product::getPrice).sum();
        Order order = new Order();
        order.setUser(user);
        order.setProducts(products);
        order.setTotalPrice(total);

        return orderRepository.save(order);
    };
}
