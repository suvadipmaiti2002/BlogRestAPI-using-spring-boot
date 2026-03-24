package com.learning.blogapi.controller;

import com.learning.blogapi.dto.ApiResponse;
import com.learning.blogapi.dto.BlogRequest;
import com.learning.blogapi.entity.Blog;
import com.learning.blogapi.service.BlogService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/blogs")
@RequiredArgsConstructor
public class BlogController {
    private final BlogService blogService;

    @PostMapping
    public ResponseEntity<ApiResponse<Blog>> createBlog(
            @RequestBody BlogRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        Blog blog = blogService.createBlog(request, email);

        return ResponseEntity.status(201)
                .body(new ApiResponse<>(201, "Blog created", blog));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Blog>> updateBlog(
            @PathVariable Long id,
            @RequestBody BlogRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        Blog blog = blogService.updateBlog(id, request, email);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Blog updated", blog)
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteBlog(
            @PathVariable Long id,
            Authentication authentication) {

        String email = authentication.getName();

        blogService.deleteBlog(id, email);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Blog deleted", null)
        );
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Blog>>> getAllBlogs() {
        List<Blog>blogs=blogService.getAllBlogs();
        return ResponseEntity.ok(
                new ApiResponse<>(200, "All blogs", blogs)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Blog>> getBlog(@PathVariable Long id) {
        Blog blog=blogService.getBlogById(id);
        return ResponseEntity.ok(
                new ApiResponse<>(200, "Blog fetched", blog)
        );
    }
}
