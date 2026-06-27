package com.example.demo;

import java.io.IOException;
import java.util.List;

public interface InvoiceGenerator {
    byte[] generate(User user, List<Book> books) throws IOException;
}
