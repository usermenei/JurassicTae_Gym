import gym_minigame.GameScene;
import gym_minigame.MainMenu;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;

import java.util.Objects;

public class Main extends Application {

    private static final int WIDTH = 1422;
    private static final int HEIGHT = 800;
    private static final int NOTE_SIZE = 200;
    private static final int START_X = (WIDTH - (NOTE_SIZE * 2)) / 2;

    private int previousScore = 0;

    @Override
    public void start(Stage stage) {

        Image red = new Image(
                Objects.requireNonNull(
                        getClass().getResource("/redtile.png")
                ).toExternalForm()
        );

        Image blue = new Image(
                Objects.requireNonNull(
                        getClass().getResource("/bluetile.png")
                ).toExternalForm()
        );

        Image bg = new Image(
                Objects.requireNonNull(
                        getClass().getResource("/gamebg.png")
                ).toExternalForm()
        );

        showMenu(stage, red, blue, bg);

        stage.setTitle("JurassicTae_Gym");
        stage.setResizable(false);
        stage.show();
    }

    private void showMenu(Stage stage, Image red, Image blue, Image bg) {

        MainMenu menu = new MainMenu(
                WIDTH,
                HEIGHT,
                previousScore,
                () -> {
                    GameScene game = new GameScene(
                            WIDTH,
                            HEIGHT,
                            NOTE_SIZE,
                            START_X,
                            red,
                            blue,
                            bg,
                            score -> {
                                previousScore = score;
                                showMenu(stage, red, blue, bg);
                            }
                    );

                    stage.setScene(game.getScene());
                    game.start();
                },
                stage::close
        );

        stage.setScene(menu.getScene());
    }

    public static void main(String[] args) {
        launch(args);
    }
}