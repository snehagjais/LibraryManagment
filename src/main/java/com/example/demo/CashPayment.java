package com.example.demo;

public class CashPayment extends Payment{
    private double cashTendered;

    public CashPayment(double amount, double cashTendered) {
        super(amount);
        this.cashTendered = cashTendered;
    }

    @Override
    public void processPayment() {
        System.out.println("Processing cash payment of ₹" + amount);
        System.out.println("  → Change returned: ₹" + calculateChange());
    }

    private double calculateChange() {
        return cashTendered - amount;
    }
}
