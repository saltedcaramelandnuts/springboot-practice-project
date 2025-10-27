package com.lucasnowicki.springbootpracticeone.repositories;

import com.lucasnowicki.springbootpracticeone.TestDataUtil;
import com.lucasnowicki.springbootpracticeone.domain.Author;
import com.lucasnowicki.springbootpracticeone.domain.Book;
import com.lucasnowicki.springbootpracticeone.respositories.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
public class BookRepositoryIntegrationTest {

    private BookRepository undertest;

    @Autowired
    public BookRepositoryIntegrationTest(BookRepository undertest) {
        this.undertest = undertest;
    }

    @Test
    void testThatBookCanBeCreatedAndRecalled() {
        Author author = TestDataUtil.createTestAuthorA();
        Book book = TestDataUtil.createTestBookA(author);
        undertest.save(book);
        Optional<Book> result = undertest.findById(book.getIsbn());
        assertThat(result.get()).isEqualTo(book);
    }

    @Test
    void testThatMultipleBooksCanBeCreated() {
        Author author = TestDataUtil.createTestAuthorA();
        Book bookA = TestDataUtil.createTestBookA(author);
        undertest.save(bookA);

        Book bookB = TestDataUtil.createTestBookB(author);
        undertest.save(bookB);

        Book bookC = TestDataUtil.createTestBookC(author);
        undertest.save(bookC);

        Iterable<Book> result = undertest.findAll();

        assertThat(result)
                .hasSize(3)
                .containsExactly(bookA, bookB, bookC);
    }

    @Test
    void testThatBookCanBeUpdated() {
        Author author = TestDataUtil.createTestAuthorA();
        Book bookA = TestDataUtil.createTestBookA(author);
        undertest.save(bookA);

        bookA.setTitle("UPDATED");
        undertest.save(bookA);

        Optional<Book> result = undertest.findById(bookA.getIsbn());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(bookA);
    }

    @Test
    void testThatBookCanBeDeleted() {
        Author author = TestDataUtil.createTestAuthorA();

        Book bookA = TestDataUtil.createTestBookA(author);
        undertest.save(bookA);

        undertest.deleteById(bookA.getIsbn());
        Optional<Book> result = undertest.findById(bookA.getIsbn());
        assertThat(result).isEmpty();
    }
}
