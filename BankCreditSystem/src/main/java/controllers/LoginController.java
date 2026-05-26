package controllers;

import database.EmployeeDAO;
import models.Employee;
import utils.SceneManager;
import utils.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML private TextField loginField;
    @FXML private PasswordField passwordField;
    @FXML private Label errorLabel;

    private final EmployeeDAO employeeDAO = new EmployeeDAO();

    @FXML
    private void handleLogin() {
        String login    = loginField.getText().trim();
        String password = passwordField.getText();

        if (login.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Заполните все поля");
            return;
        }

        try {
            Employee emp = employeeDAO.findByLoginAndPassword(login, password);

            if (emp == null) {
                errorLabel.setText("Неверный логин или пароль");
            } else {
                Session.getInstance().setCurrentEmployee(emp);

                Stage stage = (Stage) loginField.getScene().getWindow();
                SceneManager.switchScene(stage, "/views/main.fxml", "Кредитный отдел — Главная");
            }
        } catch (Exception e) {
            errorLabel.setText("Ошибка подключения к БД: " + e.getMessage());
            e.printStackTrace();
        }
    }

    @FXML
    private void handleRegister() {
        try {
            SceneManager.openModal("/views/register.fxml", "Регистрация");
        } catch (Exception e) {
            errorLabel.setText("Не удалось открыть форму регистрации");
            e.printStackTrace();
        }
    }
}
