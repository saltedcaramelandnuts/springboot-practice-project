package com.lucasnowicki.springbootpracticeone;

import com.lucasnowicki.springbootpracticeone.domain.Author;
import com.lucasnowicki.springbootpracticeone.domain.Book;

public final class TestDataUtil {

    private TestDataUtil() {}

    public static Author createTestAuthorA() {
        return Author.builder()
                .id(1L)
                .name("Lucas")
                .age(37)
                .build();
    }

    public static Author createTestAuthorB() {
        return Author.builder()
                .id(2L)
                .name("Marian")
                .age(39)
                .build();
    }

    public static Author createTestAuthorC() {
        return Author.builder()
                .id(3L)
                .name("Marianna")
                .age(23)
                .build();
    }

    public static Book createTestBookA() {
        return Book.builder()
                .isbn("978-1-2345-6789-0")
                .title("shadow")
                .authorId(1L)
                .build();
    }
    public static Book createTestBookB() {
        return Book.builder()
                .isbn("978--2345-6789-1")
                .title("dupa123")
                .authorId(1L)
                .build();
    }
    public static Book createTestBookC() {
        return Book.builder()
                .isbn("978-1-2345-6789-2")
                .title("cos tam innego jeszcze")
                .authorId(1L)
                .build();
    }
}
