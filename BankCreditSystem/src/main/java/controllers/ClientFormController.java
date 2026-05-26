package controllers;

import database.ClientDAO;
import models.Client;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;


public class ClientFormController {

    @FXML private Label titleLabel;
    @FXML private TextField fullNameField;
    @FXML private TextField passportField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;
    @FXML private TextField birthDateField;
    @FXML private TextField addressField;
    @FXML private Label errorLabel;

    private final ClientDAO clientDAO = new ClientDAO();
    private Client editingClient = null;


    public void setClient(Client client) {
        this.editingClient = client;
        titleLabel.setText("Редактировать клиента");
        fullNameField.setText(client.getFullName());
        passportField.setText(client.getPassport());
        phoneField.setText(client.getPhone());
        emailField.setText(client.getEmail());
        birthDateField.setText(client.getBirthDate());
        addressField.setText(client.getAddress());
    }

    @FXML
    private void handleSave() {
        String fullName = fullNameField.getText().trim();
        String passport = passportField.getText().trim();
        String phone = phoneField.getText().trim();
        String email = emailField.getText().trim();
        String birthDate = birthDateField.getText().trim();
        String address = addressField.getText().trim();


        if (fullName.isEmpty() || passport.isEmpty()) {
            errorLabel.setText("ФИО и Паспорт обязательны");
            return;
        }


        if (!birthDate.isEmpty()) {
            try {
                java.time.LocalDate.parse(birthDate);
            } catch (Exception e) {
                errorLabel.setText("Дата должна быть в формате ГГГГ-ММ-ДД");
                return;
            }
        }

        try {
            if (editingClient == null) {

                Client client = new Client(fullName, passport, phone, email, birthDate, address);
                clientDAO.insert(client);
            } else {

                editingClient.setFullName(fullName);
                editingClient.setPassport(passport);
                editingClient.setPhone(phone);
                editingClient.setEmail(email);
                editingClient.setBirthDate(birthDate);
                editingClient.setAddress(address);
                clientDAO.update(editingClient);
            }


            Stage stage = (Stage) fullNameField.getScene().getWindow();
            stage.close();

        } catch (Exception e) {

            if (e.getMessage() != null && e.getMessage().contains("unique") ||
                e.getMessage() != null && e.getMessage().contains("duplicate")) {
                errorLabel.setText("Клиент с таким паспортом уже существует");
            } else {
                errorLabel.setText("Ошибка сохранения: " + e.getMessage());
            }
        }
    }

    @FXML
    private void handleCancel() {
        Stage stage = (Stage) fullNameField.getScene().getWindow();
        stage.close();
    }
}
