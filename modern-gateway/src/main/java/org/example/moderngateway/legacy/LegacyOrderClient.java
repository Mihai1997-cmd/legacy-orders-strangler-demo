package org.example.moderngateway.legacy;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

@Component
public class LegacyOrderClient {

    private final WebClient legacyWebClient;

    public LegacyOrderClient(WebClient legacyWebClient) {
        this.legacyWebClient = legacyWebClient;
    }

    @CircuitBreaker(name = "legacyService", fallbackMethod = "placeOrderFallback")
    @Retry(name = "legacyService")
    public LegacyOrderDto placeOrder(LegacyOrderDto request) {
        return legacyWebClient.post()
                .uri("/legacy/orders")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(LegacyOrderDto.class)
                .timeout(Duration.ofSeconds(3))
                .block();
    }

    private LegacyOrderDto placeOrderFallback(LegacyOrderDto request, Throwable ex) {
        LegacyOrderDto fallback = new LegacyOrderDto();
        fallback.setQty(null);
        fallback.setUnitPriceCents(null);
        fallback.setTotalAmt(null);
        fallback.setOrderStatus("PENDING_RETRY");
        return fallback;
    }
}