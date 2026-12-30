package com.bhadri.library_management.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<String> handleResourceNotFoundException(ResourceNotFoundException ds) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ds.getMessage());
    }

    @ExceptionHandler(DuplicateResouceException.class)
    public ResponseEntity<String> handleDuplicateResourceException(DuplicateResouceException ds) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(ds.getMessage());
    }

}
