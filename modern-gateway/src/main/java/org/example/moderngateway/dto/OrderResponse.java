package org.example.moderngateway.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OrderResponse {
    private Long id;
    private String customerName;
    private String productName;
    private Integer quantity;
    private Integer totalAmountCents;
    private String status;
}
