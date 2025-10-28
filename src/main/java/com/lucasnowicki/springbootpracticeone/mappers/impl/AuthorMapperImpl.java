package com.lucasnowicki.springbootpracticeone.mappers.impl;

import com.lucasnowicki.springbootpracticeone.domain.dto.AuthorDto;
import com.lucasnowicki.springbootpracticeone.domain.entities.AuthorEntity;
import com.lucasnowicki.springbootpracticeone.mappers.Mapper;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;


@Component
public class AuthorMapperImpl implements Mapper<AuthorEntity, AuthorDto> {

    private ModelMapper modelMapper;

    public AuthorMapperImpl(ModelMapper modelMapper) {
        this.modelMapper = modelMapper;
    }

    @Override
    public AuthorDto mapToDto(AuthorEntity authorEntity) {
        return modelMapper.map(authorEntity, AuthorDto.class);
    }

    @Override
    public AuthorEntity mapToEntity(AuthorDto authorDto) {
        return modelMapper.map(authorDto, AuthorEntity.class);
    }
}
