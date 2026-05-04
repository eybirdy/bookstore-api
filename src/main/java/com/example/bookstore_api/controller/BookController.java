package com.example.bookstore_api.controller;

import com.example.bookstore_api.dto.BookRequest;
import com.example.bookstore_api.entity.Book;
import com.example.bookstore_api.service.BookService;
import org.springframework.http.*;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService service;

    public BookController(BookService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Book> add(@RequestBody BookRequest req) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.addBook(req));
    }

    @PutMapping("/{isbn}")
    public ResponseEntity<Book> update(@PathVariable String isbn, @RequestBody BookRequest req) {
        return ResponseEntity.ok(service.updateBook(isbn, req));
    }

    @GetMapping("/search")
    public ResponseEntity<List<Book>> search(
            @RequestParam(required = false) String title,
            @RequestParam(required = false) String authorName) {

        return ResponseEntity.ok(service.search(title, authorName));
    }

    @DeleteMapping("/{isbn}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable String isbn) {
        service.delete(isbn);
        return ResponseEntity.noContent().build();
    }
}