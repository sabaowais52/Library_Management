package com.library.service.impl;

import com.library.entity.Book;
import com.library.projection.BookAuthorProjection;
import com.library.repository.BookRepository;
import com.library.service.BookService;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository repository;

    public BookServiceImpl(BookRepository repository) { this.repository = repository; }

    public List<BookAuthorProjection> findAllWithAuthorName() { return repository.findAllWithAuthorName(); }

    public Book findById(Long id) { return repository.findById(id).orElseThrow(); }

    public Book save(Book book) { return repository.save(book); }
}
