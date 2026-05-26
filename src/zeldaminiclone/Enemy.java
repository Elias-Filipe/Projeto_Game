package zeldaminiclone;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Enemy {

    public int x;
    public int y;

    public int width = 32;
    public int height = 32;

    public Enemy(int x, int y) {

        this.x = x;
        this.y = y;
    }

    public void tick() {

    }

    public void render(Graphics g) {

        g.setColor(Color.RED);

        g.fillRect(
                x - Camera.x,
                y - Camera.y,
                width,
                height
        );
    }

    public Rectangle getBounds() {

        return new Rectangle(x, y, width, height);
    }
}