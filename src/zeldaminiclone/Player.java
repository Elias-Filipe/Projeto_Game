package zeldaminiclone;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

public class Player {

    public int x = 100;
    public int y = 100;

    public int width = 32;
    public int height = 32;

    public boolean right, left, up, down;

    public int speed = 5;

    public void tick() {

        if(right) {

            if(Game.world.isFree(x + speed, y)) {
                x += speed;
            }
        }

        if(left) {

            if(Game.world.isFree(x - speed, y)) {
                x -= speed;
            }
        }

        if(up) {

            if(Game.world.isFree(x, y - speed)) {
                y -= speed;
            }
        }

        if(down) {

            if(Game.world.isFree(x, y + speed)) {
                y += speed;
            }
        }
    }

    public void render(Graphics g) {
        g.setColor(Color.BLUE);
        g.fillRect(x, y, width, height);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }




}