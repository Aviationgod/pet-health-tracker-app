package components;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class ProfileBox extends VBox {

    public ProfileBox(String title, String content) {
        this.getStyleClass().add("card");
        this.setSpacing(10);
        this.setMaxWidth(Double.MAX_VALUE);

        Label titleLabel = new Label(title);
        titleLabel.getStyleClass().add("section-title");

        Label contentLabel = new Label(content);
        contentLabel.setWrapText(true);
        contentLabel.getStyleClass().add("section-content");

        this.getChildren().addAll(titleLabel, contentLabel);
    }
}
