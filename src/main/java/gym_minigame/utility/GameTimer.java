package gym_minigame.utility;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.text.Text;
import javafx.util.Duration;

public class GameTimer {
    private final Timeline timeline;
    private int secondsLeft;
    private final Text timerDisplay; // ตัวหนังสือที่จะให้ไปอัปเดตบนหน้าจอ
    private final Runnable onTimeUp;   // คำสั่งที่จะให้ทำงานตอนเวลาหมด

    public GameTimer(int initialSeconds, Text timerDisplay, Runnable onTimeUp) {
        this.secondsLeft = initialSeconds;
        this.timerDisplay = timerDisplay;
        this.onTimeUp = onTimeUp;

        // ตั้งค่า Timeline ให้ทำงานทุกๆ 1 วินาที
        this.timeline = new Timeline(new KeyFrame(Duration.seconds(1), e -> tick()));
        this.timeline.setCycleCount(Timeline.INDEFINITE);

        updateDisplay();
    }

    private void tick() {
        if (secondsLeft > 0) {
            secondsLeft--;
            updateDisplay();
        } else {
            stop();
            if (onTimeUp != null) onTimeUp.run(); // เรียกใช้คำสั่งจบเกม
        }
    }

    private void updateDisplay() {
        if (timerDisplay != null) {
            timerDisplay.setText("Time: " + secondsLeft);
        }
    }

    public void start() { timeline.play(); }
    public void stop() { timeline.stop(); }
    public int getSecondsLeft() { return secondsLeft; }
}