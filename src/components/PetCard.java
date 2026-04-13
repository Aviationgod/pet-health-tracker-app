package components;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import models.Pet;

public class PetCard extends VBox {

    public PetCard(Pet pet) {
        this.getStyleClass().addAll("card", "pet-card");
        this.setSpacing(15);
        this.setAlignment(Pos.CENTER);

        ImageView imageView = new ImageView();
        imageView.setFitWidth(120);
        imageView.setFitHeight(120);
        imageView.setPreserveRatio(false);

        // Circular clipping
        Rectangle clip = new Rectangle(120, 120);
        clip.setArcWidth(120);
        clip.setArcHeight(120);
        imageView.setClip(clip);

        try {
            String url = pet.getImageUrl() != null && !pet.getImageUrl().isEmpty() ? pet.getImageUrl() : "https://place-puppy.com/300x300";
            Image currentImage = new Image(url, 120, 120, false, true);
            imageView.setImage(currentImage);
        } catch (Exception e) {
            System.err.println("Could not load image: " + e.getMessage());
        }

        Label nameLabel = new Label(pet.getName());
        nameLabel.getStyleClass().add("section-title");
        nameLabel.setStyle("-fx-text-fill: #2C3E35; -fx-padding: 0;"); // Override accent color for names

        this.getChildren().addAll(imageView, nameLabel);
    }
}
