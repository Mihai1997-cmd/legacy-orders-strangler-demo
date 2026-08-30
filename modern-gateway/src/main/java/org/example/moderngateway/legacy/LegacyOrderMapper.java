package org.example.moderngateway.legacy;

import lombok.NoArgsConstructor;
import org.example.moderngateway.dto.OrderRequest;
import org.example.moderngateway.dto.OrderResponse;

@NoArgsConstructor
public class LegacyOrderMapper {

    public static LegacyOrderDto toLegacyRequest(OrderRequest request) {
        LegacyOrderDto dto = new LegacyOrderDto();
        dto.setCust_id(request.getCustomerId());
        dto.setCustName(request.getCustomerName());
        dto.setCustEmail( request.getCustomerEmail());
        dto.setProductCode(request.getProductCode());
        dto.setProductName(request.getProductName());
        dto.setQty( request.getQuantity());
        dto.setUnitPriceCents(request.getUnitPriceCents());
        return dto;
    }

    public static OrderResponse fromLegacyResponse(LegacyOrderDto legacy) {
        return OrderResponse.builder()
                .customerName(legacy.getCustName())
                .productName(legacy.getProductName())
                .quantity(legacy.getQty())
                .totalAmountCents(legacy.getTotalAmt())
                .status(legacy.getOrderStatus())
                .build();
    }
}
