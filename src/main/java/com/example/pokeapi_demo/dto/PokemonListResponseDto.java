package com.example.pokeapi_demo.dto;

import java.util.List;

public record PokemonListResponseDto(
        Integer count,
        String next,
        String previous,
        List<NamedApiResourceDto> results) {
}