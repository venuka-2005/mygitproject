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
import mygitproject.Course;
import mygitproject.service.CourseService;

public class CourseManagementView {

    private static final CourseService courseService = new CourseService();
    private static final ObservableList<Course> courseList = FXCollections.observableArrayList();

    public static void show(Stage stage) {
        Label titleLabel = new Label("Course Management");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        TextField courseIdField = new TextField();
        courseIdField.setPromptText("Course ID");
        courseIdField.setEditable(false);

        TextField courseCodeField = new TextField();
        courseCodeField.setPromptText("Course Code");

        TextField courseNameField = new TextField();
        courseNameField.setPromptText("Course Name");

        TextField descriptionField = new TextField();
        descriptionField.setPromptText("Description");

        Button addButton = new Button("Add");
        Button updateButton = new Button("Update");
        Button deleteButton = new Button("Delete");
        Button clearButton = new Button("Clear");
        Button backButton = new Button("Back");

        TableView<Course> tableView = new TableView<>();

        TableColumn<Course, Integer> idColumn = new TableColumn<>("ID");
        idColumn.setCellValueFactory(new PropertyValueFactory<>("courseId"));

        TableColumn<Course, String> codeColumn = new TableColumn<>("Code");
        codeColumn.setCellValueFactory(new PropertyValueFactory<>("courseCode"));

        TableColumn<Course, String> nameColumn = new TableColumn<>("Name");
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("courseName"));

        TableColumn<Course, String> descriptionColumn = new TableColumn<>("Description");
        descriptionColumn.setCellValueFactory(new PropertyValueFactory<>("description"));

        tableView.getColumns().addAll(idColumn, codeColumn, nameColumn, descriptionColumn);
        tableView.setItems(courseList);

        loadCourses();

        tableView.setOnMouseClicked(event -> {
            Course selectedCourse = tableView.getSelectionModel().getSelectedItem();

            if (selectedCourse != null) {
                courseIdField.setText(String.valueOf(selectedCourse.getCourseId()));
                courseCodeField.setText(selectedCourse.getCourseCode());
                courseNameField.setText(selectedCourse.getCourseName());
                descriptionField.setText(selectedCourse.getDescription());
            }
        });

        addButton.setOnAction(event -> {
            Course course = new Course();
            course.setCourseCode(courseCodeField.getText());
            course.setCourseName(courseNameField.getText());
            course.setDescription(descriptionField.getText());

            boolean result = courseService.addCourse(course);

            if (result) {
                showAlert("Success", "Course added successfully.");
                clearFields(courseIdField, courseCodeField, courseNameField, descriptionField);
                loadCourses();
            } else {
                showAlert("Error", "Failed to add course.");
            }
        });

        updateButton.setOnAction(event -> {
            if (courseIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a course to update.");
                return;
            }

            Course course = new Course();
            course.setCourseId(Integer.parseInt(courseIdField.getText()));
            course.setCourseCode(courseCodeField.getText());
            course.setCourseName(courseNameField.getText());
            course.setDescription(descriptionField.getText());

            boolean result = courseService.updateCourse(course);

            if (result) {
                showAlert("Success", "Course updated successfully.");
                clearFields(courseIdField, courseCodeField, courseNameField, descriptionField);
                loadCourses();
            } else {
                showAlert("Error", "Failed to update course.");
            }
        });

        deleteButton.setOnAction(event -> {
            if (courseIdField.getText().isEmpty()) {
                showAlert("Error", "Please select a course to delete.");
                return;
            }

            int courseId = Integer.parseInt(courseIdField.getText());
            boolean result = courseService.deleteCourse(courseId);

            if (result) {
                showAlert("Success", "Course deleted successfully.");
                clearFields(courseIdField, courseCodeField, courseNameField, descriptionField);
                loadCourses();
            } else {
                showAlert("Error", "Failed to delete course. It may be used by subjects or students.");
            }
        });

        clearButton.setOnAction(event -> {
            clearFields(courseIdField, courseCodeField, courseNameField, descriptionField);
        });

        backButton.setOnAction(event -> {
            // Return to a simple admin dashboard. User value is not needed here.
            LoginApp loginApp = new LoginApp();
            loginApp.start(stage);
        });

        GridPane form = new GridPane();
        form.setPadding(new Insets(10));
        form.setHgap(10);
        form.setVgap(10);

        form.add(new Label("Course ID:"), 0, 0);
        form.add(courseIdField, 1, 0);
        form.add(new Label("Course Code:"), 0, 1);
        form.add(courseCodeField, 1, 1);
        form.add(new Label("Course Name:"), 0, 2);
        form.add(courseNameField, 1, 2);
        form.add(new Label("Description:"), 0, 3);
        form.add(descriptionField, 1, 3);

        form.add(addButton, 0, 4);
        form.add(updateButton, 1, 4);
        form.add(deleteButton, 2, 4);
        form.add(clearButton, 3, 4);
        form.add(backButton, 4, 4);

        VBox root = new VBox(10);
        root.setPadding(new Insets(20));
        root.getChildren().addAll(titleLabel, form, tableView);

        Scene scene = new Scene(root, 850, 550);
        stage.setTitle("Course Management");
        stage.setScene(scene);
    }

    private static void loadCourses() {
        courseList.clear();

        ArrayList<Course> courses = courseService.getAllCourses();
        courseList.addAll(courses);
    }

    private static void clearFields(TextField courseIdField, TextField courseCodeField,
                                    TextField courseNameField, TextField descriptionField) {
        courseIdField.clear();
        courseCodeField.clear();
        courseNameField.clear();
        descriptionField.clear();
    }

    private static void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}