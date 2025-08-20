package com.example.bea.service;

import com.example.bea.model.Comment;

public interface CommentService {
    Comment addCommentToBook(Long bookId, String author, String commentText);
}