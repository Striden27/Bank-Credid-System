package controllers;

import database.ClientDAO;
import database.CreditApplicationDAO;
import models.Client;
import models.CreditApplication;
import services.CreditService;
import utils.SceneManager;
import utils.Session;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.List;

public class MainController {

    @FXML private Label userLabel;

    @FXML private TableView<Client>  clientTable;
    @FXML private TextField clientSearchField;
    @FXML private TableColumn<Client, String> colClientId;
    @FXML private TableColumn<Client, String> colClientName;
    @FXML private TableColumn<Client, String> colClientPassport;
    @FXML private TableColumn<Client, String> colClientPhone;
    @FXML private TableColumn<Client, String> colClientEmail;
    @FXML private TableColumn<Client, String> colClientBirth;

    @FXML private TableView<CreditApplication> applicationTable;
    @FXML private ComboBox<String> statusFilterBox;
    @FXML private TableColumn<CreditApplication, String> colAppId;
    @FXML private TableColumn<CreditApplication, String> colAppClient;
    @FXML private TableColumn<CreditApplication, String> colAppAmount;
    @FXML private TableColumn<CreditApplication, String> colAppRate;
    @FXML private TableColumn<CreditApplication, String> colAppTerm;
    @FXML private TableColumn<CreditApplication, String> colAppPurpose;
    @FXML private TableColumn<CreditApplication, String> colAppStatus;
    @FXML private TableColumn<CreditApplication, String> colAppEmployee;


    @FXML private TextField calcAmount;
    @FXML private TextField calcRate;
    @FXML private TextField calcTerm;
    @FXML private Label calcResult;

    private final ClientDAO clientDAO = new ClientDAO();
    private final CreditApplicationDAO appDAO = new CreditApplicationDAO();

    private ObservableList<Client> clientData = FXCollections.observableArrayList();
    private ObservableList<CreditApplication> appData    = FXCollections.observableArrayList();


    @FXML
    public void initialize() {
        userLabel.setText("Сотрудник: " + Session.getInstance().getCurrentEmployee().getFullName());

        setupClientTable();
        setupApplicationTable();
        setupStatusFilter();
        loadClients();
        loadApplications();
    }


    private void setupClientTable() {
        colClientId.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getId())));
        colClientName.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getFullName()));
        colClientPassport.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getPassport()));
        colClientPhone.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getPhone()));
        colClientEmail.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEmail()));
        colClientBirth.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getBirthDate()));

        clientTable.setItems(clientData);
    }

    private void setupApplicationTable() {
        colAppId.setCellValueFactory(cell -> new SimpleStringProperty(String.valueOf(cell.getValue().getId())));
        colAppClient.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getClientName()));
        colAppAmount.setCellValueFactory(cell -> new SimpleStringProperty(
                String.format("%.2f ₽", cell.getValue().getAmount())));
        colAppRate.setCellValueFactory(cell -> new SimpleStringProperty(
                cell.getValue().getInterestRate() + "%"));
        colAppTerm.setCellValueFactory(cell -> new SimpleStringProperty(
                cell.getValue().getTermMonths() + " мес."));
        colAppPurpose.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getPurpose()));
        colAppStatus.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getStatusRu()));
        colAppEmployee.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getEmployeeName()));

        applicationTable.setItems(appData);
    }

    private void setupStatusFilter() {
        statusFilterBox.setItems(FXCollections.observableArrayList(
            "Все", "Новая", "Одобрена", "Отклонена", "Выдан"
        ));
        statusFilterBox.setValue("Все");
    }


    private void loadClients() {
        try {
            clientData.setAll(clientDAO.findAll());
        } catch (Exception e) {
            showError("Ошибка загрузки клиентов: " + e.getMessage());
        }
    }

    private void loadApplications() {
        try {
            appData.setAll(appDAO.findAll());
        } catch (Exception e) {
            showError("Ошибка загрузки заявок: " + e.getMessage());
        }
    }



    @FXML
    private void handleClientSearch() {
        String query = clientSearchField.getText().trim();
        if (query.isEmpty()) {
            loadClients();
            return;
        }
        try {
            clientData.setAll(clientDAO.search(query));
        } catch (Exception e) {
            showError("Ошибка поиска: " + e.getMessage());
        }
    }

    @FXML
    private void handleClientReset() {
        clientSearchField.clear();
        loadClients();
    }

    @FXML
    private void handleAddClient() {
        try {
            SceneManager.openModal("/views/client_form.fxml", "Добавить клиента");
            loadClients();
        } catch (Exception e) {
            showError("Ошибка открытия формы: " + e.getMessage());
        }
    }

    @FXML
    private void handleEditClient() {
        Client selected = clientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Выберите клиента в таблице");
            return;
        }
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(
                getClass().getResource("/views/client_form.fxml"));
            javafx.scene.Parent root = loader.load();
            ClientFormController ctrl = loader.getController();
            ctrl.setClient(selected);

            Stage stage = new Stage();
            stage.setTitle("Редактировать клиента");
            stage.setScene(new javafx.scene.Scene(root));
            stage.initModality(javafx.stage.Modality.APPLICATION_MODAL);
            stage.showAndWait();

            loadClients();
        } catch (Exception e) {
            showError("Ошибка: " + e.getMessage());
        }
    }

    @FXML
    private void handleDeleteClient() {
        Client selected = clientTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Выберите клиента в таблице");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Подтверждение");
        confirm.setContentText("Удалить клиента " + selected.getFullName() + "?\nВсе его заявки тоже будут удалены.");
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.OK) {
                try {
                    clientDAO.delete(selected.getId());
                    loadClients();
                    loadApplications();
                } catch (Exception e) {
                    showError("Ошибка удаления: " + e.getMessage());
                }
            }
        });
    }

    @FXML
    private void handleStatusFilter() {
        String filter = statusFilterBox.getValue();
        if ("Все".equals(filter)) {
            loadApplications();
            return;
        }
        String statusCode = switch (filter) {
            case "Новая"     -> "new";
            case "Одобрена"  -> "approved";
            case "Отклонена" -> "rejected";
            case "Выдан"     -> "issued";
            default          -> "";
        };

        try {
            List<CreditApplication> all = appDAO.findAll();
            appData.setAll(all.stream()
                .filter(a -> statusCode.equals(a.getStatus()))
                .toList());
        } catch (Exception e) {
            showError("Ошибка фильтрации: " + e.getMessage());
        }
    }

    @FXML
    private void handleAddApplication() {
        try {
            SceneManager.openModal("/views/application_form.fxml", "Новая заявка");
            loadApplications();
        } catch (Exception e) {
            showError("Ошибка открытия формы: " + e.getMessage());
        }
    }

    @FXML
    private void handleChangeStatus() {
        CreditApplication selected = applicationTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Выберите заявку в таблице");
            return;
        }


        ChoiceDialog<String> dialog = new ChoiceDialog<>(
            selected.getStatusRu(),
            "Новая", "Одобрена", "Отклонена", "Выдан"
        );
        dialog.setTitle("Изменить статус");
        dialog.setHeaderText("Заявка №" + selected.getId());
        dialog.setContentText("Выберите новый статус:");

        dialog.showAndWait().ifPresent(choice -> {
            String newCode = switch (choice) {
                case "Новая"     -> "new";
                case "Одобрена"  -> "approved";
                case "Отклонена" -> "rejected";
                case "Выдан"     -> "issued";
                default          -> selected.getStatus();
            };
            try {
                appDAO.updateStatus(selected.getId(), newCode);
                loadApplications();
            } catch (Exception e) {
                showError("Ошибка обновления статуса: " + e.getMessage());
            }
        });
    }

    @FXML
    private void handleDeleteApplication() {
        CreditApplication selected = applicationTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showAlert("Выберите заявку в таблице");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Подтверждение");
        confirm.setContentText("Удалить заявку №" + selected.getId() + "?");
        confirm.showAndWait().ifPresent(btn -> {
            if (btn == ButtonType.OK) {
                try {
                    appDAO.delete(selected.getId());
                    loadApplications();
                } catch (Exception e) {
                    showError("Ошибка удаления: " + e.getMessage());
                }
            }
        });
    }


    @FXML
    private void handleCalculate() {
        try {
            double amount = Double.parseDouble(calcAmount.getText().trim());
            double rate = Double.parseDouble(calcRate.getText().trim());
            int    term = Integer.parseInt(calcTerm.getText().trim());

            double monthly    = CreditService.calculateMonthlyPayment(amount, rate, term);
            double overpayment = CreditService.calculateOverpayment(monthly, term, amount);
            double total      = monthly * term;

            calcResult.setText(String.format(
                "Ежемесячный платёж: %.2f ₽%nОбщая выплата: %.2f ₽%nПереплата: %.2f ₽",
                monthly, total, overpayment
            ));
        } catch (NumberFormatException e) {
            calcResult.setText("Введите корректные числовые значения");
        }
    }


    @FXML
    private void handleLogout() {
        Session.getInstance().logout();
        try {
            Stage stage = (Stage) userLabel.getScene().getWindow();
            SceneManager.switchScene(stage, "/views/login.fxml", "Вход в систему");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Ошибка");
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Внимание");
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
