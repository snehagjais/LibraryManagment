package com.example.demo;

public class UPIPayment extends Payment{
    private String upiId;

    public UPIPayment(double amount, String upiId) {
        super(amount);
        this.upiId = upiId;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing UPI payment of ₹" + amount);
        sendOTP();
        System.out.println("Payment sent to " + upiId);
    }

    private void sendOTP() {
        System.out.println("  → OTP sent to registered mobile...");
    }
}
