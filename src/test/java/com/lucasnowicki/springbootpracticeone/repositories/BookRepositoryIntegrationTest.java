package com.lucasnowicki.springbootpracticeone.repositories;

import com.lucasnowicki.springbootpracticeone.TestDataUtil;
import com.lucasnowicki.springbootpracticeone.domain.entities.AuthorEntity;
import com.lucasnowicki.springbootpracticeone.domain.entities.BookEntity;
import com.lucasnowicki.springbootpracticeone.respositories.BookRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
@ExtendWith(SpringExtension.class)
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.ANY)
public class BookRepositoryIntegrationTest {

    private BookRepository undertest;

    @Autowired
    public BookRepositoryIntegrationTest(BookRepository undertest) {
        this.undertest = undertest;
    }

    @Test
    void testThatBookCanBeCreatedAndRecalled() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthorA();
        BookEntity BookEntity = TestDataUtil.createTestBookA(authorEntity);
        undertest.save(BookEntity);
        Optional<BookEntity> result = undertest.findById(BookEntity.getIsbn());
        assertThat(result.get()).isEqualTo(BookEntity);
    }

    @Test
    void testThatMultipleBooksCanBeCreated() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthorA();
        BookEntity bookEntityA = TestDataUtil.createTestBookA(authorEntity);
        undertest.save(bookEntityA);

        BookEntity bookEntityB = TestDataUtil.createTestBookB(authorEntity);
        undertest.save(bookEntityB);

        BookEntity bookEntityC = TestDataUtil.createTestBookC(authorEntity);
        undertest.save(bookEntityC);

        Iterable<BookEntity> result = undertest.findAll();

        assertThat(result)
                .hasSize(3)
                .containsExactly(bookEntityA, bookEntityB, bookEntityC);
    }

    @Test
    void testThatBookCanBeUpdated() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthorA();
        BookEntity bookEntityA = TestDataUtil.createTestBookA(authorEntity);
        undertest.save(bookEntityA);

        bookEntityA.setTitle("UPDATED");
        undertest.save(bookEntityA);

        Optional<BookEntity> result = undertest.findById(bookEntityA.getIsbn());

        assertThat(result).isPresent();
        assertThat(result.get()).isEqualTo(bookEntityA);
    }

    @Test
    void testThatBookCanBeDeleted() {
        AuthorEntity authorEntity = TestDataUtil.createTestAuthorA();

        BookEntity bookEntityA = TestDataUtil.createTestBookA(authorEntity);
        undertest.save(bookEntityA);

        undertest.deleteById(bookEntityA.getIsbn());
        Optional<BookEntity> result = undertest.findById(bookEntityA.getIsbn());
        assertThat(result).isEmpty();
    }
}
