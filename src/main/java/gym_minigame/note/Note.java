package gym_minigame.note;

import javafx.scene.image.Image;
import javafx.scene.image.ImageView;

public class Note extends ImageView {
    private final int lane;

    public Note(int lane, Image image, int size, int startX) {
        super(image);
        this.lane = lane;
        setX(startX + (lane * size));
        setY(-size);
        setFitWidth(size);
        setFitHeight(size);
        setPreserveRatio(true);
    }

    public int getLane() { return lane; }
}