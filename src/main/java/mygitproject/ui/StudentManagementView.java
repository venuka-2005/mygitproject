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
import mygitproject.Student;
import mygitproject.service.StudentService;

public class StudentManagementView {

    private static final StudentService studentService = new StudentService();
    private static final ObservableList<Student> studentList = FXCollections.observableArrayList();

    public static void show(Stage stage) {
        Label titleLabel = new Label("Student Management");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField studentIdField = new TextField();
        studentIdField.setPromptText("Student ID");
        studentIdField.setEditable(false);

        TextField registrationField = new TextField();
        registrationField.setPromptText("Registration Number");

        TextField nameField = new TextField();
        nameField.setPromptText("Full Name");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField phoneField = new TextField();
        phoneField.setPromptText("Phone");

        TextField courseIdField = new TextField();
        courseIdField.setPromptText("Course ID");

        Button addButton = new Button("Add");
        Button updateButton = new Button("Update");
        Button deleteButton = new Button("Delete");
        Button clearButton = new Button("Clear");
        Button backButton = new Button("Back");

        TableView<Student> tableView = new TableView<>();

        TableColumn<Student, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("studentId"));

        TableColumn<Student, String> regColumn = new TableColumn<>("Registration No");
        regColumn.setCellValueFactory(new PropertyValueFactory<>("registrationNumber"));

        TableColumn<Student, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));

        TableColumn<Student, String> emailColumn = new TableColumn<>("Email");
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Student, String> phoneColumn = new TableColumn<>("Phone");
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));

        TableColumn<Student, Integer> courseColumn = new TableColumn<>("Course ID");
        courseColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));

        tableView.getColumns().addAll(
                idColumn,
                regColumn,
                nameColumn,
                emailColumn,
                phoneColumn,
                courseColumn
        );

        tableView.setItems(studentList);
        loadStudents();

        tableView.setOnMouseClicked(event -> {
            Student selectedStudent = tableView.getSelectionModel().getSelectedItem();

            if (selectedStudent != null) {
                studentIdField.setText(String.valueOf(selectedStudent.getStudentId()));
                registrationField.setText(selectedStudent.getRegistrationNumber());
                nameField.setText(selectedStudent.getFullName());
                emailField.setText(selectedStudent.getEmail());
                phoneField.setText(selectedStudent.getPhone());
                courseIdField.setText(String.valueOf(selectedStudent.getCourseId()));
            }
        });

        addButton.setOnAction(event -> {
            try {
                Student student = new Student();
                student.setRegistrationNumber(registrationField.getText());
                student.setFullName(nameField.getText());
                student.setEmail(emailField.getText());
                student.setPhone(phoneField.getText());
                student.setCourseId(Integer.parseInt(courseIdField.getText()));

                boolean result = studentService.addStudent(student);

                if (result) {
                    showAlert("Success", "Student added successfully.");
                    clearFields(studentIdField, registrationField, nameField, emailField, phoneField, courseIdField);
                    loadStudents();
                } else {
                    showAlert("Error", "Failed to add student.");
                }
            } catch (NumberFormatException e) {
                showAlert("Error", "Course ID must be a number.");
            }
        });

        updateButton.setOnAction(event -> {
            if (studentIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a student to update.");
                return;
            }

            try {
                Student student = new Student();
                student.setStudentId(Integer.parseInt(studentIdField.getText()));
                student.setRegistrationNumber(registrationField.getText());
                student.setFullName(nameField.getText());
                student.setEmail(emailField.getText());
                student.setPhone(phoneField.getText());
                student.setCourseId(Integer.parseInt(courseIdField.getText()));

                boolean result = studentService.updateStudent(student);

                if (result) {
                    showAlert("Success", "Student updated successfully.");
                    clearFields(studentIdField, registrationField, nameField, emailField, phoneField, courseIdField);
                    loadStudents();
                } else {
                    showAlert("Error", "Failed to update student.");
                }
            } catch (NumberFormatException e) {
                showAlert("Error", "Student ID and Course ID must be numbers.");
            }
        });

        deleteButton.setOnAction(event -> {
            if (studentIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a student to delete.");
                return;
            }

            int studentId = Integer.parseInt(studentIdField.getText());
            boolean result = studentService.deleteStudent(studentId);

            if (result) {
                showAlert("Success", "Student deleted successfully.");
                clearFields(studentIdField, registrationField, nameField, emailField, phoneField, courseIdField);
                loadStudents();
            } else {
                showAlert("Error", "Failed to delete student. It may have attendance records.");
            }
        });

        clearButton.setOnAction(event -> {
            clearFields(studentIdField, registrationField, nameField, emailField, phoneField, courseIdField);
        });

        backButton.setOnAction(event -> {
            LoginApp loginApp = new LoginApp();
            loginApp.start(stage);
        });

        GridPane form = new GridPane();
        form.setPadding(new Insets(10));
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("Student ID:"), 0, 0);
        form.add(studentIdField, 1, 0);

        form.add(new Label("Registration No:"), 0, 1);
        form.add(registrationField, 1, 1);

        form.add(new Label("Full Name:"), 0, 2);
        form.add(nameField, 1, 2);

        form.add(new Label("Email:"), 0, 3);
        form.add(emailField, 1, 3);

        form.add(new Label("Phone:"), 0, 4);
        form.add(phoneField, 1, 4);

        form.add(new Label("Course ID:"), 0, 5);
        form.add(courseIdField, 1, 5);

        form.add(addButton, 0, 6);
        form.add(updateButton, 1, 6);
        form.add(deleteButton, 2, 6);
        form.add(clearButton, 3, 6);
        form.add(backButton, 4, 6);

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(titleLabel, form, tableView);

        Scene scene = new Scene(root, 950, 600);
        stage.setTitle("Student Management");
        stage.setScene(scene);
    }

    private static void loadStudents() {
        studentList.clear();

        ArrayList<Student> students = studentService.getAllStudents();
        studentList.addAll(students);
    }

    private static void clearFields(TextField studentIdField,
                                    TextField registrationField,
                                    TextField nameField,
                                    TextField emailField,
                                    TextField phoneField,
                                    TextField courseIdField) {
        studentIdField.clear();
        registrationField.clear();
        nameField.clear();
        emailField.clear();
        phoneField.clear();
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