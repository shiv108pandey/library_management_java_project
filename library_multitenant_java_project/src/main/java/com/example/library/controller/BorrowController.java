package com.example.library.controller;

import com.example.library.model.BorrowRecord;
import com.example.library.model.Book;
import com.example.library.model.User;
import com.example.library.repo.BorrowRecordRepository;
import com.example.library.repo.BookRepository;
import com.example.library.repo.UserRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/borrow")
public class BorrowController {
    private final BorrowRecordRepository borrowRepo;
    private final BookRepository bookRepo;
    private final UserRepository userRepo;
    public BorrowController(BorrowRecordRepository borrowRepo, BookRepository bookRepo, UserRepository userRepo) {
        this.borrowRepo = borrowRepo; this.bookRepo = bookRepo; this.userRepo = userRepo;
    }

    @PostMapping("/checkout")
    public BorrowRecord checkout(@RequestBody CheckoutDto dto) {
        Optional<Book> b = bookRepo.findById(dto.bookId);
        Optional<User> u = userRepo.findById(dto.userId);
        Book book = b.orElseThrow();
        User user = u.orElseThrow();
        book.setStock(book.getStock() - 1);
        bookRepo.save(book);
        BorrowRecord br = new BorrowRecord(book, user, LocalDate.now(), LocalDate.now().plusDays(dto.days));
        return borrowRepo.save(br);
    }

    @PostMapping("/return")
    public BorrowRecord returnBook(@RequestBody ReturnDto dto) {
        Optional<BorrowRecord> r = borrowRepo.findById(dto.recordId);
        BorrowRecord rec = r.orElseThrow();
        rec.setReturnedAt(LocalDate.now());
        bookRepo.findById(rec.getBook().getId()).ifPresent(b -> { b.setStock(b.getStock()+1); bookRepo.save(b); });
        return borrowRepo.save(rec);
    }

    @GetMapping("/user/{userId}")
    public List<BorrowRecord> byUser(@PathVariable Long userId) { return borrowRepo.findByUserId(userId); }

    static class CheckoutDto { public Long bookId; public Long userId; public int days = 14; }
    static class ReturnDto { public Long recordId; }
}
