package com.learning.blogapi.service;

import com.learning.blogapi.dto.CommentRequest;
import com.learning.blogapi.entity.Comment;

import java.util.List;

public interface CommentService {
    Comment addComment(Long blogId, String authorEmail, CommentRequest commentRequest);

    Comment updateComment(Long commentId, String authorEmail, CommentRequest commentRequest);

    void deleteComment(Long commentId, String email);

    List<Comment> getCommentsByBlog(Long blogId);
}
