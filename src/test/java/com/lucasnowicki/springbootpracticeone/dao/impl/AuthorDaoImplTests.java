package com.lucasnowicki.springbootpracticeone.dao.impl;

import com.lucasnowicki.springbootpracticeone.TestDataUtil;
import com.lucasnowicki.springbootpracticeone.dao.imp.AuthorDaoImpl;
import com.lucasnowicki.springbootpracticeone.domain.Author;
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
public class AuthorDaoImplTests {

    @Mock
    private JdbcTemplate jdbcTemplate;

    @InjectMocks
    AuthorDaoImpl underTest;

    @Test
    void testThatCreateAuthorGeneratesCorrectSql() {
        Author author = TestDataUtil.createTestAuthorA();

        underTest.create(author);

        verify(jdbcTemplate).update(
                eq("INSERT INTO authors (id, name, age) VALUES (?, ?, ?)"),
                eq(1L), eq("Lucas"), eq(37)
        );
    }

    @Test
    void testThatFindOneGeneratesTheCorrectSql() {

        underTest.findOne(1L);
        verify(jdbcTemplate).query(
                eq("SELECT id, name, age FROM authors WHERE id = ? LIMIT 1"),
                any(AuthorDaoImpl.AuthorMapper.class),
                eq(1L)
        );

    }

    @Test
    void testThatFindAllGeneratesCorrectSql() {
        underTest.findAll();
        verify(jdbcTemplate).query(
                eq("SELECT id, name, age FROM authors"),
                any(AuthorDaoImpl.AuthorMapper.class))
        ;
    }

    @Test
    void testThatUpdateAuthorGeneratesCorrectSql() {
        Author author = TestDataUtil.createTestAuthorA();

        underTest.update(author.getId(), author);

        verify(jdbcTemplate).update(
                "UPDATE authors SET id = ?, name = ?, age = ? WHERE id = ?",
                1L, "Lucas", 37, 1L
        );
    }

    @Test
    void testThatDeleteAuthorGeneratesCorrectSql() {
        underTest.delete(1L);
        verify(jdbcTemplate).update(
                "DELETE FROM authors WHERE id = ?",
                1L
        );
    }

}
