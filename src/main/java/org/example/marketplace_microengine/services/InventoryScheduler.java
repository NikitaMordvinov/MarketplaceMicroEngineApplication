package org.example.marketplace_microengine.services;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.marketplace_microengine.entities.Product;
import org.example.marketplace_microengine.repository.ProductRepository;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class InventoryScheduler {

    private final ProductRepository productRepository;
    private final CurrencyService currencyService;

    @Scheduled(fixedRate = 60000)
    public void checkOutOfStockProducts() {
        log.info("--- Начинаеться проверка склада ---");

        List<Product> outOfStock = productRepository.findByQuantity(0);

        if (!outOfStock.isEmpty()) {
            log.warn("ВНИМАНИЕ! На складе закончились товары:");
            outOfStock.forEach(product -> log.warn("- ID: {}, Name: {}", product.getId(), product.getName()));
        } else {
            log.info("Все товары в наличии.");
        }

        currencyService.fetchExchangeRates();
    }
}
