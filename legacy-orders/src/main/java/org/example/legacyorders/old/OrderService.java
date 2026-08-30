package org.example.legacyorders.old;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public LegacyOrderDto placeOrder(LegacyOrderDto dto) {
        validate(dto);
        calculateTotal(dto);
        dto.orderStatus = "NEW";

        orderRepository.insertOrder(dto);
        notifyCustomer(dto);

        return dto;
    }

    private void validate(LegacyOrderDto dto) {
        if (dto.cust_id == null || dto.cust_id.isEmpty()) {
            throw new RuntimeException("Missing customer id");
        }
        if (dto.qty <= 0) {
            throw new RuntimeException("Invalid quantity");
        }
        if (dto.unitPriceCents <= 0) {
            throw new RuntimeException("Invalid price");
        }
    }

    private void calculateTotal(LegacyOrderDto dto) {
        dto.totalAmt = dto.qty * dto.unitPriceCents;
    }

    private void notifyCustomer(LegacyOrderDto dto) {
        System.out.println("Notifying " + dto.custEmail + " about order for " + dto.productName);
    }
}