package scenes;

import components.ProfileBox;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import models.Pet;

public class PetProfileView {

    public static Scene getScene(Stage stage, Pet pet) {
        VBox layout = new VBox(20);
        layout.setPadding(new Insets(30));
        layout.setStyle("-fx-background-color: #f0f4f8;");

        Label nameLabel = new Label(pet.getName() + "'s Profile");
        nameLabel.setStyle("-fx-font-size: 26px; -fx-font-weight: bold;");

        Button backBtn = new Button("< Back to Dashboard");
        backBtn.setStyle("-fx-background-color: #ffffff; -fx-border-color: #dddddd; -fx-border-radius: 5; -fx-padding: 8 15 8 15; -fx-cursor: hand;");
        backBtn.setOnAction(e -> stage.setScene(DashboardView.getScene(stage)));

        VBox profileSections = new VBox(15);
        
        ProfileBox basicInfo = new ProfileBox("Basic Info", "Species: " + pet.getSpecies() + "\nAge: 3 years\nWeight: 15 lbs");
        ProfileBox reminders = new ProfileBox("Reminders", "• Vaccination due in 2 weeks\n• Monthly checkup next Friday");
        ProfileBox petDetails = new ProfileBox("Pet Details", "Favorite Toy: Squeaky Bone\nDiet: Grain-free kibble");
        ProfileBox medicalInfo = new ProfileBox("Medical Info", "Last Vet Visit: Oct 10th\nAllergies: None");

        profileSections.getChildren().addAll(basicInfo, reminders, petDetails, medicalInfo);

        layout.getChildren().addAll(backBtn, nameLabel, profileSections);

        return new Scene(layout, 800, 600);
    }
}
