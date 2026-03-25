package com.learning.blogapi.mapper;

import com.learning.blogapi.dto.CommentResponse;
import com.learning.blogapi.dto.UserResponse;
import com.learning.blogapi.entity.Comment;

public class CommentMapper {
    public static CommentResponse toCommentResponse(Comment comment){
        UserResponse userResponse=new UserResponse(
                comment.getUser().getId(),
                comment.getUser().getEmail()
        );
        CommentResponse commentResponse=new CommentResponse(
                comment.getId(),
                comment.getContent(),
                userResponse
        );
        return commentResponse;
    }
}
