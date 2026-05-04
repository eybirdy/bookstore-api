package com.example.bookstore_api.service;

import com.example.bookstore_api.dto.*;
import com.example.bookstore_api.entity.*;
import com.example.bookstore_api.repository.BookRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookService {

    private final BookRepository repo;

    public BookService(BookRepository repo) {
        this.repo = repo;
    }

    public Book addBook(BookRequest req) {
        if (repo.existsById(req.getIsbn())) {
            throw new RuntimeException("Book already exists");
        }

        return repo.save(map(req));
    }

    public Book updateBook(String isbn, BookRequest req) {
        Book book = repo.findById(isbn)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(req.getTitle());
        book.setYear(req.getYear());
        book.setPrice(req.getPrice());
        book.setGenre(req.getGenre());

        book.getAuthors().clear();

        for (AuthorRequest a : req.getAuthors()) {
            Author author = new Author();
            author.setName(a.getName());
            author.setBirthday(a.getBirthday());
            author.setBook(book);
            book.getAuthors().add(author);
        }

        return repo.save(book);
    }

    public List<Book> search(String title, String authorName) {
        return repo.searchBooks(title, authorName);
    }

    public void delete(String isbn) {
        if (!repo.existsById(isbn)) {
            throw new RuntimeException("Book not found");
        }
        repo.deleteById(isbn);
    }

    private Book map(BookRequest req) {
        Book book = new Book();
        book.setIsbn(req.getIsbn());
        book.setTitle(req.getTitle());
        book.setYear(req.getYear());
        book.setPrice(req.getPrice());
        book.setGenre(req.getGenre());

        for (AuthorRequest a : req.getAuthors()) {
            Author author = new Author();
            author.setName(a.getName());
            author.setBirthday(a.getBirthday());
            author.setBook(book);
            book.getAuthors().add(author);
        }

        return book;
    }
}