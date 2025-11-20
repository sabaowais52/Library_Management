package com.library.service.impl;

import com.library.entity.Author;
import com.library.repository.AuthorRepository;
import com.library.service.AuthorService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AuthorServiceImpl implements AuthorService {
    private final AuthorRepository repository;

    public AuthorServiceImpl(AuthorRepository repository) { this.repository = repository; }

    public List<Author> findAll() { return repository.findAll(); }

    public Author findById(Long id) { return repository.findById(id).orElseThrow(); }

    public Author save(Author author) { return repository.save(author); }
}
