package com.learning.blogapi.service.impl;

import com.learning.blogapi.dto.BlogRequest;
import com.learning.blogapi.entity.Blog;
import com.learning.blogapi.entity.User;
import com.learning.blogapi.exception.ApiException;
import com.learning.blogapi.model.Role;
import com.learning.blogapi.repository.BlogRepository;
import com.learning.blogapi.repository.UserRepository;
import com.learning.blogapi.service.BlogService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.PrimitiveIterator;

@Service
public class BlogServiceImpl implements BlogService {
    private final UserRepository userRepository;
    private final BlogRepository blogRepository;
    public BlogServiceImpl(UserRepository userRepository,BlogRepository blogRepository){
        this.blogRepository=blogRepository;
        this.userRepository=userRepository;
    }
    @Override
    public Blog createBlog(BlogRequest blogRequest, String email) {
        User user=userRepository.findByEmail(email).orElseThrow(()->new ApiException(404,"Author not found"));
        Blog blog=new Blog();
        blog.setTitle(blogRequest.getTitle());
        blog.setDescription(blogRequest.getDescription());
        blog.setAuthor(user);
        return blogRepository.save(blog);
    }

    @Override
    public Blog updateBlog(Long id, BlogRequest request, String email) {
        Blog blog=blogRepository.findById(id).orElseThrow(()->new ApiException(404,"Blog not found"));
        //  Ownership check
        if (!blog.getAuthor().getEmail().equals(email)) {
            throw new ApiException(403, "You are not allowed to update this blog");
        }

        blog.setTitle(request.getTitle());
        blog.setDescription(request.getDescription());

        return blogRepository.save(blog);
    }

    @Override
    public void deleteBlog(Long id, String email) {
        Blog blog = blogRepository.findById(id)
                .orElseThrow(() -> new ApiException(404, "Blog not found"));

        // Ownership check
        if (blog.getAuthor().getRole()!= Role.ADMIN || !blog.getAuthor().getEmail().equals(email)) {
            throw new ApiException(403, "You are not allowed to delete this blog");
        }

        blogRepository.delete(blog);
    }

    @Override
    public List<Blog> getAllBlogs() {
        return blogRepository.findAll();
    }

    @Override
    public Blog getBlogById(Long id) {
        return blogRepository.findById(id)
                .orElseThrow(() -> new ApiException(404, "Blog not found"));
    }
}
