# Math Quiz
A JavaFX quiz that asks arithmetic questions at three difficulty levels and keeps score.

<p align="center"><img src="docs/demo.gif" alt="Picking Medium, answering questions right and wrong, then the statistics and badges tabs" width="700"></p>

## Screenshots
| Pick a level | Answering a question |
| --- | --- |
| ![Configuration tab with a name field and Easy, Medium and Hard buttons](docs/configuration.png) | ![The question 85+94+62 with the answer 241 typed in](docs/question.png) |
| **Statistics** | **Badges** |
| ![Statistics tab: 3 correct, 1 wrong, score 5](docs/statistics.png) | ![Badges tab with the first badge, a star](docs/badges.png) |

## Features
- Three levels: Easy adds two numbers from 0 to 9, Medium adds three numbers from 0 to 99, Hard uses four numbers from 0 to 119 with addition, subtraction or multiplication
- Type an answer, click Submit, then Next for a new question
- Right answers give 1, 2 or 3 points depending on the level; wrong answers take 1 point away (3 on Hard)
- Statistics tab with the number of right and wrong answers and the score
- Badges tab that shows a picture for each score milestone reached (0, 5, 20, 25, 50 and 100 points); the pictures load from web links
- The last tab's title shows the current level and score

## Built with
- Java 20, JavaFX, Maven

## Running it
Requires JDK 20+.
```bash
./mvnw clean javafx:run
```
