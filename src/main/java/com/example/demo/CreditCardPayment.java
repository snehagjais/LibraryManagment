package com.example.demo;

public class CreditCardPayment extends Payment{
    private String cardNumber;

    public CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing credit card payment of ₹" + amount);
        validateCard();
        System.out.println("Card ending in " + cardNumber.substring(cardNumber.length() - 4) + " charged.");
    }

    private void validateCard() {
        System.out.println("  → Validating card with bank...");
    }
}
