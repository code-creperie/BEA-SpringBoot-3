package com.example.bea.controller;

import com.example.bea.service.CommentService; // Import CommentService
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // For passing error messages in redirects

@Controller
public class CommentController {

    private final CommentService commentService; // Dependency on CommentService

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/books/{id}/comments")
    public String addComment(@PathVariable("id") Long bookId,
            @RequestParam String author,
            @RequestParam String commentText,
            RedirectAttributes redirectAttributes) { // Use RedirectAttributes
        try {
            commentService.addCommentToBook(bookId, author, commentText); // Delegate to service
        } catch (IllegalArgumentException e) { // Catch validation errors from service
            redirectAttributes.addFlashAttribute("commentError", e.getMessage());
            return "redirect:/books/" + bookId + "?error=commentValidation"; // Indicate an error
        } catch (Exception e) { // Catch other errors like if the book is not found for some reason
            redirectAttributes.addFlashAttribute("commentError", "Could not post comment. Please try again.");
            return "redirect:/books/" + bookId + "?error=general";
        }
        // Successful comment addition
        redirectAttributes.addFlashAttribute("commentSuccess", "Comment added successfully!");
        return "redirect:/books/" + bookId;
    }
}
