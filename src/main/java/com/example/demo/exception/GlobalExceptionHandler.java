package com.example.demo.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(OrderException.class)
    public ResponseEntity<String> handleProductCartEmptyException(OrderException ex) {
        return new ResponseEntity<>("Resource not found: " + ex.getMessage(), HttpStatus.BAD_REQUEST);
    }
}
