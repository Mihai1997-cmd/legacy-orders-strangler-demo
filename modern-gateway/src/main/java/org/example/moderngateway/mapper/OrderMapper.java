package org.example.moderngateway.mapper;

import lombok.NoArgsConstructor;
import org.example.moderngateway.dto.OrderRequest;
import org.example.moderngateway.dto.OrderResponse;
import org.example.moderngateway.model.Order;
import org.example.moderngateway.model.OrderStatus;

@NoArgsConstructor
public class OrderMapper {

    public static Order toEntity(OrderRequest request, int totalAmountCents) {
        return Order.builder()
                .customerId(request.getCustomerId())
                .customerName(request.getCustomerName())
                .customerEmail(request.getCustomerEmail())
                .productCode(request.getProductCode())
                .productName(request.getProductName())
                .quantity(request.getQuantity())
                .unitPriceCents(request.getUnitPriceCents())
                .totalAmountCents(totalAmountCents)
                .status(OrderStatus.NEW)
                .build();
    }

    public static OrderResponse toResponse(Order order) {
        return OrderResponse.builder()
                .id(order.getId())
                .customerName(order.getCustomerName())
                .productName(order.getProductName())
                .quantity(order.getQuantity())
                .totalAmountCents(order.getTotalAmountCents())
                .status(order.getStatus().name())
                .build();
    }
}
