package com.library.config;

import com.library.entity.Author;
import com.library.entity.Book;
import com.library.service.AuthorService;
import com.library.service.BookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

@Configuration
public class DataInitializer {

    @Bean
    @Transactional
    CommandLineRunner init(AuthorService authorService, BookService bookService) {
        return args -> {
            System.out.println("Initializing data...");
            if (authorService.findAll().isEmpty()) {
                for (int i = 1; i <= 10; i++) {
                    Author a = new Author();
                    a.setName("Author " + i);
                    a.setBiography("Famous writer number " + i);
                    authorService.save(a);
                    System.out.println("Saved author " + a.getName());
                }

                var authors = authorService.findAll();

                for (int i = 1; i <= 10; i++) {
                    Book b = new Book();
                    b.setTitle("Great Novel " + i);
                    b.setIsbn("978-000-" + i);
                    b.setPublicationYear(2015 + i);
                    b.setAuthor(authors.get((i - 1) % authors.size()));
                    bookService.save(b);
                    System.out.println("Saved book " + b.getTitle());
                }
            }
        };
    }
}

