package org.example;

import com.google.gson.Gson;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class API {
    private final HttpClient client = HttpClient.newHttpClient();
    private final Gson gson = new Gson();
    private final String baseURL = "https://pokeapi.co/api/v2/";

    public Pokemon getPokemon(String nomeOId) throws IOException, InterruptedException {
        HttpRequest request = HttpRequest.newBuilder()
                .GET()
                .uri(URI.create(baseURL + "pokemon/" + nomeOId))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() == 404) {
            return null;
        }
        if (response.statusCode() != 200) {
            throw new IOException("Errore HTTP " + response.statusCode());
        }

        PokemonResponse dto = gson.fromJson(response.body(), PokemonResponse.class);

        String tipo1 = dto.types().get(0).type().name();
        String tipo2 = dto.types().size() > 1 ? dto.types().get(1).type().name() : null;

        return new Pokemon(dto.id(), dto.name(), tipo1, tipo2);
    }
}