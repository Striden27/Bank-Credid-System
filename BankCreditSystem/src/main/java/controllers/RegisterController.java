package controllers;

import database.EmployeeDAO;
import models.Employee;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class RegisterController {

    @FXML private TextField fullNameField;
    @FXML private TextField loginField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmField;
    @FXML private Label errorLabel;

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    @FXML
    private void handleRegister() {
        String fullName = fullNameField.getText().trim();
        String login = loginField.getText().trim();
        String password = passwordField.getText();
        String confirm = confirmField.getText();

        if (fullName.isEmpty() || login.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Заполните все поля");
            return;
        }

        if (!password.equals(confirm)) {
            errorLabel.setText("Пароли не совпадают");
            return;
        }

        if (password.length() < 4) {
            errorLabel.setText("Пароль должен быть не менее 4 символов");
            return;
        }

        try {
            if (employeeDAO.loginExists(login)) {
                errorLabel.setText("Логин уже занят");
                return;
            }


            Employee emp = new Employee(fullName, login, password, "employee");
            employeeDAO.insert(emp);

            Stage stage = (Stage) loginField.getScene().getWindow();
            stage.close();

        } catch (Exception e) {
            errorLabel.setText("Ошибка: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleCancel() {
        Stage stage = (Stage) loginField.getScene().getWindow();
        stage.close();
    }
}
