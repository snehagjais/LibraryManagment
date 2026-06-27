package com.example.demo;

import jakarta.persistence.*;
import lombok.Data;



public class Book {

    private Long id;
    private String title;
    private String genre;
    private int publishedYear;
    private double price;


    // Default constructor
    public Book() {}

    // Parameterized constructor
    public Book(Long id, String title, String genre, int publishedYear, double price) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.publishedYear = publishedYear;
        this.price = price;

    }

    public Book(Long id, String title, String genre,double price) {
        this.id = id;
        this.title = title;
        this.genre = genre;
        this.price =price;
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getGenre() { return genre; }
    public void setGenre(String genre) { this.genre = genre; }

    public int getPublishedYear() { return publishedYear; }
    public void setPublishedYear(int publishedYear) { this.publishedYear = publishedYear; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    //public Author getAuthor() { return author; }
    //public void setAuthor(Author author) { this.author = author; }

  //  @Override
   // public String toString() {
    //    return "Book{id=" + id + ", title='" + title + "', author='" +
           //    (author != null ? author.getFullName() : "N/A") + "'}";
  //  }
}
