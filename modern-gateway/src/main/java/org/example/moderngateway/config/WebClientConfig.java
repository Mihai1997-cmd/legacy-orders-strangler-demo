package org.example.moderngateway.config;


import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    private final String oldAppUrl;

    public WebClientConfig(@Value("${legacy.service.baseUrl}") String oldAppUrl) {
        this.oldAppUrl = oldAppUrl;
    }
    @Bean
    public WebClient legacyWebClient() {
        return WebClient.builder()
                .baseUrl(oldAppUrl)
                .build();
    }
}
