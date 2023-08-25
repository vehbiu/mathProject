package me.v.mathproject;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.input.KeyEvent;
import javafx.scene.input.MouseEvent;
import me.v.mathproject.enums.Difficulty;

public class HelloController {
    @FXML
    private Label welcomeText;

    private Difficulty difficulty = Difficulty.EASY;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }

    @FXML
    public void handleNameChange(KeyEvent e) {

    }

    public void setLevelEasy() {
        this.difficulty = Difficulty.EASY;
    }

    public void setLevelMedium() {
        this.difficulty = Difficulty.MEDIUM;
    }

    public void setLevelHard() {
        this.difficulty = Difficulty.HARD;
    }
}