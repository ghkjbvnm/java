import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class MyPanel_en extends JPanel implements KeyListener, ActionListener {
    // Game parameters
    private static final int GRID_SIZE = 25;
    private static final int WIDTH = 700;
    private static final int HEIGHT = 800;
    private static final int COLS = WIDTH / GRID_SIZE;
    private static final int ROWS = HEIGHT / GRID_SIZE;

    // Declare variables for food position
    int foodX;
    int foodY;
    // Declare a random number generator
    Random random = new Random();

    // Declare initial value for snake length
    int len = 3;
    // Declare arrays to store snake x and y coordinates
    int[] snakeX = new int[COLS * ROWS];
    int[] snakeY = new int[COLS * ROWS];
    // Declare enum variable to indicate current snake head direction
    Direction direction = Direction.right; // Default direction is right

    // Declare a variable to mark game state, false means not started, true means started
    boolean isStart = false;

    // Create a timer
    Timer timer = new Timer(100, this); // this must implement ActionListener interface

    public MyPanel_en() {
        // Initialize snake head and body initial values
        snakeX[0] = 100;
        snakeY[0] = 100;

        snakeX[1] = 75;
        snakeY[1] = 100;

        snakeX[2] = 50;
        snakeY[2] = 100;

        // Set focusable to true
        this.setFocusable(true);
        // Add listener
        this.addKeyListener(this); // this represents MyPanel, this class needs to implement KeyListener class and override three methods
        // Start timer
        timer.start(); // Call actionPerformed method

        // Generate food X and Y coordinate positions
        foodX = random.nextInt(COLS - 1) * GRID_SIZE;
        foodY = random.nextInt(ROWS - 1) * GRID_SIZE;
    }

    // Override paint component method
    @Override
    protected void paintComponent(Graphics g) { // This is a paint brush
        // Call parent class method to do some basic work
        super.paintComponent(g);
        // Set background color
        this.setBackground(Color.BLACK);
        
        // Draw game area
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, WIDTH, HEIGHT);
        
        // Draw grid lines (optional)
        g.setColor(Color.GRAY);
        for (int i = 0; i <= COLS; i++) {
            g.drawLine(i * GRID_SIZE, 0, i * GRID_SIZE, HEIGHT);
        }
        for (int i = 0; i <= ROWS; i++) {
            g.drawLine(0, i * GRID_SIZE, WIDTH, i * GRID_SIZE);
        }

        // Draw snake head
        g.setColor(Color.GREEN);
        g.fillRect(snakeX[0], snakeY[0], GRID_SIZE, GRID_SIZE);
        
        // Draw snake body
        g.setColor(Color.BLUE);
        for (int i = 1; i < len; i++) {
            g.fillRect(snakeX[i], snakeY[i], GRID_SIZE, GRID_SIZE);
        }

        // Draw food
        g.setColor(Color.RED);
        g.fillOval(foodX + 2, foodY + 2, GRID_SIZE - 4, GRID_SIZE - 4);

        // Display start message and set font and color
        if (!isStart) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("Arial", Font.BOLD, 30));
            g.drawString("Press Space to Start", 180, 400);
            g.drawString("Use Arrow Keys to Move", 170, 450);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    // Write logic in this method
    @Override
    public void keyPressed(KeyEvent e) { // KeyEvent keyboard event
        int keyCode = e.getKeyCode();
        if (keyCode == 32) { // Space key value is 32
            // Game state toggle (cannot write true directly)
            // Writing true means no matter how many times pressed, it's always true (we want press once to disappear, press twice to show)
            isStart = !isStart;
            // And repaint component
            repaint();
        } else if (keyCode == KeyEvent.VK_UP) { // Change snake head direction
            direction = Direction.top;
        } else if (keyCode == KeyEvent.VK_DOWN) {
            direction = Direction.bottom;
        } else if (keyCode == KeyEvent.VK_LEFT) {
            direction = Direction.left;
        } else if (keyCode == KeyEvent.VK_RIGHT) {
            direction = Direction.right;
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {

    }

    // Implement ActionListener override method, write movement logic inside
    @Override
    public void actionPerformed(ActionEvent e) {
        if (isStart) {
            // Move body (next one moves forward)
            for (int i = len - 1; i > 0; i--) {
                snakeX[i] = snakeX[i - 1];
                snakeY[i] = snakeY[i - 1];
            }

            // Move based on snake head direction
            switch (direction) {
                // Move up, x axis unchanged, y-25
                case top:
                    snakeY[0] -= GRID_SIZE;
                    if (snakeY[0] < 0) {
                        snakeY[0] = HEIGHT - GRID_SIZE;
                    }
                    break;
                // Move down, x axis unchanged, y+25
                case bottom:
                    snakeY[0] += GRID_SIZE;
                    if (snakeY[0] >= HEIGHT) {
                        snakeY[0] = 0;
                    }
                    break;
                // Move left, y axis unchanged, x-25
                case left:
                    snakeX[0] -= GRID_SIZE;
                    if (snakeX[0] < 0) {
                        snakeX[0] = WIDTH - GRID_SIZE;
                    }
                    break;
                // Move right, y axis unchanged, x+25
                case right:
                    snakeX[0] += GRID_SIZE;
                    if (snakeX[0] >= WIDTH) {
                        snakeX[0] = 0;
                    }
                    break;
            }

            // Check if snake head X coordinate matches food X coordinate, and snake head Y and food Y coordinates match, indicating food eaten
            if (snakeX[0] == foodX && snakeY[0] == foodY){
                // Snake length increases by 1
                len++;
                // Generate a new food
                foodX = random.nextInt(COLS - 1) * GRID_SIZE;
                foodY = random.nextInt(ROWS - 1) * GRID_SIZE;
            }

            // Repaint component
            repaint();
            // Restart timer
            timer.start(); // Call method every 100ms
        }
    }
}