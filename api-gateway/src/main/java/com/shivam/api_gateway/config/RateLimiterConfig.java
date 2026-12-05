package com.shivam.api_gateway.config;

import org.jspecify.annotations.Nullable;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import reactor.core.publisher.Mono;

import java.net.InetSocketAddress;
import java.util.Optional;

@Configuration
public class RateLimiterConfig {
    @Bean
    @Primary
    public KeyResolver userKeyResolver() {
        return exchange -> {
            String userId = exchange.getRequest().getHeaders().getFirst("X-User-Id");
            if (userId != null && !userId.isBlank()) {
                return Mono.just("user:" + userId);
            }
            return Mono.just("ip:" + extractClientIp(exchange.getRequest().getRemoteAddress()));
        };
    }

    @Bean
    public KeyResolver ipKeyResolver() {
        return exchange -> Mono.just("ip:" + extractClientIp(exchange.getRequest().getRemoteAddress()));
    }

    private String extractClientIp(@Nullable InetSocketAddress remoteAddress) {
        return Optional.ofNullable(remoteAddress)
                .map(addr -> addr
                        .getAddress()
                        .getHostAddress())
                .orElse("unknown");
    }
}
