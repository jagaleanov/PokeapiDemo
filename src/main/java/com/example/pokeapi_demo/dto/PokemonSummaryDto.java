package com.example.pokeapi_demo.dto;

import java.util.List;

public record PokemonSummaryDto(
        String name,
        List<String> types,
        List<String> abilities,
        List<String> stats,
        Integer height,
        Integer weight
) {}