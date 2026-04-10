package com.example.pokeapi_demo.runner;

import com.example.pokeapi_demo.dto.PokemonSummaryDto;
import com.example.pokeapi_demo.service.PokemonService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PokemonConsoleRunner implements CommandLineRunner {

    private final PokemonService pokemonService;

    public PokemonConsoleRunner(PokemonService pokemonService) {
        this.pokemonService = pokemonService;
    }

    @Override
    public void run(String... args) {
        List<PokemonSummaryDto> pokemons = pokemonService.getPokemonsWithDetails(5);

        System.out.println("\n=== FINAL RESPONSE ===");

        for (PokemonSummaryDto pokemon : pokemons) {
            System.out.println("----------------------------------------");
            System.out.println("name      : " + capitalize(pokemon.name()));
            System.out.println("types     : " + joinOrDefault(pokemon.types(), "Sin datos"));
            System.out.println("abilities : " + joinOrDefault(pokemon.abilities(), "Sin datos"));
            System.out.println("stats     : " + joinOrDefault(pokemon.stats(), "Sin datos"));
            System.out.println("height    : " + valueOrDefault(pokemon.height()));
            System.out.println("weight    : " + valueOrDefault(pokemon.weight()));
        }

        System.out.println("----------------------------------------");
    }

    private String joinOrDefault(List<String> list, String defaultValue) {
        return (list == null || list.isEmpty()) ? defaultValue : String.join(", ", list);
    }

    private String valueOrDefault(Integer value) {
        return value == null ? "Sin datos" : value.toString();
    }

    private String capitalize(String value) {
        if (value == null || value.isBlank()) {
            return "";
        }
        return Character.toUpperCase(value.charAt(0)) + value.substring(1);
    }
}