package gym_minigame.utility;

import javafx.scene.text.Text;

public class ScoreManager {

    private int score = 0;
    private final Text scoreText;

    public ScoreManager(Text scoreText) {
        this.scoreText = scoreText;
        updateText();
    }

    public void addScore(int amount) {
        score += amount;
        updateText();
    }

    public void subtractScore(int amount) {
        score = Math.max(0, score - amount);
        updateText();
    }

    public int getScore() {
        return score;
    }

    private void updateText() {
        scoreText.setText("Score: " + score);
    }
}
