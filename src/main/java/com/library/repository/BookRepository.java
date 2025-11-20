package com.library.repository;

import com.library.entity.Book;
import com.library.projection.BookAuthorProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    @Query("SELECT b.id AS id, b.title AS title, a.name AS authorName, " +
           "b.isbn AS isbn, b.publicationYear AS publicationYear " +
           "FROM Book b INNER JOIN b.author a")
    List<BookAuthorProjection> findAllWithAuthorName();
}
