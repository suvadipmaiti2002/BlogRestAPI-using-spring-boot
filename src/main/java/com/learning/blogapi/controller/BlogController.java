package com.learning.blogapi.controller;

import com.learning.blogapi.dto.ApiResponse;
import com.learning.blogapi.dto.BlogRequest;
import com.learning.blogapi.dto.BlogResponse;
import com.learning.blogapi.entity.Blog;
import com.learning.blogapi.mapper.BlogMapper;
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
    public ResponseEntity<ApiResponse<BlogResponse>> createBlog(
            @RequestBody BlogRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        Blog blog = blogService.createBlog(request, email);
        BlogResponse response= BlogMapper.toBlogResponse(blog);
        return ResponseEntity.status(201)
                .body(new ApiResponse<>(201, "Blog created", response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<BlogResponse>> updateBlog(
            @PathVariable Long id,
            @RequestBody BlogRequest request,
            Authentication authentication) {

        String email = authentication.getName();

        Blog blog = blogService.updateBlog(id, request, email);
        BlogResponse response= BlogMapper.toBlogResponse(blog);
        return ResponseEntity.ok(
                new ApiResponse<>(200, "Blog updated", response)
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
    public ResponseEntity<ApiResponse<List<BlogResponse>>> getAllBlogs() {
        List<Blog>blogs=blogService.getAllBlogs();
        List<BlogResponse> responses=blogs.stream().map((blog)->BlogMapper.toBlogResponse(blog)).toList();
        return ResponseEntity.ok(
                new ApiResponse<>(200, "All blogs", responses)
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<BlogResponse>> getBlog(@PathVariable Long id) {
        Blog blog=blogService.getBlogById(id);
        BlogResponse response= BlogMapper.toBlogResponse(blog);
        return ResponseEntity.ok(
                new ApiResponse<>(200, "Blog fetched", response)
        );
    }
}
