/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mygitproject.ui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import mygitproject.User;
import mygitproject.service.AuthService;

public class LoginApp extends Application {

    private final AuthService authService = new AuthService();

    @Override
    public void start(Stage stage) {
        Label titleLabel = new Label("Student Attendance Management System");
        titleLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        Label usernameLabel = new Label("Username");
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        Label passwordLabel = new Label("Password");
        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Enter password");

        Button loginButton = new Button("Login");
        Label messageLabel = new Label();

        loginButton.setOnAction(event -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            User user = authService.login(username, password);

            if (user != null) {
                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Login successful! Role: " + user.getRole());

                if ("ADMIN".equalsIgnoreCase(user.getRole())) {
                    AdminDashboard.show(stage, user);
                } else if ("LECTURER".equalsIgnoreCase(user.getRole())) {
                    LecturerDashboard.show(stage, user);
                }
            } else {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Invalid username or password.");
            }
        });

        VBox root = new VBox(10);
        root.setPadding(new Insets(30));
        root.setAlignment(Pos.CENTER);
        root.setPrefWidth(450);

        root.getChildren().addAll(
                titleLabel,
                usernameLabel,
                usernameField,
                passwordLabel,
                passwordField,
                loginButton,
                messageLabel
        );

        Scene scene = new Scene(root, 500, 350);
        stage.setTitle("SAMS Login");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}