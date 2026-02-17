package application;

import gym_minigame.GameScene;
import javafx.application.Application;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import gym_minigame.MainMenu;
public class MainApp extends Application {
    private int lastScore = 0;
    private Stage stage;

    @Override
    public void start(Stage stage) {
        this.stage = stage;
        showMenu();
        stage.show();
    }

    private void showMenu() {
        MainMenu menu = new MainMenu(1422, 800, lastScore, this::launchGame, stage::close);
        stage.setScene(menu.getScene());
    }

    private void launchGame() {
        Image red = new Image(getClass().getResourceAsStream("/redtile.png"));
        Image blue = new Image(getClass().getResourceAsStream("/bluetile.png"));
        Image bg = new Image(getClass().getResourceAsStream("/gymbackground.png"));

        GameScene game = new GameScene(1422, 800, 200, (1422-400)/2, red, blue,bg, score -> {
            this.lastScore = score;
            showMenu();
        });
        stage.setScene(game.getScene());
        game.start();
    }

    public static void main(String[] args) { launch(args); }
}
