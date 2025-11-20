package com.library.service;

import com.library.entity.Book;
import com.library.projection.BookAuthorProjection;

import java.util.List;

public interface BookService {
    List<BookAuthorProjection> findAllWithAuthorName();
    Book findById(Long id);
    Book save(Book book);
}
