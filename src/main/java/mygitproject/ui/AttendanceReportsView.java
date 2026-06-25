/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.ui;

import java.sql.Date;
import java.util.ArrayList;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mygitproject.Attendance;
import mygitproject.service.AttendanceService;

public class AttendanceReportsView {

    private static final AttendanceService attendanceService = new AttendanceService();
    private static final ObservableList<Attendance> attendanceList = FXCollections.observableArrayList();

    public static void show(Stage stage) {
        Label titleLabel = new Label("Attendance Reports");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField studentIdField = new TextField();
        studentIdField.setPromptText("Student ID");

        TextField subjectIdField = new TextField();
        subjectIdField.setPromptText("Subject ID");

        DatePicker startDatePicker = new DatePicker();
        DatePicker endDatePicker = new DatePicker();

        Button allButton = new Button("All");
        Button studentButton = new Button("By Student");
        Button subjectButton = new Button("By Subject");
        Button dateButton = new Button("By Date Range");
        Button backButton = new Button("Back");

        TableView<Attendance> tableView = new TableView<>();

        TableColumn<Attendance, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("attendanceId"));

        TableColumn<Attendance, Integer> classColumn = new TableColumn<>("Class ID");
        classColumn.setCellValueFactory(new PropertyValueFactory<>("classId"));

        TableColumn<Attendance, Integer> studentColumn = new TableColumn<>("Student ID");
        studentColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));

        TableColumn<Attendance, String> statusColumn = new TableColumn<>("Status");
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));

        TableColumn<Attendance, String> remarksColumn = new TableColumn<>("Remarks");
        remarksColumn.setCellValueFactory(new PropertyValueFactory<>("remarks"));

        tableView.getColumns().addAll(idColumn, classColumn, studentColumn, statusColumn, remarksColumn);
        tableView.setItems(attendanceList);

        allButton.setOnAction(e -> {
            attendanceList.clear();
            attendanceList.addAll(attendanceService.getAllAttendance());
        });

        studentButton.setOnAction(e -> {
            try {
                int studentId = Integer.parseInt(studentIdField.getText());
                attendanceList.clear();
                attendanceList.addAll(attendanceService.getAttendanceByStudent(studentId));
            } catch (NumberFormatException ex) {
                showAlert("Error", "Student ID must be a number.");
            }
        });

        subjectButton.setOnAction(e -> {
            try {
                int subjectId = Integer.parseInt(subjectIdField.getText());
                attendanceList.clear();
                attendanceList.addAll(attendanceService.getAttendanceBySubject(subjectId));
            } catch (NumberFormatException ex) {
                showAlert("Error", "Subject ID must be a number.");
            }
        });

        dateButton.setOnAction(e -> {
            if (startDatePicker.getValue() == null || endDatePicker.getValue() == null) {
                showAlert("Error", "Please select start and end dates.");
                return;
            }

            Date startDate = Date.valueOf(startDatePicker.getValue());
            Date endDate = Date.valueOf(endDatePicker.getValue());

            ArrayList<Attendance> records = attendanceService.getAttendanceByDateRange(startDate, endDate);
            attendanceList.clear();
            attendanceList.addAll(records);
        });

        backButton.setOnAction(e -> {
            LoginApp loginApp = new LoginApp();
            loginApp.start(stage);
        });

        HBox filters = new HBox(10);
        filters.getChildren().addAll(
                studentIdField,
                subjectIdField,
                new Label("Start:"),
                startDatePicker,
                new Label("End:"),
                endDatePicker
        );

        HBox buttons = new HBox(10);
        buttons.getChildren().addAll(allButton, studentButton, subjectButton, dateButton, backButton);

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(titleLabel, filters, buttons, tableView);

        Scene scene = new Scene(root, 900, 550);
        stage.setTitle("Attendance Reports");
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
