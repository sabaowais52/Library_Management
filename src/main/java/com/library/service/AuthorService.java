package com.library.service;

import com.library.entity.Author;
import java.util.List;

public interface AuthorService {
    List<Author> findAll();
    Author findById(Long id);
    Author save(Author author);
}
