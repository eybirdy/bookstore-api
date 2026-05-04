package com.example.bookstore_api.repository;

import com.example.bookstore_api.entity.Book;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, String> {

    @Query("""
        SELECT DISTINCT b FROM Book b
        JOIN b.authors a
        WHERE (:title IS NULL OR b.title = :title)
        AND (:authorName IS NULL OR a.name = :authorName)
    """)
    List<Book> searchBooks(
            @Param("title") String title,
            @Param("authorName") String authorName
    );
}