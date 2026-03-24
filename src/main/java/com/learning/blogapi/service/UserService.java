package com.learning.blogapi.service;

import com.learning.blogapi.dto.AuthRequest;
import com.learning.blogapi.entity.User;

public interface UserService {
    User register(AuthRequest request);
    String login(AuthRequest request);
}