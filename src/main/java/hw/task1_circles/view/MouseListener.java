package hw.task1_circles.view;

import hw.task1_circles.exceptions.BallsOverflowException;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MouseListener extends MouseAdapter {
    private final hw.task1_circles.view.MainWindow mainWindow;

    public MouseListener(hw.task1_circles.view.MainWindow mainWindow){
        this.mainWindow = mainWindow;
    }

    @Override
    public void mouseClicked(MouseEvent e){
        if(e.getButton() == MouseEvent.BUTTON1){
            mainWindow.removeSprite();
        }else if(e.getButton() == MouseEvent.BUTTON3){
            try {
                mainWindow.addSprite(e.getX(), e.getY());
            } catch (BallsOverflowException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}
