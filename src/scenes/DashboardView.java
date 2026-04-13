package scenes;

import components.PetCard;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.Pet;

import java.util.Arrays;
import java.util.List;

public class DashboardView {

    public static Scene getScene(Stage stage) {
        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #f0f4f8;");

        Label greeting = new Label("Welcome back! Here are your pets:");
        greeting.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");

        FlowPane petsFlow = new FlowPane(20, 20);
        petsFlow.setAlignment(Pos.CENTER_LEFT);

        List<Pet> myPets = Arrays.asList(
                new Pet("Buddy", "Dog", "https://via.placeholder.com/100?text=Dog"),
                new Pet("Luna", "Cat", "https://via.placeholder.com/100?text=Cat"),
                new Pet("Charlie", "Parrot", "https://via.placeholder.com/100?text=Bird")
        );

        for (Pet pet : myPets) {
            PetCard card = new PetCard(pet);
            card.setOnMouseClicked(e -> {
                stage.setScene(PetProfileView.getScene(stage, pet));
            });
            card.setOnMouseEntered(e -> card.setStyle("-fx-border-color: #aaaaaa; -fx-border-radius: 10; -fx-padding: 15; -fx-background-color: #e2e8f0; -fx-background-radius: 10; -fx-cursor: hand;"));
            card.setOnMouseExited(e -> card.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 10; -fx-padding: 15; -fx-background-color: #f9f9f9; -fx-background-radius: 10;"));
            petsFlow.getChildren().add(card);
        }

        Button logoutBtn = new Button("Logout");
        logoutBtn.setStyle("-fx-background-color: #f44336; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding: 8 20 8 20; -fx-background-radius: 5;");
        logoutBtn.setOnAction(e -> stage.setScene(LoginView.getScene(stage)));

        layout.getChildren().addAll(greeting, petsFlow, logoutBtn);

        return new Scene(layout, 800, 600);
    }
}
