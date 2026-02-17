package gym_minigame.utility;

import javafx.scene.Scene;

public class InputHandler {

    public static void setup(Scene scene,
                             Runnable onD,
                             Runnable onF,
                             Runnable onEsc) {

        scene.setOnKeyPressed(e -> {
            switch (e.getCode()) {
                case D -> onD.run();
                case F -> onF.run();
                case ESCAPE -> onEsc.run();
            }
        });
    }
}
