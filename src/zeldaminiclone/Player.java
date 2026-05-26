package zeldaminiclone;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;

public class Player {

    public int x = 100;
    public int y = 100;

    public int width = 32;
    public int height = 32;

    public boolean right, left, up, down;

    public int speed = 5;

    private BufferedImage[] walkingFrames;

    private int frames = 0;
    private int maxFrames = 10;

    private int index = 0;
    private int maxIndex = 2;

    public Player() {

        BufferedImage spritesheet;

        try {

            spritesheet = ImageIO.read(
                    getClass().getResource("/res/sprites/player_sheet.png")
            );

            walkingFrames = new BufferedImage[3];

            for(int i = 0; i < 3; i++) {

                walkingFrames[i] =
                        spritesheet.getSubimage(i * 32, 0, 32, 32);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void tick() {

        boolean moved = false;

        if(right) {

            if(Game.world.isFree(x + speed, y)) {
                x += speed;
                moved = true;
            }
        }

        if(left) {

            if(Game.world.isFree(x - speed, y)) {
                x -= speed;
                moved = true;
            }
        }

        if(up) {

            if(Game.world.isFree(x, y - speed)) {
                y -= speed;
                moved = true;
            }
        }

        if(down) {

            if(Game.world.isFree(x, y + speed)) {
                y += speed;
                moved = true;
            }
        }

        if(moved) {

            frames++;

            if(frames >= maxFrames) {

                frames = 0;

                index++;

                if(index > maxIndex) {
                    index = 0;
                }
            }
        }

        Camera.x = Camera.clamp(
                this.x - (Game.WIDTH / 2),
                0,
                World.WIDTH * 32 - Game.WIDTH
        );

        Camera.y = Camera.clamp(
                this.y - (Game.HEIGHT / 2),
                0,
                World.HEIGHT * 32 - Game.HEIGHT
        );
    }

    public void render(Graphics g) {

        g.drawImage(
                walkingFrames[index],
                x - Camera.x,
                y - Camera.y,
                width,
                height,
                null
        );
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }
}