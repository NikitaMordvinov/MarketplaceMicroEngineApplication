package org.example.marketplace_microengine.repository;

import org.example.marketplace_microengine.entities.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product,Long> {

    List<Product> findByQuantity(Integer quantity);

}
