package com.ecommerce.Services;

public interface PaymentService {
    void processPayment(double amount, PaymentStrategy strategy);
}
