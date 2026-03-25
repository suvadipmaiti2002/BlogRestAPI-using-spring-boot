package com.learning.blogapi.controller;

import com.learning.blogapi.dto.ApiResponse;
import com.learning.blogapi.dto.AuthRequest;
import com.learning.blogapi.dto.LoginResponse;
import com.learning.blogapi.dto.UserResponse;
import com.learning.blogapi.entity.User;
import com.learning.blogapi.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    public AuthController(UserService userService){
        this.userService=userService;
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse<Object>> register(@RequestBody AuthRequest authRequest){
        User user=userService.register(authRequest);
        UserResponse userResponse=new UserResponse(
                user.getId(),
                user.getEmail()
        );
        return ResponseEntity.status(201).body(new ApiResponse<>(201,"user registered",userResponse));
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<Object>> login(@RequestBody AuthRequest request) {

        String token = userService.login(request);

        return ResponseEntity.ok(
                new ApiResponse<>(200, "Login successful",new LoginResponse(token))
        );
    }
}
