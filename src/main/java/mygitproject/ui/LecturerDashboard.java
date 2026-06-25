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

public class LecturerDashboard {

    public static void show(Stage stage, User user) {
        Label titleLabel = new Label("Lecturer Dashboard");
        titleLabel.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        Label welcomeLabel = new Label("Welcome, " + user.getUsername());

        Button classButton = new Button("My Classes");
        Button attendanceButton = new Button("Mark Attendance");
        Button reportButton = new Button("Attendance Reports");
        Button logoutButton = new Button("Logout");
        
        classButton.setOnAction(e -> ClassSchedulingView.show(stage));
        attendanceButton.setOnAction(e -> AttendanceMarkingView.show(stage));
        reportButton.setOnAction(e -> AttendanceReportsView.show(stage));

        classButton.setMaxWidth(Double.MAX_VALUE);
        attendanceButton.setMaxWidth(Double.MAX_VALUE);
        reportButton.setMaxWidth(Double.MAX_VALUE);
        logoutButton.setMaxWidth(Double.MAX_VALUE);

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
                classButton,
                attendanceButton,
                reportButton,
                logoutButton
        );

        Scene scene = new Scene(root, 500, 400);
        stage.setTitle("Lecturer Dashboard");
        stage.setScene(scene);
    }
}
