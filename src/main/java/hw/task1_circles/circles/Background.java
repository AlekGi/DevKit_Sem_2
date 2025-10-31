package hw.task1_circles.circles;

import hw.task1_circles.common.Interactable;
import hw.task1_circles.common.MainCanvas;

import java.awt.*;

public class Background implements Interactable {
    private float time;
    private static final float AMPLITUDE = 255f / 2f;
    private Color color;

    @Override
    public void update(MainCanvas canvas, float deltaTime){
        time += deltaTime;
        int red = Math.round(AMPLITUDE+AMPLITUDE*(float)Math.sin(time*2));
        int green = Math.round(AMPLITUDE+AMPLITUDE*(float)Math.sin(time*3));
        int blue = Math.round(AMPLITUDE+AMPLITUDE*(float)Math.sin(time));
        color = new Color(red, green, blue);
    }

    @Override
    public void render(MainCanvas canvas, Graphics g) {
        canvas.setBackground(color);
    }
}
