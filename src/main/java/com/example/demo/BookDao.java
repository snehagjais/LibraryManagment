package com.example.demo;

import org.springframework.stereotype.Repository;

import java.sql.*;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


@Repository
public class BookDao {


    // ✅ Get ALL Books
    public List<Book> getAllBook() {
        List<Book> list = new ArrayList<>();
        String sql = "SELECT * FROM book";

        try (
                Connection conn = DBConnection.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs   = stmt.executeQuery(sql)
        ) {
            while (rs.next()) {
                list.add(new Book(
                        (long) rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getInt("publishedYear"),
                        rs.getDouble("price")
                ));
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return list;
    }

    // In BookDao.java — add this method
// (skip this if BookDao already extends JpaRepository — you have findAll() for free)
    public List<Book> getAllBooks() {
        Map<Long, Book> bookStore = new HashMap<>();
        return new ArrayList<>(bookStore.values()); // adjust to your actual storage
    }

//    SearchByBookTitle
public List<Book> searchByBookTitle(String title) {
    List<Book> list = new ArrayList<>();
    String sql = "SELECT * FROM book where title like ?";

    try (
            Connection conn = DBConnection.getConnection();
    ) {
        PreparedStatement stmt = conn.prepareStatement(sql);
        stmt.setString(1, "%" + title + "%");

        ResultSet rs   = stmt.executeQuery();
        while (rs.next()) {
            list.add(new Book(
                    (long) rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("genre"),
                    rs.getInt("publishedYear"),
                    rs.getDouble("price")
            ));
        }
    } catch (SQLException e) {
        System.err.println("Error: " + e.getMessage());
    }
    return list;
}


   // Create Book
    public void insertBook(Book book) {
        String sql = "INSERT INTO book (title, genre, publishedYear) VALUES (?, ?,?)";

        try (
                Connection conn = DBConnection.getConnection();
        ) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, book.getTitle());
            stmt.setString(2, book.getGenre());
            stmt.setInt(3, book.getPublishedYear());

            stmt.executeUpdate();
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    // Get Book by Id
    public Book getBookById(Long id) {
        String sql = "SELECT * FROM book where id=?";

        Book bookData = null;
        try (
                Connection conn = DBConnection.getConnection();
        ) {
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id.intValue());
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                bookData = new Book(
                        (long) rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("genre"),
                        rs.getDouble("price")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error: " + e.getMessage());
        }
        return bookData;
    }

    public List<Book> getListOfBooksById(List<Long> ids) {
       List<Book> books = new ArrayList<>();
        for (Long id : ids) {
            Book bookData = getBookById(id);
            books.add(bookData);
        }
        return  books;
    }


    // ==========================================
    // ✅ UPDATE — Update book by ID
    // ==========================================
    public boolean update(int id, Book book) {
        String sql = "UPDATE book SET title = ?, Genre = ?, publishedYear =? WHERE id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setString(1, book.getGenre());
            stmt.setString(2, book.getTitle());
            stmt.setInt(3, book.getPublishedYear());
            stmt.setInt(4, id);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;   // true = updated, false = not found

        } catch (SQLException e) {
            System.err.println("Update Error: " + e.getMessage());
        }
        return false;
    }

    // ==========================================
    // ✅ DELETE — Delete book by ID
    // ==========================================
    public boolean deleteById(int id) {
        String sql = "DELETE FROM book WHERE id = ?";

        try (
                Connection conn = DBConnection.getConnection();
                PreparedStatement stmt = conn.prepareStatement(sql)
        ) {
            stmt.setInt(1, id);

            int rowsAffected = stmt.executeUpdate();
            return rowsAffected > 0;   // true = deleted, false = not found

        } catch (SQLException e) {
            System.err.println("Delete Error: " + e.getMessage());
        }
        return false;

    }

}


