package org.example.lab12week_;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginScreen {
    public LoginScreen(Stage stage){

        Label label = new Label("Login");

        Label messageError = new Label();

        TextField username = new TextField();
        username.setPromptText("Enter username: ");
        TextField password = new TextField();
        password.setPromptText("Enter password: ");

        TextField email = new TextField();
        email.setPromptText("Enter email");

        Button login = new Button("Log in");
        Button register = new Button("Register");

        login.setOnAction(actionEvent -> {
            try {
                if (UserService.ifUserExistsAndCorrect(username.getText(), password.getText(), email.getText())){
                    new WelcomeScreen(stage, username.getText());
                }
                else{
                    messageError.setText("Incorrect username,password,email");
                }
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        });

        register.setOnAction(actionEvent -> {
            new RegisterScreen(stage);
        });

        VBox vBox = new VBox(20, label, username, password, email, login, register, messageError);
        vBox.setPadding(new Insets(20));
        Scene scene = new Scene(vBox, 300, 250);
        stage.setScene(scene);
        stage.setTitle("Login");
        stage.show();
    }
}
