package com.bhadri.library_management.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.bhadri.library_management.entity.Author;

public interface AuthorRepository extends JpaRepository<Author, Long> {
    boolean existsById(Long id);
}
