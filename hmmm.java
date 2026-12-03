import java.awt.*;
import javax.swing.*;


public class hmmm  extends JPanel {

    @Override

    protected void paintComponent(Graphics g) {

    super.paintComponent(g); 

    g.drawString("Hello from Swing!", 50, 50);

        
    }

    public static void main(String[] args) {

        // Run the GUI on the Event Dispatch Thread (Best Practice)

        SwingUtilities.invokeLater(() -> new hmmm());

            JFrame frame = new JFrame("My App");

    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

    frame.setSize(400, 300);

    frame.add(new hmmm());

    frame.setVisible(true);

    }

}

    
