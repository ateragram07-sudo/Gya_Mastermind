package pack1;

import javax.swing.*;

public class SpelFönster extends JFrame {
    public SpelFönster(){
        super("Mastermind");
        setSize(400,300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }
    public void visaFönster(){
        setVisible(true);
    }
}
