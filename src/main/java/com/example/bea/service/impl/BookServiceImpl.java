package com.example.bea.service.impl;
import java.util.List;

import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.bea.model.Book;
import com.example.bea.model.BookRepository;
import com.example.bea.service.BookService;

@Service
public class BookServiceImpl implements BookService {
    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository, MessageSource messageSource) {
        this.bookRepository = bookRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Book findBookById(Long id) { return bookRepository.findById(id).orElse(null); }

    @Override
    @Transactional(readOnly = true)
    public List<Book> findAllBooks() { return bookRepository.findAll(); }

    @Override
    @Transactional // Default transaction (read-write)
    public Book saveBook(String name, String description) {
        if (name.trim().isEmpty() || description.trim().isEmpty())  throw new IllegalArgumentException("Book name and description cannot be empty.");
        Book newBook = new Book(name, description);
        return bookRepository.save(newBook);
    }
}