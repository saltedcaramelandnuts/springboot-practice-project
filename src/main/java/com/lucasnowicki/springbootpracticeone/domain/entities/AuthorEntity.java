package com.lucasnowicki.springbootpracticeone.domain.entities;

import jakarta.persistence.*;
import lombok.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "authors")
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class AuthorEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "author_id_sequence")
    @EqualsAndHashCode.Include
    private Long id;
    private String name;
    private Integer age;
}
