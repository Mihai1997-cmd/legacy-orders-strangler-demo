package org.example.moderngateway.service;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.example.moderngateway.dto.OrderRequest;
import org.example.moderngateway.dto.OrderResponse;
import org.example.moderngateway.legacy.LegacyOrderClient;
import org.example.moderngateway.legacy.LegacyOrderDto;
import org.example.moderngateway.legacy.LegacyOrderMapper;
import org.example.moderngateway.mapper.OrderMapper;
import org.example.moderngateway.model.Order;
import org.example.moderngateway.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.example.moderngateway.config.MigrationRegistry;

import java.util.List;

@Slf4j
@AllArgsConstructor
@Service
public class OrderService {

    private final MigrationRegistry migrationRegistry;
    private final LegacyOrderClient legacyOrderClient;
    private final OrderRepository orderRepository;


    public OrderResponse createOrder(OrderRequest request) {
        int total = request.getQuantity() * request.getUnitPriceCents();
        Order order = OrderMapper.toEntity(request, total);
        Order saved = orderRepository.save(order);
        return OrderMapper.toResponse(saved);
    }

    public List<OrderResponse> getAllOrders() {
        return orderRepository.findAll().stream()
                .map(OrderMapper::toResponse)
                .toList();
    }


    // legacy below



    public OrderResponse createLegacyOrder(OrderRequest request) {
        LegacyOrderDto legacyRequest = LegacyOrderMapper.toLegacyRequest(request);
        LegacyOrderDto legacyResponse = legacyOrderClient.placeOrder(legacyRequest);
        return LegacyOrderMapper.fromLegacyResponse(legacyResponse);
    }



    // automatic migration below

    public OrderResponse routeOrder(OrderRequest request) {
        if (migrationRegistry.isMigrated(request.getCustomerId())) {
            log.info("Routing order for customer {} to MODERN path", request.getCustomerId());
            return createOrder(request); // metoda existentă, scrie în baza nouă
        } else {
            log.info("Routing order for customer {} to LEGACY path", request.getCustomerId());
            LegacyOrderDto legacyRequest = LegacyOrderMapper.toLegacyRequest(request);
            LegacyOrderDto legacyResponse = legacyOrderClient.placeOrder(legacyRequest);
            return LegacyOrderMapper.fromLegacyResponse(legacyResponse);
        }
    }
}