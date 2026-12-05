package com.shivam.order_services.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class RestClientConfig {
    @Bean
    public RestClient inventoryRestClient(@Value("${inventory.service.url}") String inventoryUrl) {
        return RestClient.builder()
                .baseUrl(inventoryUrl)
                .build();
    }
}
