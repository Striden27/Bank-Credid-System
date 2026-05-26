package controllers;

import database.ClientDAO;
import database.CreditApplicationDAO;
import models.Client;
import models.CreditApplication;
import services.CreditService;
import utils.Session;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.util.List;

public class ApplicationFormController {

    @FXML private ComboBox<Client> clientBox;
    @FXML private TextField amountField;
    @FXML private TextField rateField;
    @FXML private TextField termField;
    @FXML private TextField purposeField;
    @FXML private Label paymentHint;
    @FXML private Label errorLabel;

    private final ClientDAO clientDAO = new ClientDAO();
    private final CreditApplicationDAO appDAO = new CreditApplicationDAO();

    @FXML
    public void initialize() {

        try {
            List<Client> clients = clientDAO.findAll();
            clientBox.setItems(FXCollections.observableArrayList(clients));

        } catch (Exception e) {
            errorLabel.setText("Не удалось загрузить список клиентов");
        }
    }


    @FXML
    private void handlePreview() {
        try {
            double amount = Double.parseDouble(amountField.getText().trim());
            double rate = Double.parseDouble(rateField.getText().trim());
            int term = Integer.parseInt(termField.getText().trim());

            double monthly = CreditService.calculateMonthlyPayment(amount, rate, term);
            paymentHint.setText(String.format("Ежемесячный платёж: %.2f ₽", monthly));
            errorLabel.setText("");
        } catch (NumberFormatException e) {
            errorLabel.setText("Введите числовые значения для расчёта");
        }
    }

    @FXML
    private void handleSave() {
        Client client = clientBox.getValue();

        if (client == null) {
            errorLabel.setText("Выберите клиента");
            return;
        }

        String amountStr = amountField.getText().trim();
        String rateStr = rateField.getText().trim();
        String termStr = termField.getText().trim();
        String purpose = purposeField.getText().trim();

        if (amountStr.isEmpty() || rateStr.isEmpty() || termStr.isEmpty()) {
            errorLabel.setText("Заполните обязательные поля");
            return;
        }

        try {
            double amount = Double.parseDouble(amountStr);
            double rate = Double.parseDouble(rateStr);
            int term  = Integer.parseInt(termStr);

            if (amount <= 0 || rate <= 0 || term <= 0) {
                errorLabel.setText("Все числа должны быть больше нуля");
                return;
            }

            int employeeId = Session.getInstance().getCurrentEmployee().getId();

            CreditApplication app = new CreditApplication(
                client.getId(), employeeId, amount, rate, term, purpose
            );
            appDAO.insert(app);

            Stage stage = (Stage) amountField.getScene().getWindow();
            stage.close();

        } catch (NumberFormatException e) {
            errorLabel.setText("Сумма, ставка и срок должны быть числами");
        } catch (Exception e) {
            errorLabel.setText("Ошибка сохранения: " + e.getMessage());
        }
    }

    @FXML
    private void handleCancel() {
        Stage stage = (Stage) amountField.getScene().getWindow();
        stage.close();
    }
}
