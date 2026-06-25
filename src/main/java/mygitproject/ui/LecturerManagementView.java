/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.ui;

import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mygitproject.Lecturer;
import mygitproject.service.LecturerService;

public class LecturerManagementView {

    private static final LecturerService lecturerService = new LecturerService();
    private static final ObservableList<Lecturer> lecturerList = FXCollections.observableArrayList();

    public static void show(Stage stage) {
        Label titleLabel = new Label("Lecturer Management");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField lecturerIdField = new TextField();
        lecturerIdField.setPromptText("Lecturer ID");
        lecturerIdField.setEditable(false);

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");

        TextField userIdField = new TextField();
        userIdField.setPromptText("User ID");

        Button addButton = new Button("Add");
        Button updateButton = new Button("Update");
        Button deleteButton = new Button("Delete");
        Button clearButton = new Button("Clear");
        Button backButton = new Button("Back");

        TableView<Lecturer> tableView = new TableView<>();

        TableColumn<Lecturer, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("lecturerId"));

        TableColumn<Lecturer, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));

        TableColumn<Lecturer, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Lecturer, String> phoneColumn = new TableColumn<>("Phone");
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));

        TableColumn<Lecturer, Integer> userColumn = new TableColumn<>("User ID");
        userColumn.setCellValueFactory(new PropertyValueFactory<>("userId"));

        tableView.getColumns().addAll(idColumn, nameColumn, emailColumn, phoneColumn, userColumn);
        tableView.setItems(lecturerList);

        loadLecturers();

        tableView.setOnMouseClicked(event -> {
            Lecturer lecturer = tableView.getSelectionModel().getSelectedItem();

            if (lecturer != null) {
                lecturerIdField.setText(String.valueOf(lecturer.getLecturerId()));
                nameField.setText(lecturer.getFullName());
                emailField.setText(lecturer.getEmail());
                phoneField.setText(lecturer.getPhone());
                userIdField.setText(String.valueOf(lecturer.getUserId()));
            }
        });

        addButton.setOnAction(event -> {
            try {
                Lecturer lecturer = new Lecturer();
                lecturer.setFullName(nameField.getText());
                lecturer.setEmail(emailField.getText());
                lecturer.setPhone(phoneField.getText());
                lecturer.setUserId(Integer.parseInt(userIdField.getText()));

                if (lecturerService.addLecturer(lecturer)) {
                    showAlert("Success", "Lecturer added successfully.");
                    clearFields(lecturerIdField, nameField, emailField, phoneField, userIdField);
                    loadLecturers();
                } else {
                    showAlert("Error", "Failed to add lecturer.");
                }
            } catch (NumberFormatException e) {
                showAlert("Error", "User ID must be a number.");
            }
        });

        updateButton.setOnAction(event -> {
            if (lecturerIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a lecturer.");
                return;
            }

            try {
                Lecturer lecturer = new Lecturer();
                lecturer.setLecturerId(Integer.parseInt(lecturerIdField.getText()));
                lecturer.setFullName(nameField.getText());
                lecturer.setEmail(emailField.getText());
                lecturer.setPhone(phoneField.getText());
                lecturer.setUserId(Integer.parseInt(userIdField.getText()));

                if (lecturerService.updateLecturer(lecturer)) {
                    showAlert("Success", "Lecturer updated successfully.");
                    clearFields(lecturerIdField, nameField, emailField, phoneField, userIdField);
                    loadLecturers();
                } else {
                    showAlert("Error", "Failed to update lecturer.");
                }
            } catch (NumberFormatException e) {
                showAlert("Error", "Lecturer ID and User ID must be numbers.");
            }
        });

        deleteButton.setOnAction(event -> {
            if (lecturerIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a lecturer.");
                return;
            }

            int lecturerId = Integer.parseInt(lecturerIdField.getText());

            if (lecturerService.deleteLecturer(lecturerId)) {
                showAlert("Success", "Lecturer deleted successfully.");
                clearFields(lecturerIdField, nameField, emailField, phoneField, userIdField);
                loadLecturers();
            } else {
                showAlert("Error", "Failed to delete lecturer. It may be used by class sessions.");
            }
        });

        clearButton.setOnAction(event -> clearFields(lecturerIdField, nameField, emailField, phoneField, userIdField));

        backButton.setOnAction(event -> {
            LoginApp loginApp = new LoginApp();
            loginApp.start(stage);
        });

        GridPane form = new GridPane();
        form.setPadding(new Insets(10));
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("Lecturer ID:"), 0, 0);
        form.add(lecturerIdField, 1, 0);
        form.add(new Label("Full Name:"), 0, 1);
        form.add(nameField, 1, 1);
        form.add(new Label("Email:"), 0, 2);
        form.add(emailField, 1, 2);
        form.add(new Label("Phone:"), 0, 3);
        form.add(phoneField, 1, 3);
        form.add(new Label("User ID:"), 0, 4);
        form.add(userIdField, 1, 4);

        form.add(addButton, 0, 5);
        form.add(updateButton, 1, 5);
        form.add(deleteButton, 2, 5);
        form.add(clearButton, 3, 5);
        form.add(backButton, 4, 5);

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(titleLabel, form, tableView);

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Lecturer Management");
        stage.setScene(scene);
    }

    private static void loadLecturers() {
        lecturerList.clear();
        ArrayList<Lecturer> lecturers = lecturerService.getAllLecturers();
        lecturerList.addAll(lecturers);
    }

    private static void clearFields(TextField lecturerIdField, TextField nameField, TextField emailField,
                                    TextField phoneField, TextField userIdField) {
        lecturerIdField.clear();
        nameField.clear();
        emailField.clear();
        phoneField.clear();
        userIdField.clear();
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
