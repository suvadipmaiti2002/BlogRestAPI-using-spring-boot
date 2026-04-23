package com.learning.blogapi.security;

import com.learning.blogapi.model.Role;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import java.security.Key;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
public class JwtService {

    private final String SECRET = "mysecretkeymysecretkeymysecretkey";

    public String generateToken(String email, Role role){
        Map<String,Object> claims=new HashMap<>();
        claims.put("role",role.name());
        String token= Jwts
                .builder()
                .setClaims(claims)
                .setSubject(email)
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*30))
                .signWith(getSignKey())
                .compact();

        return token;
    }
    private Key getSignKey() {
        return Keys.hmacShaKeyFor(SECRET.getBytes());
    }
    public String extractEmail(String token){
        return extraxtClaims(token).getSubject();
    }
    public String extractUserRole(String token){
        return extraxtClaims(token).get("role",String.class);
    }
    public boolean isValidToken(String token,String email){
        return extraxtClaims(token).getSubject().equals(email) && !isTokenExpired(token);
    }
    private boolean isTokenExpired(String token){
        return extraxtClaims(token).getExpiration().before(new Date());
    }
    private Claims extraxtClaims(String token){
        return Jwts.parserBuilder()
                .setSigningKey(getSignKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
