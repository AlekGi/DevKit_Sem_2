package hw.task1_circles.view;

import hw.task1_circles.common.CanvasRepaintListener;
import hw.task1_circles.common.Interactable;
import hw.task1_circles.common.MainCanvas;
import hw.task1_circles.exceptions.BallsOverflowException;
import hw.task1_circles.circles.Background;
import hw.task1_circles.circles.Ball;

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class MainWindow extends JFrame implements CanvasRepaintListener, Thread.UncaughtExceptionHandler {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final String TITLE = "Круги";
    private static final int DEFAULT_COUNT_SPRITES = 10;
    private static final int MAX_COUNT_SPRITES = 15;
    private static final Random random = new Random();

    private Interactable[] sprites;
    private int countSprites;

    public MainWindow() throws BallsOverflowException {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setSize(WIDTH, HEIGHT);
        setTitle(TITLE);

        initSprites();
        MainCanvas canvas = new MainCanvas(this);
        add(canvas);

        addMouseListener(new MouseListener(this));

        setVisible(true);
        Background background = new Background();
        background.update(canvas, 10);
        setVisible(true);

    }

    private void initSprites() throws BallsOverflowException {
        sprites = new Interactable[MAX_COUNT_SPRITES];
        sprites[0] = new Background();
        countSprites = 1;
        for (int i = 0; i < DEFAULT_COUNT_SPRITES; i++) {
            addSprite(random.nextInt(WIDTH), random.nextInt(HEIGHT));
        }
    }

    public void addSprite(int x, int y) throws BallsOverflowException {
        if(countSprites >= MAX_COUNT_SPRITES){
            throw new BallsOverflowException("Превышен лимит шаров, более" + MAX_COUNT_SPRITES);
        }
        sprites[countSprites++] = new Ball(x, y);
    }

    public void removeSprite(){
        if(countSprites <=1){
            return;
        }
        countSprites--;
    }

    @Override
    public void onDrawFrame(MainCanvas canvas, Graphics g, float deltaTime){
        update(canvas, deltaTime);
        render(canvas, g);
    }

    private void update(MainCanvas canvas, float deltaTime){
        for (int i = 0; i < countSprites; i++) {
            sprites[i].update(canvas, deltaTime);
        }
    }
    private void render(MainCanvas canvas, Graphics g){
        for (int i = 0; i < countSprites; i++) {
            sprites[i].render(canvas, g);
        }
    }

    @Override
    public void uncaughtException(Thread t, Throwable e) {
        if(e instanceof BallsOverflowException){
            e.fillInStackTrace();
        }
    }
}
