package zeldaminiclone;

import javax.imageio.ImageIO;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

public class World {

    private BufferedImage map;

    public static BufferedImage FLOOR;
    public static BufferedImage WALL;

    public static int WIDTH;
    public static int HEIGHT;

    public ArrayList<Blocks> blocks;

    public World() {

        blocks = new ArrayList<>();

        try {

            FLOOR = ImageIO.read(
                    getClass().getResource("/res/sprites/floor.png")
            );

            WALL = ImageIO.read(
                    getClass().getResource("/res/sprites/wall.png")
            );

            map = ImageIO.read(
                    getClass().getResource("/res/maps/map.png")
            );

        } catch (IOException e) {
            e.printStackTrace();
        }

        if(map != null) {

            WIDTH = map.getWidth();
            HEIGHT = map.getHeight();
        }

        for(int xx = 0; xx < WIDTH; xx++) {

            for(int yy = 0; yy < HEIGHT; yy++) {

                int currentPixel = map.getRGB(xx, yy);

                // chão
                blocks.add(
                        new Blocks(
                                xx * 32,
                                yy * 32,
                                32,
                                32,
                                FLOOR,
                                false
                        )
                );

                // parede
                if(currentPixel == 0xFF000000) {

                    blocks.add(
                            new Blocks(
                                    xx * 32,
                                    yy * 32,
                                    32,
                                    32,
                                    WALL,
                                    true
                            )
                    );
                }

                // spawn do player
                if(currentPixel == 0xFFFF0000) {

                    Game.player.x = xx * 32;
                    Game.player.y = yy * 32;
                }
            }
        }
    }

    public void render(Graphics g) {

        for(int i = 0; i < blocks.size(); i++) {

            blocks.get(i).render(g);
        }
    }

    public boolean isFree(int nextX, int nextY) {

        Rectangle playerNext =
                new Rectangle(nextX, nextY, 32, 32);

        for(int i = 0; i < blocks.size(); i++) {

            Blocks currentBlock = blocks.get(i);

            if(currentBlock.isWall &&
                    playerNext.intersects(currentBlock.getBounds())) {

                return false;
            }
        }

        return true;
    }
}