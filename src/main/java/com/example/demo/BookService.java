package com.example.demo;

 
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.stereotype.Service;


@Service
public class BookService {

    private final List<Book> books = new ArrayList<>();
    private final AtomicLong idCounter = new AtomicLong(1);

    private final BookDao bookDao;

    public BookService(BookDao bookDao) {
        this.bookDao = bookDao;
    }

//GET
    public List<Book> getAllBooks() {
        List<Book> books = bookDao.getAllBook();
        return new ArrayList<>(books);
    }

//    SearchByBookTitle
public List<Book> searchByBookTitle(String title) {
    List<Book> books = bookDao.searchByBookTitle(title);
    return new ArrayList<>(books);
}

//POST
    public Book addBook(Book book) {
        bookDao.insertBook(book);
        return book;
    }

    // UPDATE
    public boolean update(int id, Book book) {
        return bookDao.update(id, book);
    }

    // DELETE
    public boolean deleteById(int id) {
        return bookDao.deleteById(id);
    }

}

