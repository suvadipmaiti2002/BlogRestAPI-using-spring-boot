package com.learning.blogapi.service.impl;

import com.learning.blogapi.dto.CommentRequest;
import com.learning.blogapi.entity.Blog;
import com.learning.blogapi.entity.Comment;
import com.learning.blogapi.entity.User;
import com.learning.blogapi.exception.ApiException;
import com.learning.blogapi.model.Role;
import com.learning.blogapi.repository.BlogRepository;
import com.learning.blogapi.repository.CommentRepository;
import com.learning.blogapi.repository.UserRepository;
import com.learning.blogapi.service.CommentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CommentServiceImpl implements CommentService {
    private final UserRepository userRepository;
    private final BlogRepository blogRepository;
    private final CommentRepository commentRepository;

    public CommentServiceImpl(UserRepository userRepository, BlogRepository blogRepository, CommentRepository commentRepository) {
        this.userRepository = userRepository;
        this.blogRepository = blogRepository;
        this.commentRepository = commentRepository;
    }

    @Override
    public Comment addComment(Long blogId, String authorEmail, CommentRequest commentRequest) {
        User user=userRepository.findByEmail(authorEmail).orElseThrow(()-> new ApiException(404,"User not found"));
        Blog blog=blogRepository.findById(blogId).orElseThrow(()->new ApiException(404,"Blog not found"));
        Comment comment=new Comment();
        comment.setContent(commentRequest.getContent());
        comment.setUser(user);
        comment.setBlog(blog);
        return commentRepository.save(comment);
    }

    @Override
    public Comment updateComment(Long commentId, String authorEmail, CommentRequest commentRequest) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ApiException(404, "Comment not found"));
        System.out.println("comment: "+comment);
        //  Ownership check
        if (!comment.getUser().getEmail().equals(authorEmail)) {
            throw new ApiException(403, "You can only edit your own comment");
        }

        comment.setContent(commentRequest.getContent());

        return commentRepository.save(comment);

    }

    @Override
    public void deleteComment(Long commentId, String authorEmail) {
        Comment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ApiException(404, "Comment not found"));

        //  Ownership check
        if (comment.getUser().getRole()!= Role.ADMIN || !comment.getUser().getEmail().equals(authorEmail)) {
            throw new ApiException(403, "You can only delete this comment");
        }

        commentRepository.delete(comment);
    }

    @Override
    public List<Comment> getCommentsByBlog(Long blogId) {
        return commentRepository.findByBlogId(blogId);
    }
}
