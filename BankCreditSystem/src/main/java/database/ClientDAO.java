package database;

import models.Client;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class ClientDAO {


    public void insert(Client client) throws SQLException {
        String sql = """
            INSERT INTO clients (full_name, passport, phone, email, birth_date, address)
            VALUES (?, ?, ?, ?, ?, ?)
            """;
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, client.getFullName());
            stmt.setString(2, client.getPassport());
            stmt.setString(3, client.getPhone());
            stmt.setString(4, client.getEmail());

            if (client.getBirthDate() == null || client.getBirthDate().isBlank()) {
                stmt.setNull(5, Types.DATE);
            } else {
                stmt.setDate(5, Date.valueOf(client.getBirthDate()));
            }
            stmt.setString(6, client.getAddress());
            stmt.executeUpdate();
        }
    }


    public void update(Client client) throws SQLException {
        String sql = """
            UPDATE clients
            SET full_name = ?, passport = ?, phone = ?, email = ?, birth_date = ?, address = ?
            WHERE id = ?
            """;
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, client.getFullName());
            stmt.setString(2, client.getPassport());
            stmt.setString(3, client.getPhone());
            stmt.setString(4, client.getEmail());
            if (client.getBirthDate() == null || client.getBirthDate().isBlank()) {
                stmt.setNull(5, Types.DATE);
            } else {
                stmt.setDate(5, Date.valueOf(client.getBirthDate()));
            }
            stmt.setString(6, client.getAddress());
            stmt.setInt(7, client.getId());
            stmt.executeUpdate();
        }
    }


    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM clients WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }

    public List<Client> findAll() throws SQLException {
        List<Client> list = new ArrayList<>();
        String sql = "SELECT * FROM clients ORDER BY full_name";

        try (Statement stmt = DatabaseConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }


    public List<Client> search(String query) throws SQLException {
        List<Client> list = new ArrayList<>();
        String sql = "SELECT * FROM clients WHERE full_name ILIKE ? OR passport ILIKE ? ORDER BY full_name";
        String pattern = "%" + query + "%";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, pattern);
            stmt.setString(2, pattern);
            ResultSet rs = stmt.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        }
        return list;
    }


    private Client mapRow(ResultSet rs) throws SQLException {
        Date bd = rs.getDate("birth_date");
        return new Client(
            rs.getInt("id"),
            rs.getString("full_name"),
            rs.getString("passport"),
            rs.getString("phone"),
            rs.getString("email"),
            bd != null ? bd.toString() : "",
            rs.getString("address")
        );
    }
}
