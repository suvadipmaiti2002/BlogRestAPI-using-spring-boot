package com.learning.blogapi.service.impl;

import com.learning.blogapi.dto.AuthRequest;
import com.learning.blogapi.entity.User;
import com.learning.blogapi.exception.ApiException;
import com.learning.blogapi.model.Role;
import com.learning.blogapi.repository.UserRepository;
import com.learning.blogapi.security.JwtService;
import com.learning.blogapi.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder , JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService=jwtService;
    }

    @Override
    public User register(AuthRequest request) {
        Optional<User> userExist = userRepository.findByEmail(request.getEmail());
        if(userExist.isPresent()){
            throw new ApiException(409,"user already exists");
        }

        User user=new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        //Set default role user
        user.setRole(Role.USER);
        return userRepository.save(user);
    }

    @Override
    public String login(AuthRequest request) {
        User user=userRepository.findByEmail(request.getEmail()).orElseThrow(()-> new ApiException(404,"user not found"));
        System.out.println("user: "+user);
        // match password
        if(!passwordEncoder.matches(request.getPassword(),user.getPassword())){
            throw new ApiException(401,"Invalid password");
        }

        return jwtService.generateToken(user.getEmail(),user.getRole());
    }
}
