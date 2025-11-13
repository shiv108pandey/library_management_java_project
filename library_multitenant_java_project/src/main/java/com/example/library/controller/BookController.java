package com.example.library.controller;

import com.example.library.model.Book;
import com.example.library.model.Tenant;
import com.example.library.repo.BookRepository;
import com.example.library.repo.TenantRepository;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {
    private final BookRepository bookRepo;
    private final TenantRepository tenantRepo;
    public BookController(BookRepository bookRepo, TenantRepository tenantRepo) { this.bookRepo = bookRepo; this.tenantRepo = tenantRepo; }

    @GetMapping
    public List<Book> list(@RequestParam(required = false) Long tenantId) {
        if (tenantId == null) return bookRepo.findAll();
        return bookRepo.findByTenantId(tenantId);
    }

    @PostMapping
    public Book create(@RequestBody BookDto dto) {
        Optional<Tenant> t = tenantRepo.findById(dto.tenantId);
        Tenant tenant = t.orElseThrow();
        Book b = new Book(dto.title, dto.author, dto.isbn, dto.stock, new BigDecimal(dto.price), tenant);
        return bookRepo.save(b);
    }

    static class BookDto { public String title; public String author; public String isbn; public Integer stock; public String price; public Long tenantId; }
}
