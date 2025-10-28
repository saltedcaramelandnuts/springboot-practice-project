package com.lucasnowicki.springbootpracticeone.mappers.impl;

import com.lucasnowicki.springbootpracticeone.domain.dto.BookDto;
import com.lucasnowicki.springbootpracticeone.domain.entities.BookEntity;
import com.lucasnowicki.springbootpracticeone.mappers.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;


@Component
public class BookMapper implements Mapper<BookEntity, BookDto> {

    private ModelMapper modelMapper;

    public BookMapper(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public BookDto mapToDto(BookEntity bookEntity) {
        return modelMapper.map(bookEntity, BookDto.class);
    }

    @Override
    public BookEntity mapToEntity(BookDto bookDto) {
        return modelMapper.map(bookDto, BookEntity.class);
    }
}
