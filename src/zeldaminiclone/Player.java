package zeldaminiclone;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Player {

    private BufferedImage sprite;

    public int x = 100;
    public int y = 100;

    public int width = 32;
    public int height = 32;

    public boolean right, left, up, down;

    public int speed = 5;

    public Player() {

        try {
            sprite = ImageIO.read(getClass().getResource("/res/sprites/player.png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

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

        Camera.x = Camera.clamp(this.x - (Game.WIDTH / 2), 0, World.WIDTH * 32 - Game.WIDTH);

        Camera.y = Camera.clamp(this.y - (Game.HEIGHT / 2), 0, World.HEIGHT * 32 - Game.HEIGHT);

    }

    public void render(Graphics g) {
        g.drawImage(sprite, x - Camera.x, y - Camera.y, width, height, null);
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }




}