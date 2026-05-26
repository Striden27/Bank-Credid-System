package database;

import models.Employee;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class EmployeeDAO {


    public Employee findByLoginAndPassword(String login, String password) throws SQLException {
        String sql = "SELECT * FROM employees WHERE login = ? AND password = ?";

        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, login);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {

                return new Employee(
                    rs.getInt("id"),
                    rs.getString("full_name"),
                    rs.getString("login"),
                    rs.getString("password"),
                    rs.getString("role")
                );
            }
        }
        return null; // не нашли
    }


    public boolean loginExists(String login) throws SQLException {
        String sql = "SELECT COUNT(*) FROM employees WHERE login = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, login);
            ResultSet rs = stmt.executeQuery();
            rs.next();
            return rs.getInt(1) > 0; // если больше 0 — логин занят
        }
    }


    public void insert(Employee emp) throws SQLException {
        String sql = "INSERT INTO employees (full_name, login, password, role) VALUES (?, ?, ?, ?)";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setString(1, emp.getFullName());
            stmt.setString(2, emp.getLogin());
            stmt.setString(3, emp.getPassword());
            stmt.setString(4, emp.getRole());
            stmt.executeUpdate();
        }
    }


    public List<Employee> findAll() throws SQLException {
        List<Employee> list = new ArrayList<>();
        String sql = "SELECT * FROM employees ORDER BY id";

        try (Statement stmt = DatabaseConnection.getConnection().createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(new Employee(
                    rs.getInt("id"),
                    rs.getString("full_name"),
                    rs.getString("login"),
                    rs.getString("password"),
                    rs.getString("role")
                ));
            }
        }
        return list;
    }


    public void delete(int id) throws SQLException {
        String sql = "DELETE FROM employees WHERE id = ?";
        try (PreparedStatement stmt = DatabaseConnection.getConnection().prepareStatement(sql)) {
            stmt.setInt(1, id);
            stmt.executeUpdate();
        }
    }
}
