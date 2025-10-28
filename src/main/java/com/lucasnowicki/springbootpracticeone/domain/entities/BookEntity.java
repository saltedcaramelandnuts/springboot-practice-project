package com.lucasnowicki.springbootpracticeone.domain.entities;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name="books")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class BookEntity {


    @Id
    @EqualsAndHashCode.Include
    private String isbn;
    private String title;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "author_id")
    private AuthorEntity authorEntity;
}
