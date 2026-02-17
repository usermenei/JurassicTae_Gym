package gym_minigame;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.layout.StackPane;
import java.util.Objects;

public class MainMenu {
    private final VBox layout;
    private final Scene scene;
    public MainMenu(int width, int height, int prevScore, Runnable onStart, Runnable onExit) {
        layout = new VBox(25);
        layout.setPrefSize(width, height);
        layout.setAlignment(Pos.CENTER);

        // --- เตรียม UI Components ไว้ก่อน (เพื่อให้ใช้ได้ทั้งกรณีที่มีและไม่มีวิดีโอ) ---
        Text title = new Text("JurassicTae_Gym");
        title.setFont(Font.loadFont(getClass().getResourceAsStream("/fonts/pixel.ttf"), 100));
        title.setFill(Color.WHITE);

        StackPane titleBox = new StackPane(title);
        titleBox.setPadding(new Insets(20));
        titleBox.setBackground(new Background(new BackgroundFill(Color.BLACK, null, null)));
        titleBox.setOpacity(0.85);

        Text lastScore = new Text("Previous Score: " + prevScore);
        lastScore.setFill(Color.valueOf("#F03600"));
        lastScore.setFont(Font.loadFont(getClass().getResourceAsStream("/fonts/pixel.ttf"), 30));

        Button startBtn = createBtn("START TRAINING", onStart);
        Button exitBtn = createBtn("EXIT", onExit);
        layout.getChildren().addAll(titleBox, lastScore, startBtn, exitBtn);

        Scene tempScene;
        try {
            Image gif = new Image(Objects.requireNonNull(getClass().getResourceAsStream("/gymmenu.gif")));
            ImageView bgView = new ImageView(gif);
            bgView.setFitWidth(width);
            bgView.setFitHeight(height);
            bgView.setPreserveRatio(false);

            StackPane root = new StackPane(bgView, layout);
            tempScene = new Scene(root, width, height);
        } catch (Exception e) {
            layout.setStyle("-fx-background-color: #050505;");
            tempScene = new Scene(layout, width, height);
        }
        this.scene = tempScene;
    }
    private Button createBtn(String text, Runnable action) {
        Button btn = new Button(text);
        Font startExitBt_Font = Font.loadFont(getClass().getResourceAsStream("/fonts/pixel.ttf"), 30);
        btn.setFont(startExitBt_Font);
        btn.setBackground(new Background(new BackgroundFill(Color.WHITE,null,null)));
        btn.setOnAction(e -> action.run());
        return btn;
    }

    public Scene getScene() { return scene; }
}
