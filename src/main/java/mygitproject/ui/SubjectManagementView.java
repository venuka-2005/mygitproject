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
import mygitproject.Subject;
import mygitproject.service.SubjectService;

public class SubjectManagementView {

    private static final SubjectService subjectService = new SubjectService();
    private static final ObservableList<Subject> subjectList = FXCollections.observableArrayList();

    public static void show(Stage stage) {
        Label titleLabel = new Label("Subject Management");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField subjectIdField = new TextField();
        subjectIdField.setPromptText("Subject ID");
        subjectIdField.setEditable(false);

        TextField subjectCodeField = new TextField();
        subjectCodeField.setPromptText("Subject Code");

        TextField subjectNameField = new TextField();
        subjectNameField.setPromptText("Subject Name");

        TextField courseIdField = new TextField();
        courseIdField.setPromptText("Course ID");

        Button addButton = new Button("Add");
        Button updateButton = new Button("Update");
        Button deleteButton = new Button("Delete");
        Button clearButton = new Button("Clear");
        Button backButton = new Button("Back");

        TableView<Subject> tableView = new TableView<>();

        TableColumn<Subject, Integer> idColumn = new TableColumn<>("Subject ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("subjectId"));

        TableColumn<Subject, String> codeColumn = new TableColumn<>("Subject Code");
        codeColumn.setCellValueFactory(new PropertyValueFactory<>("subjectCode"));

        TableColumn<Subject, String> nameColumn = new TableColumn<>("Subject Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("subjectName"));

        TableColumn<Subject, Integer> courseColumn = new TableColumn<>("Course ID");
        courseColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));

        tableView.getColumns().addAll(idColumn, codeColumn, nameColumn, courseColumn);
        tableView.setItems(subjectList);

        loadSubjects();

        tableView.setOnMouseClicked(event -> {
            Subject selectedSubject = tableView.getSelectionModel().getSelectedItem();

            if (selectedSubject != null) {
                subjectIdField.setText(String.valueOf(selectedSubject.getSubjectId()));
                subjectCodeField.setText(selectedSubject.getSubjectCode());
                subjectNameField.setText(selectedSubject.getSubjectName());
                courseIdField.setText(String.valueOf(selectedSubject.getCourseId()));
            }
        });

        addButton.setOnAction(event -> {
            try {
                Subject subject = new Subject();
                subject.setSubjectCode(subjectCodeField.getText());
                subject.setSubjectName(subjectNameField.getText());
                subject.setCourseId(Integer.parseInt(courseIdField.getText()));

                if (subjectService.addSubject(subject)) {
                    showAlert("Success", "Subject added successfully.");
                    clearFields(subjectIdField, subjectCodeField, subjectNameField, courseIdField);
                    loadSubjects();
                } else {
                    showAlert("Error", "Failed to add subject.");
                }

            } catch (NumberFormatException e) {
                showAlert("Error", "Course ID must be a number.");
            }
        });

        updateButton.setOnAction(event -> {
            if (subjectIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a subject to update.");
                return;
            }

            try {
                Subject subject = new Subject();
                subject.setSubjectId(Integer.parseInt(subjectIdField.getText()));
                subject.setSubjectCode(subjectCodeField.getText());
                subject.setSubjectName(subjectNameField.getText());
                subject.setCourseId(Integer.parseInt(courseIdField.getText()));

                if (subjectService.updateSubject(subject)) {
                    showAlert("Success", "Subject updated successfully.");
                    clearFields(subjectIdField, subjectCodeField, subjectNameField, courseIdField);
                    loadSubjects();
                } else {
                    showAlert("Error", "Failed to update subject.");
                }

            } catch (NumberFormatException e) {
                showAlert("Error", "Subject ID and Course ID must be numbers.");
            }
        });

        deleteButton.setOnAction(event -> {
            if (subjectIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a subject to delete.");
                return;
            }

            int subjectId = Integer.parseInt(subjectIdField.getText());

            if (subjectService.deleteSubject(subjectId)) {
                showAlert("Success", "Subject deleted successfully.");
                clearFields(subjectIdField, subjectCodeField, subjectNameField, courseIdField);
                loadSubjects();
            } else {
                showAlert("Error", "Failed to delete subject. It may be used by class sessions.");
            }
        });

        clearButton.setOnAction(event -> {
            clearFields(subjectIdField, subjectCodeField, subjectNameField, courseIdField);
        });

        backButton.setOnAction(event -> {
            LoginApp loginApp = new LoginApp();
            loginApp.start(stage);
        });

        GridPane form = new GridPane();
        form.setPadding(new Insets(10));
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("Subject ID:"), 0, 0);
        form.add(subjectIdField, 1, 0);

        form.add(new Label("Subject Code:"), 0, 1);
        form.add(subjectCodeField, 1, 1);

        form.add(new Label("Subject Name:"), 0, 2);
        form.add(subjectNameField, 1, 2);

        form.add(new Label("Course ID:"), 0, 3);
        form.add(courseIdField, 1, 3);

        form.add(addButton, 0, 4);
        form.add(updateButton, 1, 4);
        form.add(deleteButton, 2, 4);
        form.add(clearButton, 3, 4);
        form.add(backButton, 4, 4);

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(titleLabel, form, tableView);

        Scene scene = new Scene(root, 850, 550);
        stage.setTitle("Subject Management");
        stage.setScene(scene);
    }

    private static void loadSubjects() {
        subjectList.clear();

        ArrayList<Subject> subjects = subjectService.getAllSubjects();
        subjectList.addAll(subjects);
    }

    private static void clearFields(TextField subjectIdField,
                                    TextField subjectCodeField,
                                    TextField subjectNameField,
                                    TextField courseIdField) {
        subjectIdField.clear();
        subjectCodeField.clear();
        subjectNameField.clear();
        courseIdField.clear();
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}