package me.v.mathproject;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import me.v.mathproject.enums.Difficulty;
import me.v.mathproject.utils.NumberUtil;

import java.text.NumberFormat;

public class HelloController {
    @FXML
    public Label questionText;
    public Button nextButton;
    public Button submitButton;
    public TextField answerField;
    public TabPane tabPane;
    public Label amountCorrect;
    public Label amountWrong;
    public Label finishingScore;

    private final User user = new User("Username");

    private Difficulty difficulty = null;
    private int[] nums = new int[2];

    private int getAnswer() {
        return nums[0] + nums[1];
    }

    @FXML
    private void handleSubmit() {
        int answer;
        try {
            answer = Integer.parseInt(this.answerField.getText().replace("=", "").trim());
        } catch (Exception e) {
            e.printStackTrace();
            System.err.println("Invalid number format");
            return;
        }
        if (answer == this.getAnswer()) {
            this.user.addRight();
            switch (this.difficulty) {
                case EASY -> this.user.addScore(1);
                case MEDIUM -> this.user.addScore(2);
                case HARD -> this.user.addScore(3);
            }
        } else {
            this.user.removeScore(1);
            if (this.difficulty == Difficulty.HARD) {
                this.user.removeScore(2);
            }
            this.user.addWrong();
        }
        this.finishingScore.setText("Score: " + NumberFormat.getInstance().format(this.user.getScore()));
        this.amountCorrect.setText("Correct: " + NumberFormat.getInstance().format(this.user.getRightAmount()));
        this.amountWrong.setText("Wrong: " + NumberFormat.getInstance().format(this.user.getWrongAmount()));
        this.questionText.setText("Score: " + NumberFormat.getInstance().format(this.user.getScore()));
    }

    @FXML
    private void handleNext() {
        switch (this.difficulty) {
            case EASY -> {
                this.nums[0] = NumberUtil.getRandomNumber(0, 10);
                this.nums[1] = NumberUtil.getRandomNumber(0, 10);
            }
            case MEDIUM -> {
                this.nums[0] = NumberUtil.getRandomNumber(0, 100);
                this.nums[1] = NumberUtil.getRandomNumber(0, 100);
            }
            case HARD -> {
                this.nums[0] = NumberUtil.getRandomNumber(0, 1000);
                this.nums[1] = NumberUtil.getRandomNumber(0, 1000);
            }
        }

        this.questionText.setText(this.nums[0] + " + " + this.nums[1] + " = ");

    }

    @FXML
    public void handleNameChange(KeyEvent e) {

    }

    private void setLevel(final Difficulty difficulty) {
        this.difficulty = difficulty;
        this.handleNext();
        this.nextButton.setDisable(false);
        this.submitButton.setDisable(false);
        this.tabPane.getSelectionModel().select(1);

    }

    public void setLevelEasy() {
        this.setLevel(Difficulty.EASY);
    }

    public void setLevelMedium() {
        this.setLevel(Difficulty.MEDIUM);
    }

    public void setLevelHard() {
        this.setLevel(Difficulty.HARD);
    }
}