package zeldaminiclone;

import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Blocks {

    public int x;
    public int y;

    public int width;
    public int height;

    public BufferedImage sprite;

    public boolean isWall;

    public Blocks(int x, int y, int width, int height,
                  BufferedImage sprite, boolean isWall) {

        this.x = x;
        this.y = y;

        this.width = width;
        this.height = height;

        this.sprite = sprite;

        this.isWall = isWall;
    }

    public void render(Graphics g) {

        g.drawImage(sprite,
                x - Camera.x,
                y - Camera.y,
                width,
                height,
                null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}