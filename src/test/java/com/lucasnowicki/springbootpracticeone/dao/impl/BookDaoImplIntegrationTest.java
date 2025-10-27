package com.lucasnowicki.springbootpracticeone.dao.impl;

import com.lucasnowicki.springbootpracticeone.TestDataUtil;
import com.lucasnowicki.springbootpracticeone.dao.AuthorDao;
import com.lucasnowicki.springbootpracticeone.dao.imp.BookDaoImpl;
import com.lucasnowicki.springbootpracticeone.domain.Author;
import com.lucasnowicki.springbootpracticeone.domain.Book;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookDaoImplIntegrationTest {

    private AuthorDao authorDao;
    private BookDaoImpl undertest;

    @Autowired
    public BookDaoImplIntegrationTest(BookDaoImpl undertest, AuthorDao authorDao) {
        this.undertest = undertest;
        this.authorDao = authorDao;
    }

    @Test
    void testThatBookCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthorA();
        authorDao.create(author);
        Book book = TestDataUtil.createTestBookA();
        book.setAuthorId(author.getId());
        undertest.create(book);
        Optional<Book> result = undertest.findByIsbn(book.getIsbn());
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
    void testThatMultipleBooksCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthorA();
        authorDao.create(author);
        Book bookA = TestDataUtil.createTestBookA();
        bookA.setAuthorId(author.getId());
        undertest.create(bookA);

        Book bookB = TestDataUtil.createTestBookB();
        bookB.setAuthorId(author.getId());
        undertest.create(bookB);

        Book bookC = TestDataUtil.createTestBookC();
        bookC.setAuthorId(author.getId());
        undertest.create(bookC);

        List<Book> result = undertest.findAll();

        assertThat(result)
                .hasSize(3)
                .containsExactly(bookA, bookB, bookC);
    }

    @Test
    void testThatBookCanBeUpdatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthorA();
        authorDao.create(author);
        Book bookA = TestDataUtil.createTestBookA();
        bookA.setAuthorId(author.getId());
        undertest.create(bookA);

        bookA.setTitle("UPDATED");
        undertest.update(bookA.getIsbn(), bookA);

        Optional<Book> result = undertest.findByIsbn(bookA.getIsbn());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(bookA);
    }

    @Test
    void testThatBookCanBeDeleted() {
        Author author = TestDataUtil.createTestAuthorA();
        authorDao.create(author);

        Book bookA = TestDataUtil.createTestBookA();
        bookA.setAuthorId(author.getId());
        undertest.create(bookA);

        undertest.delete(bookA.getIsbn());
        Optional<Book> result = undertest.findByIsbn(bookA.getIsbn());
        assertThat(result).isEmpty();
    }
}
