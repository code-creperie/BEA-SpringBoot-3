package com.example.bea.service;

import com.example.bea.model.Book;
import java.util.List;

public interface BookService {
    Book saveBook(String name, String description); // Returns view name or redirect string
    Book findBookById(Long id);
    List<Book> findAllBooks();
}