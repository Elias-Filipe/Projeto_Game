package zeldaminiclone;

import javax.swing.*;
import java.awt.*;

public class Game extends Canvas{

    public Game(){
        JFrame frame = new JFrame();

        frame.add(this);
        frame.setSize(720, 480);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);

    }

}
