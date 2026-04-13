package scenes;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class SignupView {

    public static Scene getScene(Stage stage) {
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 40; -fx-background-color: white;");

        Label title = new Label("Create Account");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        TextField emailInput = new TextField();
        emailInput.setPromptText("Email");
        emailInput.setMaxWidth(300);

        TextField usernameInput = new TextField();
        usernameInput.setPromptText("Username");
        usernameInput.setMaxWidth(300);

        PasswordField passwordInput = new PasswordField();
        passwordInput.setPromptText("Password");
        passwordInput.setMaxWidth(300);

        Button signupBtn = new Button("Sign Up");
        signupBtn.setStyle("-fx-background-color: #2196F3; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 20 8 20; -fx-background-radius: 5;");
        signupBtn.setOnAction(e -> {
            stage.setScene(LoginView.getScene(stage));
        });

        Button loginBtn = new Button("Back to Login");
        loginBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #4CAF50;");
        loginBtn.setOnAction(e -> {
            stage.setScene(LoginView.getScene(stage));
        });

        layout.getChildren().addAll(title, emailInput, usernameInput, passwordInput, signupBtn, loginBtn);

        return new Scene(layout, 800, 600);
    }
}
