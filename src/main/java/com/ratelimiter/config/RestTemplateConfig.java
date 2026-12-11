package com.ratelimiter.config;

import java.time.Duration;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.web.client.RestTemplate;

@Configuration
public class RestTemplateConfig {

    
    @Bean
    public RestTemplate restTemplate(
            @Value("${backend.service.connect-timeout-ms:2000}")
            int connectTimeoutMs,

            @Value("${backend.service.read-timeout-ms:3000}")
            int readTimeoutMs) {

        SimpleClientHttpRequestFactory requestFactory =
                new SimpleClientHttpRequestFactory();

        // Configure the connection timeout
        requestFactory.setConnectTimeout(
                Duration.ofMillis(connectTimeoutMs)
        );

        // Configure the response-read timeout
        requestFactory.setReadTimeout(
                Duration.ofMillis(readTimeoutMs)
        );

        // Create RestTemplate with the configured timeouts
        return new RestTemplate(requestFactory);
    }
}