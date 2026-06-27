package com.example.demo;

import java.util.List;

public class FareCalculation {

    public double calculateFare(List<Book> books) {
        double price=0.0;
        for (Book book : books) {
            price=price+book.getPrice();
        }

        // fare calculation logic
        return price;
    }
}
