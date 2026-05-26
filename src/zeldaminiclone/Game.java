package zeldaminiclone;

import javax.swing.JFrame;
import java.awt.Canvas;
import java.awt.Graphics;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class Game extends Canvas
        implements Runnable, KeyListener {

    public static final int WIDTH = 720;
    public static final int HEIGHT = 480;

    public static Player player;
    public static World world;

    private Thread thread;

    private boolean isRunning = true;

    public Game() {

        JFrame frame = new JFrame("Zelda Mini Clone");

        frame.add(this);

        frame.setSize(WIDTH, HEIGHT);

        frame.setResizable(false);

        frame.setLocationRelativeTo(null);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        frame.setVisible(true);

        this.addKeyListener(this);

        this.requestFocus();

        player = new Player();

        world = new World();

        start();
    }

    public void start() {

        thread = new Thread(this);

        thread.start();
    }

    public void tick() {

        player.tick();
    }

    public void render() {

        Graphics g = getGraphics();

        g.clearRect(0, 0, getWidth(), getHeight());

        world.render(g);

        player.render(g);

        g.dispose();
    }

    @Override
    public void run() {

        while(isRunning) {

            tick();

            render();

            try {

                Thread.sleep(1000 / 60);

            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

        if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
            player.right = true;
        }

        if(e.getKeyCode() == KeyEvent.VK_LEFT) {
            player.left = true;
        }

        if(e.getKeyCode() == KeyEvent.VK_UP) {
            player.up = true;
        }

        if(e.getKeyCode() == KeyEvent.VK_DOWN) {
            player.down = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

        if(e.getKeyCode() == KeyEvent.VK_RIGHT) {
            player.right = false;
        }

        if(e.getKeyCode() == KeyEvent.VK_LEFT) {
            player.left = false;
        }

        if(e.getKeyCode() == KeyEvent.VK_UP) {
            player.up = false;
        }

        if(e.getKeyCode() == KeyEvent.VK_DOWN) {
            player.down = false;
        }
    }
}