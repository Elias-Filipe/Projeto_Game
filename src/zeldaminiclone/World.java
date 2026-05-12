package zeldaminiclone;

import java.awt.*;
import java.util.ArrayList;
import java.awt.Rectangle;

public class World {

    public static final int WIDTH = 50;
    public static final int HEIGHT = 50;

    public ArrayList<Blocks> blocks;

    public World() {

        blocks = new ArrayList<Blocks>();

        // parede superior
        for (int i = 0; i < 20; i++) {
            blocks.add(new Blocks(i * 32, 0, 32, 32, Color.GRAY));
        }

        // parede inferior
        for (int i = 0; i < 20; i++) {
            blocks.add(new Blocks(i * 32, 320, 32, 32, Color.GRAY));
        }

        // parede esquerda
        for (int i = 0; i < 10; i++) {
            blocks.add(new Blocks(0, i * 32, 32, 32, Color.GRAY));
        }

        // parede direita
        for (int i = 0; i < 10; i++) {
            blocks.add(new Blocks(608, i * 32, 32, 32, Color.GRAY));
        }
    }

    public void render(Graphics g) {

        for (int i = 0; i < blocks.size(); i++) {
            blocks.get(i).render(g);
        }
    }

    public boolean isFree(int nextX, int nextY) {

        Rectangle playerNext = new Rectangle(nextX, nextY, 32, 32);

        for (int i = 0; i < blocks.size(); i++) {
            Blocks currentBlock = blocks.get(i);

            if (playerNext.intersects(currentBlock.getBounds())) {
                return false;
            }
        }
        return true;
    }
}