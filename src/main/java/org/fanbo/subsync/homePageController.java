package org.fanbo.subsync;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class homePageController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}