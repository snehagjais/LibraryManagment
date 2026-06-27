package com.example.demo;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final UserDAO userDAO;
    private final BookDao bookDao;
    private final FullInvoiceGenerator fullInvoiceGenerator;
    private final SimpleInvoiceGenerator simpleInvoiceGenerator;
    private final FareCalculation fareCalculation;
    private UPIPayment upiPayment;
    /**
     * type = "full"   → Full invoice with user details + order summary
     * type = "simple" → Simple invoice with only invoice no. + order summary
     */
    public byte[] generateInvoice(InvoiceRequest request, String type) throws IOException {

        // Fetch books (common for both)
        List<Book> books = bookDao.getListOfBooksById(request.getBookIds());
        if (books.isEmpty()) {
            throw new RuntimeException("No books found for the provided IDs.");
        }

        // Fetch user (only needed for full invoice)
        User user = null;
        if ("full".equalsIgnoreCase(type)) {
            user = userDAO.getUserById(request.getUserId());
        }

        //step 1- fare calculation -> books -> price
        double price =fareCalculation.calculateFare(books);
        // payment
        upiPayment = new UPIPayment(price,"alb@yml");
         upiPayment.processPayment();
        // invoice

        //strategy based design pattern
        // Pick implementation based on type
        if ("simple".equalsIgnoreCase(type)) {
            return simpleInvoiceGenerator.generate(null, books);
        } else {
            return fullInvoiceGenerator.generate(user, books);
        }
    }
}