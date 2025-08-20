package com.example.bea.service.impl;

import com.example.bea.model.Book;
import com.example.bea.model.BookRepository;
import com.example.bea.model.Comment;
import com.example.bea.model.CommentRepository;
import com.example.bea.service.CommentService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional; // Recommended for data consistency

@Service
public class CommentServiceImpl implements CommentService {

    private final BookRepository bookRepository;
    private final CommentRepository commentRepository;

    public CommentServiceImpl(BookRepository bookRepository, CommentRepository commentRepository) {
        this.bookRepository = bookRepository;
        this.commentRepository = commentRepository;
    }

    @Override
    @Transactional
    public Comment addCommentToBook(Long bookId, String author, String commentText) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new IllegalArgumentException(
                        "Book not found with id: " + bookId + ". Cannot add comment."));
        if (author.trim().isEmpty() || commentText.trim().isEmpty())
            throw new IllegalArgumentException("Book name and description cannot be empty.");
        Comment newComment = new Comment(author, commentText);
        newComment.setBook(book);
        return commentRepository.save(newComment);
    }
}
