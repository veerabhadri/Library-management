package com.bhadri.library_management.service;

import org.springframework.stereotype.Service;

import com.bhadri.library_management.dto.request.BookRequestDTO;
import com.bhadri.library_management.dto.response.BookResponseDTO;
import com.bhadri.library_management.entity.Author;
import com.bhadri.library_management.entity.Book;
import com.bhadri.library_management.exception.DuplicateResouceException;
import com.bhadri.library_management.exception.ResourceNotFoundException;
import com.bhadri.library_management.repository.AuthorRepository;
import com.bhadri.library_management.repository.BookRepository;

@Service
public class BookService {

    private final BookRepository bookRepo;
    private final AuthorRepository authorRepo;

    public BookService(BookRepository bookRepo, AuthorRepository authorRepo) {
        this.bookRepo = bookRepo;
        this.authorRepo = authorRepo;
    }

    public BookResponseDTO addBook(BookRequestDTO book) {
        if (bookRepo.existsByIsbn(book.getIsbn())) {
            throw new DuplicateResouceException("Book with this ISBN already exists.");
        }

        Author existingAuthor = authorRepo.findById(book.getAuthorId()).orElseThrow(
                () -> new ResourceNotFoundException("Author with this Id does not exist."));

        Book savedBook = new Book();
        savedBook.setTitle(book.getTitle());
        savedBook.setIsbn(book.getIsbn());
        savedBook.setTotalCopies(book.getTotalCopies());
        savedBook.setAvailableCopies(book.getTotalCopies());
        savedBook.setAuthor(existingAuthor);

        bookRepo.save(savedBook);

        return new BookResponseDTO(savedBook.getId(), savedBook.getTitle(), savedBook.getIsbn(),
                savedBook.getAuthor().getId(), savedBook.getTotalCopies(), savedBook.getAvailableCopies());

    }

}
