package com.bhadri.library_management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bhadri.library_management.dto.request.BookRequestDTO;
import com.bhadri.library_management.dto.response.BookResponseDTO;
import com.bhadri.library_management.service.BookService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;
    

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }


    @PostMapping
    public ResponseEntity<BookResponseDTO> addBooks(@RequestBody @Valid BookRequestDTO bookRequest) {
        BookResponseDTO savedBook = bookService.addBook(bookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedBook);
    }

}
