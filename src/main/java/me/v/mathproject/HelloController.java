package me.v.mathproject;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.HBox;
import me.v.mathproject.enums.Difficulty;
import me.v.mathproject.question.Question;
import me.v.mathproject.question.impl.AdditionQuestion;
import me.v.mathproject.question.impl.DifferenceQuestion;
import me.v.mathproject.question.impl.DivisionQuestion;
import me.v.mathproject.question.impl.MultipicationQuestion;
import me.v.mathproject.utils.ArrayUtil;
import me.v.mathproject.utils.NumberUtil;

import java.lang.reflect.Array;
import java.text.NumberFormat;
import java.util.ArrayList;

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
    public HBox imagesContainer;
    private Difficulty difficulty = null;
    private Question currentQuestion = null;
//    private int[] nums = new int[2];


    private void addImage(String url) {
        ImageView imageView = new ImageView(new Image(url));
        imageView.setFitHeight(100);
        imageView.setFitWidth(100);
        this.imagesContainer.getChildren().add(imageView);
//        System.out.println(this.imagesContainer.getChildren());;
    }

    @FXML
    private void handleSubmit() {
        int answer;
        try {
            answer = Integer.parseInt(this.answerField.getText().replace("=", "").trim());
        } catch (Exception e) {
            System.err.println("Invalid number format");
            return;
        }
        if (answer == this.currentQuestion.getAnswer()) {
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
            case EASY -> this.currentQuestion = new AdditionQuestion(0, 10, 2);
            case MEDIUM -> {
                final int min = 0, max = 100, amount = 3;
//                Question[] availableTypes = ;
                this.currentQuestion = ArrayUtil.getRandomItem(new Question[]{
                        new AdditionQuestion(min, max, amount),
                        new DifferenceQuestion(min, max, amount)});
            }
            case HARD -> {
                final int min = 0, max = 120, amount = 4;
                this.currentQuestion = ArrayUtil.getRandomItem(new Question[]{
                        new AdditionQuestion(min, max, amount),
                        new DifferenceQuestion(min, max, amount),
                        new MultipicationQuestion(min, max, amount),
                        new DivisionQuestion(min, max, amount - 2)
                });
            }
            default -> throw new IllegalStateException("Unexpected value: " + this.difficulty);
        }


        this.questionText.setText(this.currentQuestion.toString());

    }

    @FXML
    public void handleNameChange(KeyEvent e) {
        this.user.setName(((TextField) e.getSource()).getText());
    }

    private void setLevel(final Difficulty difficulty) {
        this.difficulty = difficulty;
        this.handleNext();
        this.nextButton.setDisable(false);
        this.submitButton.setDisable(false);
        this.tabPane.getSelectionModel().select(1);

    }

    public void setLevelEasy() {
//        this.addImage("https://w7.pngwing.com/pngs/1018/566/png-transparent-smiley-emoticon-sadness-random-icons-miscellaneous-face-black-and-white.png");
        this.setLevel(Difficulty.EASY);
    }

    public void setLevelMedium() {
        this.setLevel(Difficulty.MEDIUM);
    }

    public void setLevelHard() {
        this.setLevel(Difficulty.HARD);
    }
}