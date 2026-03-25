package com.learning.blogapi.exception;

import com.learning.blogapi.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ApiException.class)
    public ResponseEntity<ApiResponse<Object>> handleApiException( ApiException ex){
        return  ResponseEntity.status(ex.getStatus()).body(new ApiResponse<>(ex.getStatus(),ex.getMessage(),null));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Object>> handleAll( Exception ex){
        System.out.println(ex);
        return  ResponseEntity.status(500).body(new ApiResponse<>(500,"something went wrong",null));
    }
}
