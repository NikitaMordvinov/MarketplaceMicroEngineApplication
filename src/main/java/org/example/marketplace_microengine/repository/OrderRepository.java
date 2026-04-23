package org.example.marketplace_microengine.repository;

import org.example.marketplace_microengine.entities.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order,Long> {


}
