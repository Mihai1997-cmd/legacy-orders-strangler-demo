package org.example.moderngateway.repository;

import org.example.moderngateway.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
