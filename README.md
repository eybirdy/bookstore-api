# Bookstore API (Spring Boot)

## Overview
RESTful API for managing books and authors.

## Tech Stack
- Java 17
- Spring Boot
- Spring Data JPA
- H2 Database
- Spring Security

## Features
- Add book
- Update book
- Search by title / author
- Delete book (ADMIN only)

## Authentication
Basic Auth:

| Role  | Username | Password  |
|-------|----------|-----------|
| USER  | user     | password  |
| ADMIN | admin    | admin123  |

## Run
mvn spring-boot:run

## API Endpoints

### Add Book
POST /api/books

### Search Book
GET /api/books/search?title=...

### Update Book
PUT /api/books/{isbn}

### Delete Book (ADMIN)
DELETE /api/books/{isbn}

## Sample Request
{
  "isbn": "123",
  "title": "Test Book",
  "authors": [
    {
      "name": "Author A",
      "birthday": "1990-01-01"
    }
  ],
  "year": 2024,
  "price": 10.5,
  "genre": "Tech"
}

## Notes
- Uses H2 in-memory database
- DELETE endpoint restricted to ADMIN role
- Search is exact match
