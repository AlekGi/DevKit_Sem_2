package hw.task1_circles.common;

import java.awt.*;

public abstract class Sprite implements hw.task1_circles.common.Interactable {
    protected float x;
    protected float y;
    protected float halfW;
    protected float halfH;

    public Sprite(float x, float y){
        this.x = x;
        this.y = y;
    }

    protected float getLeft(){return x - halfW;}
    protected void setLeft(float left){x = left + halfW;}
    protected float getRight(){return x + halfW;}
    protected void setRight(float right){x = right - halfW;}
    protected float getTop(){return y - halfH;}
    protected void setTop(float top){y = top + halfH;}
    protected float getBottom(){return y + halfH;}
    protected void setBottom(float bottom){y = bottom - halfH;}

    protected float getWidth(){return 2f*halfW;}
    protected float getHeight(){return 2f*halfH;}



    public abstract void update(hw.task1_circles.common.MainCanvas canvas, float deltaTime);

    public abstract void render(hw.task1_circles.common.MainCanvas canvas, Graphics g);
}
