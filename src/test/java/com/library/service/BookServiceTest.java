package com.library.service;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.repository.AuthorRepository;
import com.library.repository.BookRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class BookServiceTest {

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void testSaveAndFetch() {
        Author a = new Author();
        a.setName("Test Service Author");
        authorRepository.save(a);

        Book b = new Book();
        b.setTitle("Service Book");
        b.setIsbn("SERV-001");
        b.setPublicationYear(2022);
        b.setAuthor(a);

        bookService.save(b);

        Book fetched = bookService.findById(b.getId());
        assertThat(fetched.getTitle()).isEqualTo("Service Book");
    }
}
