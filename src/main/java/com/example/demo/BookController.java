package com.example.demo;

import com.example.demo.Book;
import com.example.demo.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST Controller exposing two endpoints:
 *
 *  GET  /api/books   → returns all books with their author details
 *  POST /api/books   → adds a new book with author information
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // ---------------------------------------------------------------
    // Endpoint 1: GET /api/books
    // Returns all books along with author details → 200 OK
    // ---------------------------------------------------------------
    @GetMapping
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> books = bookService.getAllBooks();
        return ResponseEntity.ok(books);
    }

     // Searching searchByBookTitle -------------------------------------------------------------
     @RequestMapping("/search/{title}")
        public ResponseEntity<List<Book>> searchByBookTitle(@PathVariable String title) {
            List<Book> books = bookService.searchByBookTitle(title);
            return ResponseEntity.ok(books);
        }

    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book savedBook = bookService.addBook(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }
    // ✅ PUT - Update Book
    @PutMapping("/update/{id}")

    public ResponseEntity<?> update(@PathVariable Integer id, @RequestBody  Book book) {
        boolean updated = bookService.update(id, book);
        if (!updated)
            return ResponseEntity.status(404).body("Book not found with id: " + id);
        return ResponseEntity.ok("Book updated successfully!");
    }

    // ✅ DELETE - Delete Book
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteBook(@PathVariable int id) {
        boolean deleted = bookService.deleteById(id);
        if (!deleted)
            return ResponseEntity.status(404).body("Book not found with id: " + id);
        return ResponseEntity.ok("Book deleted successfully!");
    }
}
