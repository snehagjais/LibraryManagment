package com.example.demo;

public abstract class Payment {
    // Abstract class — defines the contract
        protected double amount;

        public Payment(double amount) {
            this.amount = amount;
        }

        // Abstract method — every child MUST implement this
        public abstract void processPayment();

        // Concrete method — shared by all children as-is
        public String getReceipt() {
            return "Receipt: Payment of ₹" + amount + " processed.";
        }
    }
