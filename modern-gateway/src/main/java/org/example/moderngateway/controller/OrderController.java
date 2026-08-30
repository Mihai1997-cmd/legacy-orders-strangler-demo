package org.example.moderngateway.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.moderngateway.dto.OrderRequest;
import org.example.moderngateway.dto.OrderResponse;
import org.example.moderngateway.service.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createOrder(@Valid @RequestBody OrderRequest request) {
        return orderService.createOrder(request);
    }

    @GetMapping
    public List<OrderResponse> getAllOrders() {
        return orderService.getAllOrders();
    }


    // legacy below

    @PostMapping("/legacy")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse createLegacyOrder(@Valid @RequestBody OrderRequest request) {
        return orderService.createLegacyOrder(request);
    }

    // migration below

    @PostMapping("/route")
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse routeOrder(@Valid @RequestBody OrderRequest request) {
        return orderService.routeOrder(request);
    }
}
