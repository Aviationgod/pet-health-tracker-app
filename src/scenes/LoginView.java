package scenes;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

public class LoginView {

    public static Scene getScene(Stage stage) {
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.setStyle("-fx-padding: 40; -fx-background-color: white;");

        Label title = new Label("Health Tracker Login");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold;");

        TextField usernameInput = new TextField();
        usernameInput.setPromptText("Username");
        usernameInput.setMaxWidth(300);

        PasswordField passwordInput = new PasswordField();
        passwordInput.setPromptText("Password");
        passwordInput.setMaxWidth(300);

        Button loginBtn = new Button("Login");
        loginBtn.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 20 8 20; -fx-background-radius: 5;");
        loginBtn.setOnAction(e -> {
            stage.setScene(DashboardView.getScene(stage));
        });

        Button signupBtn = new Button("Go to Signup");
        signupBtn.setStyle("-fx-background-color: transparent; -fx-text-fill: #2196F3;");
        signupBtn.setOnAction(e -> {
            stage.setScene(SignupView.getScene(stage));
        });

        layout.getChildren().addAll(title, usernameInput, passwordInput, loginBtn, signupBtn);

        return new Scene(layout, 800, 600);
    }
}
