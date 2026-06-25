/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.ui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mygitproject.User;

public class AdminDashboard {

    public static void show(Stage stage, User user) {
        Label titleLabel = new Label("Admin Dashboard");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label welcomeLabel = new Label("Welcome, " + user.getUsername());

        Button courseButton = new Button("Course Management");
        courseButton.setOnAction(e -> CourseManagementView.show(stage));
        
        Button studentButton = new Button("Student Management");
        studentButton.setOnAction(e -> StudentManagementView.show(stage));
        
        Button lecturerButton = new Button("Lecturer Management");
        lecturerButton.setOnAction(e -> LecturerManagementView.show(stage));
        
        Button classButton = new Button("Class Scheduling");
        classButton.setOnAction(e -> ClassSchedulingView.show(stage));
        
        Button reportButton = new Button("Attendance Reports");
        reportButton.setOnAction(e -> AttendanceReportsView.show(stage));
        
        Button logoutButton = new Button("Logout");
        
        Button subjectButton = new Button("Subject Management");
        subjectButton.setOnAction(e -> SubjectManagementView.show(stage));
        

        courseButton.setMaxWidth(Double.MAX_VALUE);
        studentButton.setMaxWidth(Double.MAX_VALUE);
        lecturerButton.setMaxWidth(Double.MAX_VALUE);
        classButton.setMaxWidth(Double.MAX_VALUE);
        reportButton.setMaxWidth(Double.MAX_VALUE);
        logoutButton.setMaxWidth(Double.MAX_VALUE);
        subjectButton.setMaxWidth(Double.MAX_VALUE);

        logoutButton.setOnAction(e -> {
            LoginApp loginApp = new LoginApp();
            loginApp.start(stage);
        });

        VBox root = new VBox(12);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setPrefWidth(400);

        root.getChildren().addAll(
                titleLabel,
                welcomeLabel,
                courseButton,
                studentButton,
                subjectButton,
                lecturerButton,
                classButton,
                reportButton,
                logoutButton
        );

        Scene scene = new Scene(root, 500, 450);
        stage.setTitle("Admin Dashboard");
        stage.setScene(scene);
    }
}
