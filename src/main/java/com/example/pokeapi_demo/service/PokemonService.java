package com.example.pokeapi_demo.service;

import com.example.pokeapi_demo.dto.NamedApiResourceDto;
import com.example.pokeapi_demo.dto.PokemonDetailDto;
import com.example.pokeapi_demo.dto.PokemonListResponseDto;
import com.example.pokeapi_demo.dto.PokemonSummaryDto;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.List;

@Service
public class PokemonService {

    private static final boolean DEBUG_API = true;

    private final RestClient restClient;

    public PokemonService(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<PokemonSummaryDto> getPokemonsWithDetails(int limit) {

        /*
        String rawListResponse = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/pokemon")
                        .queryParam("limit", limit)
                        .build())
                .retrieve()
                .body(String.class);

        try {
            Path debugDir = Paths.get("debug-json");
            Files.createDirectories(debugDir);

            Path filePath = debugDir.resolve("list.json");
            Files.writeString(filePath, rawListResponse);
            
        } catch (IOException e) {
            System.err.println("No se pudo guardar el JSON del listado: " + e.getMessage());
        }
        */

        PokemonListResponseDto listResponse = restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/pokemon")
                        .queryParam("limit", limit)
                        .build())
                .retrieve()
                .body(PokemonListResponseDto.class);

        if (listResponse == null || listResponse.results() == null) {
            return Collections.emptyList();
        }

        return listResponse.results().stream()
                .map(this::fetchPokemonDetail)
                .toList();
    }

    private PokemonSummaryDto fetchPokemonDetail(NamedApiResourceDto pokemonResource) {
        try {

            /*
            String rawDetailResponse = restClient.get()
                    .uri(pokemonResource.url())
                    .retrieve()
                    .body(String.class);

            try {
                Path debugDir = Paths.get("debug-json");
                Files.createDirectories(debugDir);

                Path filePath = debugDir.resolve("detail-" + pokemonResource.name().toLowerCase() + ".json");
                Files.writeString(filePath, rawDetailResponse);

            } catch (IOException e) {
                System.err.println("No se pudo guardar el JSON de " + pokemonResource.name() + ": " + e.getMessage());
            }
            */

            PokemonDetailDto detail = restClient.get()
                    .uri(pokemonResource.url())
                    .retrieve()
                    .body(PokemonDetailDto.class);

            if (detail == null) {
                return buildFallback(pokemonResource.name());
            }

            List<String> types = detail.types() == null
                    ? List.of()
                    : detail.types().stream()
                    .map(PokemonDetailDto.PokemonTypeSlotDto::type)
                    .map(NamedApiResourceDto::name)
                    .toList();

            List<String> abilities = detail.abilities() == null
                    ? List.of()
                    : detail.abilities().stream()
                    .map(PokemonDetailDto.PokemonAbilitySlotDto::ability)
                    .map(NamedApiResourceDto::name)
                    .toList();

            List<String> stats = detail.stats() == null
                    ? List.of()
                    : detail.stats().stream()
                    .map(stat -> stat.stat().name() + ": " + stat.base_stat())
                    .toList();

            return new PokemonSummaryDto(
                    detail.name(),
                    types,
                    abilities,
                    stats,
                    detail.height(),
                    detail.weight()
            );

        } catch (RestClientException ex) {
            System.err.println("Error consultando detalle de " + pokemonResource.name() + ": " + ex.getMessage());
            return buildFallback(pokemonResource.name());
        }
    }

    private PokemonSummaryDto buildFallback(String name) {
        return new PokemonSummaryDto(
                name,
                List.of(),
                List.of(),
                List.of(),
                null,
                null
        );
    }
}