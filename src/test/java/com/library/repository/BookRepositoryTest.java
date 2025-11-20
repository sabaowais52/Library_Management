package com.library.repository;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.projection.BookAuthorProjection;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

@SpringBootTest
class BookRepositoryTest {

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private AuthorRepository authorRepository;

    @Test
    void testInnerJoinProjection() {
        Author a = new Author();
        a.setName("Repo Author");
        authorRepository.save(a);

        Book b = new Book();
        b.setTitle("Repo Book");
        b.setIsbn("REPO-ISBN");
        b.setPublicationYear(2024);
        b.setAuthor(a);
        bookRepository.save(b);

        List<BookAuthorProjection> list = bookRepository.findAllWithAuthorName();
        assertThat(list).isNotEmpty();
    }
}
