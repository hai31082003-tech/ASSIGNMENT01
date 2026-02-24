package com.ecommerce.services;

import com.ecommerce.Services.PaymentStrategy;

import java.text.NumberFormat;
import java.util.Locale;

public class CreditCardPayment implements PaymentStrategy {

    private final String cardHolderName;
    private final String maskedCardNumber;

    public CreditCardPayment(String cardHolderName, String cardNumber) {
        this.cardHolderName = cardHolderName;
        this.maskedCardNumber = maskCardNumber(cardNumber);
    }

    @Override
    public void pay(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Payment amount must be greater than 0");
        }

        String formattedAmount = NumberFormat
                .getCurrencyInstance(Locale.US)
                .format(amount);

        System.out.println(
                "Paid " + formattedAmount +
                        " using Credit Card [" + maskedCardNumber + "]" +
                        " - Card Holder: " + cardHolderName
        );
    }

    private String maskCardNumber(String cardNumber) {
        if (cardNumber.length() < 4) {
            return "****";
        }
        return "**** **** **** " + cardNumber.substring(cardNumber.length() - 4);
    }
}