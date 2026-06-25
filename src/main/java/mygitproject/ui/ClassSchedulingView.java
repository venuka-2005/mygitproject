/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.ui;

import java.sql.Date;
import java.sql.Time;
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
import mygitproject.ClassSession;
import mygitproject.service.ClassSessionService;

public class ClassSchedulingView {

    private static final ClassSessionService classSessionService = new ClassSessionService();
    private static final ObservableList<ClassSession> classSessionList = FXCollections.observableArrayList();

    public static void show(Stage stage) {
        Label titleLabel = new Label("Class Scheduling");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField classIdField = new TextField();
        classIdField.setPromptText("Class ID");
        classIdField.setEditable(false);

        TextField courseIdField = new TextField();
        courseIdField.setPromptText("Course ID");

        TextField subjectIdField = new TextField();
        subjectIdField.setPromptText("Subject ID");

        TextField lecturerIdField = new TextField();
        lecturerIdField.setPromptText("Lecturer ID");

        DatePicker classDatePicker = new DatePicker();

        TextField startTimeField = new TextField();
        startTimeField.setPromptText("09:00:00");

        TextField endTimeField = new TextField();
        endTimeField.setPromptText("11:00:00");

        TextField locationField = new TextField();
        locationField.setPromptText("Location");

        Button addButton = new Button("Add");
        Button updateButton = new Button("Update");
        Button deleteButton = new Button("Delete");
        Button clearButton = new Button("Clear");
        Button backButton = new Button("Back");

        TableView<ClassSession> tableView = new TableView<>();

        TableColumn<ClassSession, Integer> classIdColumn = new TableColumn<>("Class ID");
        classIdColumn.setCellValueFactory(new PropertyValueFactory<>("classId"));

        TableColumn<ClassSession, Integer> courseIdColumn = new TableColumn<>("Course ID");
        courseIdColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));

        TableColumn<ClassSession, Integer> subjectIdColumn = new TableColumn<>("Subject ID");
        subjectIdColumn.setCellValueFactory(new PropertyValueFactory<>("subjectId"));

        TableColumn<ClassSession, Integer> lecturerColumn = new TableColumn<>("Lecturer ID");
        lecturerColumn.setCellValueFactory(new PropertyValueFactory<>("lecturerId"));

        TableColumn<ClassSession, Date> dateColumn = new TableColumn<>("Date");
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("classDate"));

        TableColumn<ClassSession, Time> startColumn = new TableColumn<>("Start");
        startColumn.setCellValueFactory(new PropertyValueFactory<>("startTime"));

        TableColumn<ClassSession, Time> endColumn = new TableColumn<>("End");
        endColumn.setCellValueFactory(new PropertyValueFactory<>("endTime"));

        TableColumn<ClassSession, String> locationColumn = new TableColumn<>("Location");
        locationColumn.setCellValueFactory(new PropertyValueFactory<>("location"));

        tableView.getColumns().addAll(classIdColumn, courseIdColumn, subjectIdColumn, lecturerColumn,
                dateColumn, startColumn, endColumn, locationColumn);

        tableView.setItems(classSessionList);
        loadClassSessions();

        tableView.setOnMouseClicked(event -> {
            ClassSession session = tableView.getSelectionModel().getSelectedItem();

            if (session != null) {
                classIdField.setText(String.valueOf(session.getClassId()));
                courseIdField.setText(String.valueOf(session.getCourseId()));
                subjectIdField.setText(String.valueOf(session.getSubjectId()));
                lecturerIdField.setText(String.valueOf(session.getLecturerId()));
                classDatePicker.setValue(session.getClassDate().toLocalDate());
                startTimeField.setText(session.getStartTime().toString());
                endTimeField.setText(session.getEndTime().toString());
                locationField.setText(session.getLocation());
            }
        });

        addButton.setOnAction(event -> {
            try {
                ClassSession session = new ClassSession();
                session.setCourseId(Integer.parseInt(courseIdField.getText()));
                session.setSubjectId(Integer.parseInt(subjectIdField.getText()));
                session.setLecturerId(Integer.parseInt(lecturerIdField.getText()));
                session.setClassDate(Date.valueOf(classDatePicker.getValue()));
                session.setStartTime(Time.valueOf(startTimeField.getText()));
                session.setEndTime(Time.valueOf(endTimeField.getText()));
                session.setLocation(locationField.getText());

                if (classSessionService.addClassSession(session)) {
                    showAlert("Success", "Class session added successfully.");
                    loadClassSessions();
                    clearFields(classIdField, courseIdField, subjectIdField, lecturerIdField,
                            startTimeField, endTimeField, locationField);
                    classDatePicker.setValue(null);
                } else {
                    showAlert("Error", "Failed to add class session.");
                }
            } catch (Exception e) {
                showAlert("Error", "Check values. Time format must be HH:MM:SS.");
            }
        });

        updateButton.setOnAction(event -> {
            if (classIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a class session.");
                return;
            }

            try {
                ClassSession session = new ClassSession();
                session.setClassId(Integer.parseInt(classIdField.getText()));
                session.setCourseId(Integer.parseInt(courseIdField.getText()));
                session.setSubjectId(Integer.parseInt(subjectIdField.getText()));
                session.setLecturerId(Integer.parseInt(lecturerIdField.getText()));
                session.setClassDate(Date.valueOf(classDatePicker.getValue()));
                session.setStartTime(Time.valueOf(startTimeField.getText()));
                session.setEndTime(Time.valueOf(endTimeField.getText()));
                session.setLocation(locationField.getText());

                if (classSessionService.updateClassSession(session)) {
                    showAlert("Success", "Class session updated successfully.");
                    loadClassSessions();
                } else {
                    showAlert("Error", "Failed to update class session.");
                }
            } catch (Exception e) {
                showAlert("Error", "Check values. Time format must be HH:MM:SS.");
            }
        });

        deleteButton.setOnAction(event -> {
            if (classIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a class session.");
                return;
            }

            int classId = Integer.parseInt(classIdField.getText());

            if (classSessionService.deleteClassSession(classId)) {
                showAlert("Success", "Class session deleted successfully.");
                loadClassSessions();
            } else {
                showAlert("Error", "Failed to delete class session.");
            }
        });

        clearButton.setOnAction(event -> {
            clearFields(classIdField, courseIdField, subjectIdField, lecturerIdField,
                    startTimeField, endTimeField, locationField);
            classDatePicker.setValue(null);
        });

        backButton.setOnAction(event -> {
            LoginApp loginApp = new LoginApp();
            loginApp.start(stage);
        });

        GridPane form = new GridPane();
        form.setPadding(new Insets(10));
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("Class ID:"), 0, 0);
        form.add(classIdField, 1, 0);
        form.add(new Label("Course ID:"), 0, 1);
        form.add(courseIdField, 1, 1);
        form.add(new Label("Subject ID:"), 0, 2);
        form.add(subjectIdField, 1, 2);
        form.add(new Label("Lecturer ID:"), 0, 3);
        form.add(lecturerIdField, 1, 3);
        form.add(new Label("Date:"), 0, 4);
        form.add(classDatePicker, 1, 4);
        form.add(new Label("Start Time:"), 0, 5);
        form.add(startTimeField, 1, 5);
        form.add(new Label("End Time:"), 0, 6);
        form.add(endTimeField, 1, 6);
        form.add(new Label("Location:"), 0, 7);
        form.add(locationField, 1, 7);

        form.add(addButton, 0, 8);
        form.add(updateButton, 1, 8);
        form.add(deleteButton, 2, 8);
        form.add(clearButton, 3, 8);
        form.add(backButton, 4, 8);

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(titleLabel, form, tableView);

        Scene scene = new Scene(root, 1000, 650);
        stage.setTitle("Class Scheduling");
        stage.setScene(scene);
    }

    private static void loadClassSessions() {
        classSessionList.clear();
        ArrayList<ClassSession> sessions = classSessionService.getAllClassSessions();
        classSessionList.addAll(sessions);
    }

    private static void clearFields(TextField classIdField, TextField courseIdField, TextField subjectIdField,
                                    TextField lecturerIdField, TextField startTimeField,
                                    TextField endTimeField, TextField locationField) {
        classIdField.clear();
        courseIdField.clear();
        subjectIdField.clear();
        lecturerIdField.clear();
        startTimeField.clear();
        endTimeField.clear();
        locationField.clear();
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
