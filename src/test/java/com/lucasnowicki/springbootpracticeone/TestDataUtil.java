package com.lucasnowicki.springbootpracticeone;

import com.lucasnowicki.springbootpracticeone.domain.Author;
import com.lucasnowicki.springbootpracticeone.domain.Book;

public final class TestDataUtil {

    private TestDataUtil() {}

    public static Author createTestAuthorA() {
        return Author.builder()
                .name("Lucas")
                .age(57)
                .build();
    }

    public static Author createTestAuthorB() {
        return Author.builder()
                .name("Marian")
                .age(39)
                .build();
    }

    public static Author createTestAuthorC() {
        return Author.builder()
                .name("Marianna")
                .age(23)
                .build();
    }

    public static Book createTestBookA(final Author author) {
        return Book.builder()
                .isbn("978-1-2345-6789-0")
                .title("shadow")
                .author(author)
                .build();
    }
    public static Book createTestBookB(final Author author) {
        return Book.builder()
                .isbn("978--2345-6789-1")
                .title("dupa123")
                .author(author)
                .build();
    }
    public static Book createTestBookC(final Author author) {
        return Book.builder()
                .isbn("978-1-2345-6789-2")
                .title("cos tam innego jeszcze")
                .author(author)
                .build();
    }
}
