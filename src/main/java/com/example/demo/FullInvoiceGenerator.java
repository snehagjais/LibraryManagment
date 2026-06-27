package com.example.demo;

import com.itextpdf.io.font.constants.StandardFonts;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.font.PdfFont;
import com.itextpdf.kernel.font.PdfFontFactory;
import com.itextpdf.kernel.geom.PageSize;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.element.*;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.UUID;

@Component("fullInvoiceGenerator")
public class FullInvoiceGenerator implements InvoiceGenerator {

    private static final DeviceRgb PRIMARY_COLOR = new DeviceRgb(37, 99, 235);
    private static final DeviceRgb HEADER_BG     = new DeviceRgb(30, 64, 175);
    private static final DeviceRgb ALT_ROW_COLOR = new DeviceRgb(239, 246, 255);
    private static final DeviceRgb BORDER_COLOR   = new DeviceRgb(203, 213, 225);
    private static final DeviceRgb TOTAL_BG       = new DeviceRgb(30, 64, 175);
    private static final DeviceRgb TEXT_MUTED     = new DeviceRgb(100, 116, 139);

    @Override
    public byte[] generate(User user, List<Book> books) throws IOException {

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        PdfWriter writer           = new PdfWriter(baos);
        PdfDocument pdfDoc         = new PdfDocument(writer);
        Document document          = new Document(pdfDoc, PageSize.A4);
        document.setMargins(40, 50, 40, 50);

        PdfFont bold    = PdfFontFactory.createFont(StandardFonts.HELVETICA_BOLD);
        PdfFont regular = PdfFontFactory.createFont(StandardFonts.HELVETICA);

        String invoiceNumber = "INV-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();

        addHeader(document, bold, regular, invoiceNumber);
        addUserDetails(document, bold, regular, user, invoiceNumber);
        addDivider(document);
        addBooksTable(document, bold, regular, books);
        addTotals(document, bold, regular, books);
        addFooter(document, regular);

        document.close();
        return baos.toByteArray();
    }

    private void addHeader(Document doc, PdfFont bold, PdfFont regular, String invoiceNumber) {
        Table header = new Table(UnitValue.createPercentArray(new float[]{50, 50}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBackgroundColor(HEADER_BG)
                .setBorder(Border.NO_BORDER);

        Cell left = new Cell()
                .add(new Paragraph("📚  BookStore")
                        .setFont(bold).setFontSize(22).setFontColor(ColorConstants.WHITE))
                .add(new Paragraph("Your trusted book shop")
                        .setFont(regular).setFontSize(9).setFontColor(new DeviceRgb(147, 197, 253)))
                .setBorder(Border.NO_BORDER).setPadding(20);
        header.addCell(left);

        Cell right = new Cell()
                .add(new Paragraph("INVOICE")
                        .setFont(bold).setFontSize(28).setFontColor(ColorConstants.WHITE)
                        .setTextAlignment(TextAlignment.RIGHT))
                .add(new Paragraph(invoiceNumber)
                        .setFont(regular).setFontSize(10).setFontColor(new DeviceRgb(147, 197, 253))
                        .setTextAlignment(TextAlignment.RIGHT))
                .setBorder(Border.NO_BORDER).setPadding(20);
        header.addCell(right);

        doc.add(header);
        doc.add(new Paragraph("\n").setFontSize(4));
    }

    private void addUserDetails(Document doc, PdfFont bold, PdfFont regular, User user, String invoiceNumber) {
        Table meta = new Table(UnitValue.createPercentArray(new float[]{50, 50}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBorder(Border.NO_BORDER);

        // Left - Bill To
        Cell billCell = new Cell().setBorder(Border.NO_BORDER).setPaddingRight(20);
        billCell.add(new Paragraph("BILL TO")
                .setFont(bold).setFontSize(9).setFontColor(TEXT_MUTED).setMarginBottom(4));
        billCell.add(new Paragraph(user.getName())
                .setFont(bold).setFontSize(13).setFontColor(PRIMARY_COLOR).setMarginBottom(2));
        billCell.add(new Paragraph(user.getEmail())
                .setFont(regular).setFontSize(10).setFontColor(TEXT_MUTED).setMarginBottom(2));
//        billCell.add(new Paragraph(user.getPhone())
//                .setFont(regular).setFontSize(10).setFontColor(TEXT_MUTED).setMarginBottom(2));
//        billCell.add(new Paragraph(user.getAddress())
//              .setFont(regular).setFontSize(10).setFontColor(TEXT_MUTED));
        meta.addCell(billCell);

        // Right - Invoice details
        String invoiceDate = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));
        String dueDate     = LocalDateTime.now().plusDays(7).format(DateTimeFormatter.ofPattern("dd MMM yyyy"));

        Cell infoCell = new Cell()
                .setBackgroundColor(ALT_ROW_COLOR)
                .setBorder(new SolidBorder(BORDER_COLOR, 1))
                .setPadding(14);
        infoCell.add(metaRow("Invoice No  :", invoiceNumber, bold, regular));
        infoCell.add(metaRow("Invoice Date:", invoiceDate, bold, regular));
        infoCell.add(metaRow("Due Date    :", dueDate, bold, regular));
        infoCell.add(metaRow("Status      :", "PAID", bold, regular));
        meta.addCell(infoCell);

        doc.add(meta);
        doc.add(new Paragraph("\n").setFontSize(6));
    }

    private Paragraph metaRow(String label, String value, PdfFont bold, PdfFont regular) {
        return new Paragraph()
                .add(new Text(label + "  ").setFont(bold).setFontSize(9).setFontColor(TEXT_MUTED))
                .add(new Text(value).setFont(regular).setFontSize(9).setFontColor(ColorConstants.BLACK))
                .setMarginBottom(4);
    }

    private void addDivider(Document doc) {
        doc.add(new LineSeparator(new com.itextpdf.kernel.pdf.canvas.draw.SolidLine(1f))
                .setStrokeColor(BORDER_COLOR).setMarginBottom(10));
    }

    private void addBooksTable(Document doc, PdfFont bold, PdfFont regular, List<Book> books) {
        doc.add(new Paragraph("Order Summary")
                .setFont(bold).setFontSize(12).setFontColor(PRIMARY_COLOR).setMarginBottom(8));

        float[] colWidths = {30, 220, 150, 80};
        Table table = new Table(colWidths)
                .setWidth(UnitValue.createPercentValue(100))
                .setBorder(new SolidBorder(BORDER_COLOR, 1));

        for (String h : new String[]{"#", "Book Title", "Author", "Price"}) {
            table.addHeaderCell(new Cell()
                    .setBackgroundColor(PRIMARY_COLOR)
                    .add(new Paragraph(h).setFont(bold).setFontSize(10)
                            .setFontColor(ColorConstants.WHITE).setTextAlignment(TextAlignment.CENTER))
                    .setPadding(8).setBorder(Border.NO_BORDER));
        }

        for (int i = 0; i < books.size(); i++) {
            Book book = books.get(i);
            DeviceRgb bg = new DeviceRgb(255, 99, 71);
            table.addCell(tableCell(String.valueOf(i + 1), regular, 9, bg, TextAlignment.CENTER));
            table.addCell(tableCell(book.getTitle(), bold, 10, bg, TextAlignment.LEFT));
            table.addCell(tableCell("", regular, 9, bg, TextAlignment.LEFT));
            table.addCell(tableCell("₹ " + book.getPrice(), bold, 10, bg, TextAlignment.RIGHT));
        }

        doc.add(table);
        doc.add(new Paragraph("\n").setFontSize(4));
    }

    private Cell tableCell(String text, PdfFont font, float size, DeviceRgb bg, TextAlignment align) {
        return new Cell()
                .setBackgroundColor(bg)
                .add(new Paragraph(text).setFont(font).setFontSize(size).setTextAlignment(align))
                .setPaddingTop(8).setPaddingBottom(8).setPaddingLeft(8).setPaddingRight(8)
                .setBorderLeft(Border.NO_BORDER).setBorderRight(Border.NO_BORDER)
                .setBorderTop(new SolidBorder(BORDER_COLOR, 0.5f))
                .setBorderBottom(Border.NO_BORDER);
    }

    private void addTotals(Document doc, PdfFont bold, PdfFont regular, List<Book> books) {
        BigDecimal subtotal = books.stream()
                .map(b -> BigDecimal.valueOf(b.getPrice()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        BigDecimal tax   = subtotal.multiply(new BigDecimal("0.18")).setScale(2, RoundingMode.HALF_UP);
        BigDecimal total = subtotal.add(tax);

        Table totals = new Table(UnitValue.createPercentArray(new float[]{60, 40}))
                .setWidth(UnitValue.createPercentValue(100))
                .setBorder(Border.NO_BORDER);

        addTotalRow(totals, "Subtotal", "₹ " + subtotal.setScale(2, RoundingMode.HALF_UP), regular);
        addTotalRow(totals, "GST (18%)", "₹ " + tax, regular);

        totals.addCell(new Cell().setBackgroundColor(TOTAL_BG)
                .add(new Paragraph("TOTAL AMOUNT").setFont(bold).setFontSize(11).setFontColor(ColorConstants.WHITE))
                .setPadding(10).setBorder(Border.NO_BORDER));
        totals.addCell(new Cell().setBackgroundColor(TOTAL_BG)
                .add(new Paragraph("₹ " + total.setScale(2, RoundingMode.HALF_UP))
                        .setFont(bold).setFontSize(13).setFontColor(ColorConstants.WHITE)
                        .setTextAlignment(TextAlignment.RIGHT))
                .setPadding(10).setBorder(Border.NO_BORDER));

        doc.add(totals);
        doc.add(new Paragraph("\n").setFontSize(8));
    }

    private void addTotalRow(Table table, String label, String value, PdfFont regular) {
        table.addCell(new Cell()
                .add(new Paragraph(label).setFont(regular).setFontSize(10).setFontColor(TEXT_MUTED))
                .setPadding(6).setBorder(Border.NO_BORDER)
                .setBorderBottom(new SolidBorder(BORDER_COLOR, 0.5f)));
        table.addCell(new Cell()
                .add(new Paragraph(value).setFont(regular).setFontSize(10).setTextAlignment(TextAlignment.RIGHT))
                .setPadding(6).setBorder(Border.NO_BORDER)
                .setBorderBottom(new SolidBorder(BORDER_COLOR, 0.5f)));
    }

    private void addFooter(Document doc, PdfFont regular) {
        doc.add(new LineSeparator(new com.itextpdf.kernel.pdf.canvas.draw.SolidLine(1f))
                .setStrokeColor(BORDER_COLOR).setMarginBottom(6));
        doc.add(new Paragraph("Thank you for shopping with BookStore! 📚")
                .setFont(regular).setFontSize(10).setFontColor(TEXT_MUTED)
                .setTextAlignment(TextAlignment.CENTER));
        doc.add(new Paragraph("support@bookstore.com  |  +91-9999999999")
                .setFont(regular).setFontSize(8).setFontColor(TEXT_MUTED)
                .setTextAlignment(TextAlignment.CENTER));
    }
}
