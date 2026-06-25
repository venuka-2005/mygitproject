/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.ui;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mygitproject.Attendance;
import mygitproject.service.AttendanceService;

public class AttendanceMarkingView {

    private static final AttendanceService attendanceService = new AttendanceService();

    public static void show(Stage stage) {
        Label titleLabel = new Label("Attendance Marking");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField classIdField = new TextField();
        classIdField.setPromptText("Class ID");

        TextField studentIdField = new TextField();
        studentIdField.setPromptText("Student ID");

        ComboBox<String> statusComboBox = new ComboBox<>();
        statusComboBox.getItems().addAll("PRESENT", "ABSENT", "LATE");
        statusComboBox.setPromptText("Select Status");

        TextField remarksField = new TextField();
        remarksField.setPromptText("Remarks");

        Button markButton = new Button("Mark Attendance");
        Button clearButton = new Button("Clear");
        Button backButton = new Button("Back");

        markButton.setOnAction(event -> {
            try {
                if (statusComboBox.getValue() == null) {
                    showAlert("Error", "Please select attendance status.");
                    return;
                }

                Attendance attendance = new Attendance();
                attendance.setClassId(Integer.parseInt(classIdField.getText()));
                attendance.setStudentId(Integer.parseInt(studentIdField.getText()));
                attendance.setStatus(statusComboBox.getValue());
                attendance.setRemarks(remarksField.getText());

                boolean result = attendanceService.markAttendance(attendance);

                if (result) {
                    showAlert("Success", "Attendance marked successfully.");
                    classIdField.clear();
                    studentIdField.clear();
                    statusComboBox.setValue(null);
                    remarksField.clear();
                } else {
                    showAlert("Error", "Failed to mark attendance.");
                }

            } catch (NumberFormatException e) {
                showAlert("Error", "Class ID and Student ID must be numbers.");
            }
        });

        clearButton.setOnAction(event -> {
            classIdField.clear();
            studentIdField.clear();
            statusComboBox.setValue(null);
            remarksField.clear();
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

        form.add(new Label("Student ID:"), 0, 1);
        form.add(studentIdField, 1, 1);

        form.add(new Label("Status:"), 0, 2);
        form.add(statusComboBox, 1, 2);

        form.add(new Label("Remarks:"), 0, 3);
        form.add(remarksField, 1, 3);

        form.add(markButton, 0, 4);
        form.add(clearButton, 1, 4);
        form.add(backButton, 2, 4);

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(titleLabel, form);

        Scene scene = new Scene(root, 600, 350);
        stage.setTitle("Attendance Marking");
        stage.setScene(scene);
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
