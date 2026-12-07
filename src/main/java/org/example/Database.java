package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class Database {
    private static Database instance;
    private final Connection connection;

    private Database() {
        try {
            connection = DriverManager.getConnection("jdbc:sqlite:database.db");
            creaTabella();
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

    private void creaTabella() throws SQLException {
        String sql = """
        CREATE TABLE IF NOT EXISTS pokedex (
            id INTEGER PRIMARY KEY,
            nome TEXT NOT NULL UNIQUE,
            tipo1 TEXT NOT NULL,
            tipo2 TEXT
        )
        """;
        try (Statement statement = connection.createStatement()) {
            statement.execute(sql);
        }
    }

    /** Cerca per id (se l'input è numerico) oppure per nome. Restituisce null se non trovato. */
    public Pokemon cercaPokemon(String nomeOId) throws SQLException {
        boolean èId = nomeOId.matches("\\d+");
        String query = "SELECT id, nome, tipo1, tipo2 FROM pokedex WHERE "
                + (èId ? "id = ?" : "nome = ?");

        try (PreparedStatement statement = connection.prepareStatement(query)) {
            if (èId) {
                statement.setInt(1, Integer.parseInt(nomeOId));
            } else {
                statement.setString(1, nomeOId);
            }

            try (ResultSet rs = statement.executeQuery()) {
                if (rs.next()) {
                    return new Pokemon(
                            rs.getInt("id"),
                            rs.getString("nome"),
                            rs.getString("tipo1"),
                            rs.getString("tipo2")); // null se assente
                }
            }
        }
        return null;
    }

    public void inserisciPokemon(Pokemon p) throws SQLException {
        String query =  "INSERT OR IGNORE INTO pokedex (id, nome, tipo1, tipo2) VALUES (?, ?, ?, ?)";
        try (PreparedStatement statement = connection.prepareStatement(query)) {
            statement.setInt(1, p.id());
            statement.setString(2, p.nome());
            statement.setString(3, p.tipo1());
            statement.setString(4, p.tipo2()); // null -> NULL nel DB
            statement.executeUpdate();
        }
    }
}