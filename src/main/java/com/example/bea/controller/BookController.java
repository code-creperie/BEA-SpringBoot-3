package com.example.bea.controller;

import com.example.bea.model.Book;
import com.example.bea.service.BookService; // Import the service

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) { // Inject BookService
        this.bookService = bookService;
    }


    @GetMapping("/books")
    public String index(Model model) {
        model.addAttribute("title", "Library - Book Exchange Application (BEA)");
        model.addAttribute("subtitle", "A Shared Shelf of Stories and Ideas");
        model.addAttribute("books", bookService.findAllBooks());
        return "book/index";
    }

    @GetMapping("/books/{id}")
    public String show(@PathVariable Long id, Model model) {
        Book book = bookService.findBookById(id);
        model.addAttribute("title", book.getName() + " - Book #" + book.getId());
        model.addAttribute("subtitle", book.getName() + " - Book Information and Details");
        model.addAttribute("book", book);        
        return "book/show";
    }

    @GetMapping("/books/add")
    public String add(Model model) {
        model.addAttribute("title", "Add - Book Exchange Application");
        model.addAttribute("subtitle", "Add book ");
        return "book/add";
    }

    @PostMapping("/books/save")
    public String save(
            @RequestParam("name") String name,
            @RequestParam("description") String description,
            Model model) {
        try {
            bookService.saveBook(name, description);
        } catch (IllegalArgumentException e) {
            // Handle validation errors from the service
            model.addAttribute("error", e.getMessage());
            model.addAttribute("title", "Add - Book Exchange Application");
            model.addAttribute("subtitle", "Add a book");
            
            // Passing back the entered name and description to refill the form
            model.addAttribute("name", name);
            model.addAttribute("description", description);
            return "book/add"; // Return to the add form with error
                
        }
        return "redirect:/books"; // Redirect after successful save
    }
}





