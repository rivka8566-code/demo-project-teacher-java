package com.springboot.firstproject.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.springboot.firstproject.service.ProductException;

@RestControllerAdvice
//המחלקה הזו מטפלת בשגיאות שקורות בתוך ה
//RestControllers
public class ControllerAdvice {

    @ExceptionHandler(ProductException.class)
    public ResponseEntity<String> func(ProductException e)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Exception with product"+e.getMessage());
    }

    @ExceptionHandler(Exception.class)
     public ResponseEntity<String> func(Exception e)
    {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Oops...... We are sorry, there is a problem");
    }


    
}
