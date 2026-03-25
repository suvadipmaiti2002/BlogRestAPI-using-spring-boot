package com.learning.blogapi.controller;

import com.learning.blogapi.dto.ApiResponse;
import com.learning.blogapi.dto.CommentRequest;
import com.learning.blogapi.dto.CommentResponse;
import com.learning.blogapi.entity.Comment;
import com.learning.blogapi.mapper.CommentMapper;
import com.learning.blogapi.service.CommentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
public class CommentController {
    private final CommentService commentService;

    public CommentController(CommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/blogs/{blogId}")
    public ResponseEntity<ApiResponse<CommentResponse>> addComment(
            @PathVariable Long blogId,
            @RequestBody CommentRequest request,
            Authentication authentication){
        String authorEmail=authentication.getName();
        Comment comment=commentService.addComment(blogId,authorEmail,request);
        return ResponseEntity.status(201).body(new ApiResponse<>(201,"comment added", CommentMapper.toCommentResponse(comment)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CommentResponse>> updateComment(
            @PathVariable Long id,
            @RequestBody CommentRequest request,
            Authentication authentication) {

        String authorEmail = authentication.getName();

        Comment comment = commentService.updateComment(id, authorEmail, request);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Comment updated",
                        CommentMapper.toCommentResponse(comment))
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteComment(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        commentService.deleteComment(id, email);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Comment deleted", null)
        );
    }

    @GetMapping("/blogs/{blogId}")
    public ResponseEntity<ApiResponse<List<CommentResponse>>> getAllCommentsByBlogId(@PathVariable long blogId){
        List<Comment>comments=commentService.getCommentsByBlog(blogId);
        List<CommentResponse>responses=comments
                .stream()
                .map((comment)->CommentMapper.toCommentResponse(comment))
                .toList();

        return ResponseEntity.ok(new ApiResponse<>(200,"Comment fetched",responses));

    }
}
