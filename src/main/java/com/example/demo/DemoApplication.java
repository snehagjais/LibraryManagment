package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);

      /*  int[] arr={1,2,3,4,5};

        CreditCardPayment[] cc ={new CreditCardPayment(800,"5695555768797")};
        CashPayment[] cp ={new CashPayment(100,200)};
        UPIPayment[] upi ={new UPIPayment(800,"alb@ybl")};
        Payment[] ch ={new UPIPayment(100,"cab@ybl")};
*/

        Payment[] payments = {
                new CreditCardPayment(1500.00, "4111111111111234"),
                new UPIPayment(800.00, "user@upi"),
                new CashPayment(200.00, 500.00)
        };

        for (Payment p : payments) {
            p.processPayment();          // calls the right version automatically
            System.out.println(p.getReceipt());  // shared method, same for all
            System.out.println();
        }
    }
}
