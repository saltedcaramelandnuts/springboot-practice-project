package com.lucasnowicki.springbootpracticeone.dao.impl;

import com.lucasnowicki.springbootpracticeone.TestDataUtil;
import com.lucasnowicki.springbootpracticeone.dao.imp.BookDaoImpl;
import com.lucasnowicki.springbootpracticeone.domain.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.jdbc.core.JdbcTemplate;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;

@ExtendWith(MockitoExtension.class)
public class BookDaoImplTests {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    private BookDaoImpl underTest;

    @Test
    void testThatCreateBookGeneratesCorrectSql() {
        Book book = TestDataUtil.createTestBookA();

        underTest.create(book);

        verify(jdbcTemplate).update(
                eq("INSERT INTO books (isbn,title,author_id) VALUES (?,?,?)"),
                eq("978-1-2345-6789-0"),
                eq("shadow"),
                eq(1L)
        );
    }

    @Test
    void testThatFindByIsbnOneBookGeneratesCorrectSql() {

        underTest.findByIsbn("978-1-2345-6789-0");
        verify(jdbcTemplate).query(
                eq("SELECT isbn, title, author_id from books WHERE isbn = ? LIMIT 1"),
                any(BookDaoImpl.BookMapper.class),
                eq("978-1-2345-6789-0")
        );
    }

    @Test
    void testThatFindAllBooksGeneratesCorrectSql() {
        underTest.findAll();
        verify(jdbcTemplate).query(
                eq("SELECT isbn, title, author_id FROM books"),
                any(BookDaoImpl.BookMapper.class)
        );
    }

    @Test
    void testThatUpdateBookGeneratesCorrectSql() {
        Book book = TestDataUtil.createTestBookA();

        underTest.update("978-1-2345-6789-0", book);

        verify(jdbcTemplate).update(
                "UPDATE books SET isbn = ?, title = ?, author_id = ? WHERE isbn = ?",
                "978-1-2345-6789-0",
                "shadow",
                1L,
                "978-1-2345-6789-0"
        );
    }

    @Test
    void testThatDeleteBookGeneratesCorrectSql() {
        underTest.delete("978-1-2345-6789-0");
        verify(jdbcTemplate).update(
                "DELETE FROM books WHERE isbn = ?",
                "978-1-2345-6789-0"
        );
    }
}
