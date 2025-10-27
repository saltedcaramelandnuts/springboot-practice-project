package com.lucasnowicki.springbootpracticeone.respositories;

import com.lucasnowicki.springbootpracticeone.domain.Book;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepository extends CrudRepository<Book, String> {
}
