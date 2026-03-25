package com.learning.blogapi.mapper;

import com.learning.blogapi.dto.BlogResponse;
import com.learning.blogapi.dto.UserResponse;
import com.learning.blogapi.entity.Blog;

public class BlogMapper {
    public static BlogResponse toBlogResponse(Blog blog){
        UserResponse userResponse=new UserResponse(
                blog.getAuthor().getId(),
                blog.getAuthor().getEmail()
        );
        BlogResponse blogResponse=new BlogResponse(
                blog.getId(),
                blog.getTitle(),
                blog.getDescription(),
                userResponse
        );
        return  blogResponse;
    }
}
