package com.learning.blogapi.service;

import com.learning.blogapi.dto.BlogRequest;
import com.learning.blogapi.entity.Blog;

import java.util.List;

public interface BlogService {
    Blog createBlog(BlogRequest blogRequest,String email);
    Blog updateBlog(Long id, BlogRequest request, String email);

    void deleteBlog(Long id, String email);

    List<Blog> getAllBlogs();

    Blog getBlogById(Long id);
}
