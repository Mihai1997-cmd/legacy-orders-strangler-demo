package org.example.moderngateway.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "orders")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerId;
    private String customerName;
    private String customerEmail;

    private String productCode;
    private String productName;
    private Integer quantity;
    private Integer unitPriceCents;
    private Integer totalAmountCents;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

}
