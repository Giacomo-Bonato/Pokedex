package org.example;

import java.io.IOException;
import java.sql.SQLException;

public class Main {
    static void main() {
        Database database = Database.getInstance();
        API api = new API();

        while (true) {
            String input = IO.readln("Nome o id del Pokémon (scrivi 'esci' per terminare): ")
                    .trim().toLowerCase();

            if (input.equals("esci")) {
                break;
            }
            if (input.isEmpty()) {
                continue;
            }

            try {
                Pokemon pokemon = database.cercaPokemon(input);

                if (pokemon != null) {
                    IO.println("[DB locale] " + pokemon);
                } else {
                    pokemon = api.getPokemon(input);

                    if (pokemon == null) {
                        IO.println("Pokémon non trovato.");
                        continue;
                    }

                    database.inserisciPokemon(pokemon);
                    IO.println("[PokéAPI] " + pokemon);
                }
            } catch (SQLException e) {
                System.err.println("Errore database: " + e.getMessage());
            } catch (IOException | InterruptedException e) {
                System.err.println("Errore di rete: " + e.getMessage());
            }
        }
    }
}