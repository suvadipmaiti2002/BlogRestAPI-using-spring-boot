package com.learning.blogapi.security;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.learning.blogapi.dto.ApiResponse;
import com.learning.blogapi.entity.User;
import com.learning.blogapi.repository.UserRepository;
import io.jsonwebtoken.ExpiredJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Component
public class JwtFilter extends OncePerRequestFilter {
    private final JwtService jwtService;
    private final UserRepository userRepository;

    public JwtFilter(JwtService jwtService, UserRepository userRepository) {
        this.jwtService = jwtService;
        this.userRepository = userRepository;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
       try {

           System.out.println("➡️ JwtFilter START");

           String authHeader = request.getHeader("Authorization");
           System.out.println("Auth Header: " + authHeader);
           System.out.println("Inside TRY block");
        // 1️ Check header
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        // 2 Extract token
        String token = authHeader.substring(7);

        // 3 Extract email
        String email = jwtService.extractEmail(token);
        String role= jwtService.extractUserRole(token);
           List<GrantedAuthority>authorities=List.of(new SimpleGrantedAuthority("ROLE_"+role));
        //if not already authenticated
        if(email!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            System.out.println("Setting authentication for user: " + email);
            System.out.println("Auth in context: " + SecurityContextHolder.getContext().getAuthentication());
            User user=userRepository.findByEmail(email).orElse(null);

            if(user!=null && jwtService.isValidToken(token,user.getEmail())){
                UsernamePasswordAuthenticationToken authToken=new UsernamePasswordAuthenticationToken(
                        user.getEmail(),
                        null,
                        authorities
                );
                authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                //set authentication
                SecurityContextHolder.getContext().setAuthentication(authToken);
                // 🔥 PRINT HERE
                System.out.println("✅ Auth SET: " + SecurityContextHolder.getContext().getAuthentication());

            }
        }
        filterChain.doFilter(request,response);
       }catch (ExpiredJwtException ex){
//           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//           response.setContentType("application/json");
//           response.getWriter().write(
//                   "{status:401,message:Token expired,data:null}"
//           );
           ObjectMapper mapper=new ObjectMapper();
           ApiResponse<Object> res= new ApiResponse<>(401,"Token expired",null);
            response.getWriter().write(mapper.writeValueAsString(res));
            return;
       }catch (Exception ex){
//           response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
//           response.setContentType("application/json");
//           response.getWriter().write(
////                   "{\"status\":401,\"message\":\"Invalid Token\",\"data\":null}"
//                   "{status:401,message:Token expired,data:null}"
//           );
           ObjectMapper mapper=new ObjectMapper();
           ApiResponse<Object> res= new ApiResponse<>(401,"Invalid token",null);
           response.getWriter().write(mapper.writeValueAsString(res));
           return;
       }
    }
}
