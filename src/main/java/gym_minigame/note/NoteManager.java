package gym_minigame.note;

import javafx.scene.image.Image;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Optional;

public class NoteManager {

    private final Pane root;
    private final List<Note> notes = new ArrayList<>();
    private final int height;

    public NoteManager(Pane root, int height) {
        this.root = root;
        this.height = height;
    }

    public void spawnNote(int lane, Image img, int size, int startX) {
        Note n = new Note(lane, img, size, startX);
        notes.add(n);
        root.getChildren().add(n);
    }

    public int updateNotes(int speed) {
        int penalty = 0;

        Iterator<Note> it = notes.iterator();
        while (it.hasNext()) {
            Note n = it.next();
            n.setY(n.getY() + speed);

            if (n.getY() > height) {
                root.getChildren().remove(n);
                it.remove();
                penalty += 30;
            }
        }
        return penalty;
    }

    public boolean checkHit(int lane, int size, double judgmentY) {
        Optional<Note> hitNote = notes.stream()
                .filter(n -> n.getLane() == lane)
                .filter(n -> Math.abs((n.getY() + size) - judgmentY) < 70)
                .findFirst();

        hitNote.ifPresent(n -> {
            root.getChildren().remove(n);
            notes.remove(n);
        });

        return hitNote.isPresent();
    }
}
