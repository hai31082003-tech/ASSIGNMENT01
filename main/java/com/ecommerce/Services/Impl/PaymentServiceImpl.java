package com.ecommerce.Services.Impl;

import com.ecommerce.Services.PaymentService;
import com.ecommerce.Services.PaymentStrategy;

public class PaymentServiceImpl implements PaymentService {
    @Override
    public void processPayment(double amount, PaymentStrategy strategy) {
        strategy.pay(amount);
    }
}
