package com.example.library.model;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "books")
public class Book {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String author;
    private String isbn;
    private Integer stock = 0;
    private BigDecimal price = BigDecimal.ZERO;
    @ManyToOne
    private Tenant tenant;

    public Book() {}
    public Book(String title, String author, String isbn, Integer stock, BigDecimal price, Tenant tenant) {
        this.title = title; this.author = author; this.isbn = isbn; this.stock = stock; this.price = price; this.tenant = tenant;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getIsbn() { return isbn; }
    public Integer getStock() { return stock; }
    public java.math.BigDecimal getPrice() { return price; }
    public Tenant getTenant() { return tenant; }
    public void setStock(Integer stock) { this.stock = stock; }
    public void setPrice(java.math.BigDecimal price) { this.price = price; }
}
