package database;

import models.CreditApplication;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class CreditApplicationDAO {

    public void insert(CreditApplication app) throws SQLException {
        String sql = """
            INSERT INTO credit_applications (client_id, employee_id, amount, interest_rate, term_months, purpose, status)
            VALUES (?, ?, ?, ?, ?, ?, ?)
            """;
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, app.getClientId());
            stmt.setInt(2, app.getEmployeeId());
            stmt.setDouble(3, app.getAmount());
            stmt.setDouble(4, app.getInterestRate());
            stmt.setInt(5, app.getTermMonths());
            stmt.setString(6, app.getPurpose());
            stmt.setString(7, app.getStatus());
            stmt.executeUpdate();
        }
    }

    public void updateStatus(int id, String status) throws SQLException {
        String sql = "UPDATE credit_applications SET status = ?, updated_at = CURRENT_TIMESTAMP WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, status);
            stmt.setInt(2, id);
            stmt.executeUpdate();
        }
    }


    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM credit_applications WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }


    public List<CreditApplication> findAll() throws SQLException {
        String sql = """
            SELECT ca.*,
                   c.full_name  AS client_name,
                   e.full_name  AS employee_name
            FROM credit_applications ca
            JOIN clients   c ON ca.client_id   = c.id
            JOIN employees e ON ca.employee_id = e.id
            ORDER BY ca.created_at DESC
            """;
        return executeQuery(sql, null);
    }


    public List<CreditApplication> findByClient(int clientId) throws SQLException {
        String sql = """
            SELECT ca.*,
                   c.full_name  AS client_name,
                   e.full_name  AS employee_name
            FROM credit_applications ca
            JOIN clients   c ON ca.client_id   = c.id
            JOIN employees e ON ca.employee_id = e.id
            WHERE ca.client_id = ?
            ORDER BY ca.created_at DESC
            """;
        return executeQuery(sql, clientId);
    }


    private List<CreditApplication> executeQuery(String sql, Integer param) throws SQLException {
        List<CreditApplication> list = new ArrayList<>();
        PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql);
        if (param != null) {
            stmt.setInt(1, param);
        }
        ResultSet rs = stmt.executeQuery();
        while (rs.next()) {
            list.add(new CreditApplication(
                rs.getInt("id"),
                rs.getInt("client_id"),
                rs.getInt("employee_id"),
                rs.getDouble("amount"),
                rs.getDouble("interest_rate"),
                rs.getInt("term_months"),
                rs.getString("purpose"),
                rs.getString("status"),
                rs.getString("created_at"),
                rs.getString("client_name"),
                rs.getString("employee_name")
            ));
        }
        return list;
    }
}
