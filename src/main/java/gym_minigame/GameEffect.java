package gym_minigame;

import javafx.animation.PauseTransition;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.Pane;
import javafx.util.Duration;

public class GameEffect {

    private final Image image;
    private final double width;
    private final double durationSeconds;

    public GameEffect(String path, double width, double durationSeconds) {
        this.image = new Image(
                getClass().getResource(path).toExternalForm()
        );
        this.width = width;
        this.durationSeconds = durationSeconds;
    }
    public void play(Pane root,
                     double sceneWidth,
                     double sceneHeight,
                     double laneStart,
                     double laneWidth) {

        ImageView view = new ImageView(image);
        view.setFitWidth(width);
        view.setPreserveRatio(true);

        double laneEnd = laneStart + laneWidth;

        double x;
        double y;

        // Random position NOT inside lane
        do {
            x = Math.random() * (sceneWidth - width);
        } while (x >= laneStart && x <= laneEnd);

        y = Math.random() * (sceneHeight - width);

        view.setLayoutX(x);
        view.setLayoutY(y);

        root.getChildren().add(view);

        PauseTransition delay =
                new PauseTransition(Duration.seconds(durationSeconds));

        delay.setOnFinished(e -> root.getChildren().remove(view));
        delay.play();
    }
}
