package org.example.moderngateway.legacy;

import lombok.Data;

@Data
public class LegacyOrderDto {
    private String cust_id;
    private String custName;
    private String custEmail;
    private String productCode;
    private String productName;
    private Integer qty;
    private Integer unitPriceCents;
    private Integer totalAmt;
    private String orderStatus;
}
