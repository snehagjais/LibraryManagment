package com.example.demo;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RestController
@RequestMapping("/api/invoice")
@RequiredArgsConstructor
public class InvoiceController {

    private final InvoiceService invoiceService;

    /**
     * POST /api/invoice/generate
     * Body: { "userId": 1, "bookIds": [1, 2, 3] }
     * Returns a downloadable PDF invoice.
     */
    @PostMapping("/generate")
    public ResponseEntity<byte[]> generateInvoice(@Valid @RequestBody InvoiceRequest request, @RequestParam(value = "type", defaultValue = "full") String type) throws IOException {

        byte[] pdf = invoiceService.generateInvoice(request,type);

        String fileName = "invoice_" +
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")) + ".pdf";

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_PDF);
        headers.setContentDispositionFormData("attachment", fileName);
        headers.setContentLength(pdf.length);

        return ResponseEntity.ok()
                .headers(headers)
                .body(pdf);
    }
}
