package com.example.pokeapi_demo.dto;

import java.util.List;

public record PokemonDetailDto(
        String name,
        Integer height,
        Integer weight,
        List<PokemonTypeSlotDto> types,
        List<PokemonAbilitySlotDto> abilities,
        List<PokemonStatDto> stats
) {
    public record PokemonTypeSlotDto(
            Integer slot,
            NamedApiResourceDto type
    ) {}

    public record PokemonAbilitySlotDto(
            Boolean is_hidden,
            Integer slot,
            NamedApiResourceDto ability
    ) {}

    public record PokemonStatDto(
            Integer base_stat,
            Integer effort,
            NamedApiResourceDto stat
    ) {}
}