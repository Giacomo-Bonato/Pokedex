package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.PreparedStatement;


public class Database {
    private static Database instance;
    private final Connection connection;


    private Database(){
        try {
            connection = DriverManager.getConnection("jdbc:sqlite:database.db");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }



    public static Database getInstance() {
        if (instance == null) {
            instance = new Database();
        }
        return instance;
    }

    public boolean InserisciPokemon(Pokemon pokemon) throws SQLException {
        if (!connection.isValid(5)) {
            throw new SQLException("Connessione al database persa");
        }

        String query = "INSERT INTO pokemon (\"index\", nome, tipo1, tipo2, HP, abilita) VALUES (?, ?, ?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, pokemon.index);
            statement.setString(2, pokemon.nome);
            statement.setString(3, pokemon.tipo1);
            statement.setString(4, pokemon.tipo2);
            statement.setInt(5, pokemon.HP);
            statement.setString(6, pokemon.abilita);
            return statement.executeUpdate() == 1;
        }
    }

}