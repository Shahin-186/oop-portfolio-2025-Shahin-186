
import javax.swing.*;
import java.awt.*;
import uk.ac.leedsbeckett.oop.LBUGraphics;

public class Mainclass {
    public static void main(String[] args) {
        JFrame frame = new JFrame("OOP Drawing");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        OOPDisplay graphics = new OOPDisplay();
        frame.add(graphics);
        frame.pack();
        frame.setVisible(true);

        graphics.about();
    }



    static class OOPDisplay extends LBUGraphics {
        @Override
        public void processCommand(String command) {

        }
    }
}