package org.example;

import java.sql.SQLException;

public class Main {
    static void main() {
        Database database = Database.getInstance();
        String risposta = "si";

        while (!risposta.equals("no")) {
            Pokemon pokemon = new Pokemon();

            IO.println("inserisci in ordine: index, nome, tipo1, tipo2, HP, abilita");
            pokemon.index = Integer.parseInt(IO.readln());
            pokemon.nome = IO.readln();
            pokemon.tipo1 = IO.readln();
            pokemon.tipo2 = IO.readln();
            pokemon.HP = Integer.parseInt(IO.readln());
            pokemon.abilita = IO.readln();

            try {
                if (database.InserisciPokemon(pokemon)) {
                    IO.println("Pokemon inserito correttamente.");
                } else {
                    IO.println("Nessun Pokemon inserito.");
                }
            } catch (SQLException e) {
                System.err.println("Errore durante l'inserimento: " + e.getMessage());
            }

            IO.println("Vuoi continuare? (scrivi no per fermarti)");
            risposta = IO.readln();
        }
    }
}