package org.example.lab12week_;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class WelcomeScreen {
    public WelcomeScreen(Stage stage, String username){
        Label label = new Label("Welcome: " + username);
        Button logOut = new Button("Log Out");

        logOut.setOnAction(actionEvent -> {
            new LoginScreen(stage);
        });

        VBox vBox = new VBox(15, label, logOut);
        vBox.setPadding(new Insets(15));
        Scene scene = new Scene(vBox, 250 , 100);

        stage.setScene(scene);
        stage.setTitle("Welcome");
        stage.show();
    }
}
