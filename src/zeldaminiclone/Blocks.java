package zeldaminiclone;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Blocks {

    public int x;
    public int y;

    public int width;
    public int height;

    public Color color;

    public Blocks(int x, int y, int width, int height, Color color) {

        this.x = x;
        this.y = y;

        this.width = width;
        this.height = height;

        this.color = color;
    }

    public void render(Graphics g) {

        g.setColor(color);
        g.fillRect(x - Camera.x, y - Camera.y, width, height);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}