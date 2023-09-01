package me.v.mathproject;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import me.v.mathproject.enums.Difficulty;
import me.v.mathproject.question.Question;
import me.v.mathproject.question.impl.AdditionQuestion;
import me.v.mathproject.question.impl.DifferenceQuestion;
import me.v.mathproject.question.impl.DivisionQuestion;
import me.v.mathproject.question.impl.MultipicationQuestion;
import me.v.mathproject.utils.ArrayUtil;
import me.v.mathproject.utils.NumberUtil;

import java.text.NumberFormat;

public class HelloController {
    @FXML
    public Label questionText;
    public GridPane imagesGrid;
    private boolean canSubmit;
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
    private final NumberFormat nf = NumberFormat.getInstance();
//    private int[] nums = new int[2];

    @FXML
    private void initialize() {
        this.tabPane.getTabs().forEach(tab -> {
            if (tab.getText().equals("Configuration")) return;
            tab.setDisable(true);
        });
//        for (Tab tab: this.tabPane.getTabs()) {
//            if (tab.getText().equals("Configuration")) continue;
//            tab.setDisable(true);
//        }
//        this.tabPane.setDisable(true);
    }

    private void allowSubmit() {
        this.submitButton.setDisable(false);
        this.canSubmit = true;
    }

    private void disallowSubmit() {
        this.submitButton.setDisable(true);
        this.canSubmit = false;
    }

    private void addImage(String url) {
//        ImageView imageView = new ImageView(new Image(url));
//        imageView.setFitHeight(100);
//        imageView.setFitWidth(100);
//        this.imagesContainer.getChildren().add(imageView);
    }

    @FXML
    private void handleSubmit() {
        double answer;
        try {
            answer = Double.parseDouble(this.answerField.getText().replace("=", "").trim());
//            answer = Integer.parseInt(this.answerField.getText().replace("=", "").trim());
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
            System.out.printf("%s=%s\n", this.currentQuestion.getQuestion(), this.currentQuestion.getAnswer());
            System.out.println("User got wrong");
            if (this.difficulty.equals(Difficulty.HARD)) {
                System.out.println("Removed 3 as user got hard wrong");
                this.user.removeScore(2);
            }
            this.user.addWrong();
        }
        this.finishingScore.setText("Score: " + nf.format(this.user.getScore()));
        this.amountCorrect.setText("Correct: " + nf.format(this.user.getRightAmount()));
        this.amountWrong.setText("Wrong: " + nf.format(this.user.getWrongAmount()));
        this.questionText.setText("Score: " + nf.format(this.user.getScore()));
        this.disallowSubmit();
        this.updateStatTab();
    }

    @FXML
    private void handleNext() {
        switch (this.difficulty) {
            case EASY -> this.currentQuestion = new AdditionQuestion(0, 10, 2);
            case MEDIUM -> {
                final int min = 0, max = 100, amount = 3;
                switch (NumberUtil.getRandomNumber(0, 1)) {
                    case 0 -> this.currentQuestion = new AdditionQuestion(min, max, amount);
                    case 1 -> this.currentQuestion = new DifferenceQuestion(min, max, amount);
                }
            }
            case HARD -> {
                final int min = 0, max = 120, amount = 4;
                switch (NumberUtil.getRandomNumber(0, 3)) {
                    case 0 -> this.currentQuestion = new AdditionQuestion(min, max, amount);
                    case 1 -> this.currentQuestion = new DifferenceQuestion(min, max, amount);
                    case 2 -> this.currentQuestion = new MultipicationQuestion(min, max, amount);
                    case 3 -> this.currentQuestion = new DivisionQuestion(min, max, amount - 2);
                }
//                this.currentQuestion = ArrayUtil.getRandomItem(new Question[]{
//                        new AdditionQuestion(min, max, amount), new DifferenceQuestion(min, max, amount), new MultipicationQuestion(min, max, amount), new DivisionQuestion(min, max, amount - 2)});
                System.out.println(this.currentQuestion.getQuestion());
            }
            default -> throw new IllegalStateException("Unexpected value: " + this.difficulty);
        }
        this.questionText.setText(this.currentQuestion.getQuestion());
        this.renderBadges();
        this.allowSubmit();
    }

    private void renderBadges() {
        this.imagesGrid.getChildren().clear();

        Badge[] badges = this.user.getBadges();
        int row = 0, col = 0;
        for (Badge badge : badges) {
            if (badge == null) continue;
            ImageView view = new ImageView(new Image(badge.image()));
            view.setFitHeight(100);
            view.setFitWidth(100);
            this.imagesGrid.add(view, col, row);
            col++;
            if (col == 3) {
                col = 0;
                row++;
            }
        }
    }


    @FXML
    public void handleNameChange(KeyEvent e) {
        this.user.setName(((TextField) e.getSource()).getText());
    }

    private void updateStatTab() {
        for (Tab tab: this.tabPane.getTabs()) {
            System.out.println(tab.getText());
            if (!tab.getText().startsWith("Mode")) continue;
            tab.setText(String.format("Mode: %s - Score: %s", this.difficulty.getName(), this.user.getScore()));
        }
    }

    private void setLevel(final Difficulty difficulty) {
        this.difficulty = difficulty;
        this.handleNext();
        this.nextButton.setDisable(false);
        this.submitButton.setDisable(false);
        this.tabPane.getSelectionModel().select(1);
        this.updateStatTab();
        for (Tab tab: this.tabPane.getTabs()) {
            if (tab.getText().startsWith("Mode")) continue;
            tab.setDisable(false);
        }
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