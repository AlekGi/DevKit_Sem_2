package hw.task1_circles.common;

import java.awt.*;

public interface Interactable {
    void update(MainCanvas canvas, float deltaTime);
    void render(hw.task1_circles.common.MainCanvas canvas, Graphics g);
}
