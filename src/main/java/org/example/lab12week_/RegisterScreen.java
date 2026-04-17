package org.example.lab12week_;

import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class RegisterScreen {

    public RegisterScreen(Stage stage) {

        Label title = new Label("Register");

        TextField username = new TextField();
        username.setPromptText("Username");

        TextField email = new TextField();
        email.setPromptText("Email");

        PasswordField password = new PasswordField();
        password.setPromptText("Password");

        PasswordField confirmation = new PasswordField();
        confirmation.setPromptText("Confirm Password");

        Label message = new Label();

        Button registerBtn = new Button("Register");

        registerBtn.setOnAction(e -> {
            try {
                String usernameText = username.getText();
                String emailText = email.getText();
                String passwordText = password.getText();
                String confirmationText = confirmation.getText();

                if(usernameText.isEmpty() || emailText.isEmpty() || passwordText.isEmpty() || confirmationText.isEmpty()){
                    message.setText("Fields should be written");
                }

                if (!passwordText.equals(confirmationText)) {
                    message.setText("Passwords do not match");
                }

                if (UserService.ifUserExistsAndCorrect(usernameText,passwordText, emailText)) {
                    message.setText("User already exists");
                }

                UserService.user(usernameText, passwordText, emailText);
                message.setText("Registered successfully!");

                new LoginScreen(stage);

            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        VBox layout = new VBox(10,
                title,
                username,
                email,
                password,
                confirmation,
                registerBtn,
                message
        );

        layout.setStyle("-fx-padding: 20;");

        stage.setScene(new Scene(layout, 300, 350));
        stage.setTitle("Register");
        stage.show();
    }
}
