package com.lucasnowicki.springbootpracticeone;

import com.lucasnowicki.springbootpracticeone.domain.dto.AuthorDto;
import com.lucasnowicki.springbootpracticeone.domain.dto.BookDto;
import com.lucasnowicki.springbootpracticeone.domain.entities.AuthorEntity;
import com.lucasnowicki.springbootpracticeone.domain.entities.BookEntity;

public final class TestDataUtil {

    private TestDataUtil() {}

    public static AuthorEntity createTestAuthorA() {
        return AuthorEntity.builder()
                .name("Lucas")
                .age(57)
                .build();
    }

    public static AuthorEntity createTestAuthorB() {
        return AuthorEntity.builder()
                .name("Marian")
                .age(39)
                .build();
    }

    public static AuthorEntity createTestAuthorC() {
        return AuthorEntity.builder()
                .name("Marianna")
                .age(23)
                .build();
    }

    public static BookEntity createTestBookA(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-0")
                .title("shadow")
                .authorEntity(authorEntity)
                .build();
    }
    public static BookEntity createTestBookB(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978--2345-6789-1")
                .title("dupa123")
                .authorEntity(authorEntity)
                .build();
    }
    public static BookEntity createTestBookC(final AuthorEntity authorEntity) {
        return BookEntity.builder()
                .isbn("978-1-2345-6789-2")
                .title("cos tam innego jeszcze")
                .authorEntity(authorEntity)
                .build();
    }

    public static BookDto createTestBookDtoA(final AuthorDto author) {
        return BookDto.builder()
                .isbn("978-1-2345-6789-0")
                .title("shadow")
                .author(author)
                .build();
    }

    public static AuthorDto createTestAuthorDtoA() {
        return AuthorDto.builder()
                .name("Lucas")
                .age(57)
                .build();
    }
}
