package com.example.orderservice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class PaymentClient {

    private final RestClient restClient;

    public PaymentClient(
            RestClient.Builder restClientBuilder,
            @Value("${payment.service.url}") String paymentServiceUrl) {

        this.restClient = restClientBuilder
                .baseUrl(paymentServiceUrl)
                .build();
    }

    // =========================================================
    // NORMAL PAYMENT
    // =========================================================

    public String getPayment(Long paymentId) {

        return restClient
                .get()
                .uri("/api/payments/{paymentId}", paymentId)
                .retrieve()
                .body(String.class);
    }

    // =========================================================
    // SLOW PAYMENT
    // =========================================================

    public String getSlowPayment(int seconds) {

        return restClient
                .get()
                .uri("/api/payments/slow/{seconds}", seconds)
                .retrieve()
                .body(String.class);
    }
}