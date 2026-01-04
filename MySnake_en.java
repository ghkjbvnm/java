import javax.swing.*;

public class MySnake_en {

    public static void main(String[] args) {
        // Create a window
        JFrame frame = new JFrame("Snake Game - Java 17");
        // Specify window x and y relative positions and window width and height values
        frame.setBounds(500, 25, 700, 800);
        // Disable drag to resize
        frame.setResizable(false);
        // When click window close button, execute operation is exit
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Add canvas
        frame.add(new MyPanel_en());

        // Display the current window
        frame.setVisible(true);

    }
}