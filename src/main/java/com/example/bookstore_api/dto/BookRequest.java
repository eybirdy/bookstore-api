package com.example.bookstore_api.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BookRequest {
    private String isbn;
    private String title;
    private List<AuthorRequest> authors;
    private Integer year;
    private Double price;
    private String genre;
}