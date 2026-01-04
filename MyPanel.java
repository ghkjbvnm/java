import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.util.Random;

public class MyPanel extends JPanel implements KeyListener, ActionListener {
    // 游戏参数
    private static final int GRID_SIZE = 25;
    private static final int WIDTH = 700;
    private static final int HEIGHT = 800;
    private static final int COLS = WIDTH / GRID_SIZE;
    private static final int ROWS = HEIGHT / GRID_SIZE;

    // 声明两个变量表示食物的位置
    int foodX;
    int foodY;
    // 声明一个随机数
    Random random = new Random();

    // 声明一个初始值，表示蛇的长度为3
    int len = 3;
    // 声明两个数组分别存放蛇的x和y的坐标
    int[] snakeX = new int[COLS * ROWS];
    int[] snakeY = new int[COLS * ROWS];
    // 声明枚举变量，标识当前的蛇头方向
    Direction direction = Direction.right; // 假设默认是向下

    // 声明一个变量，标记游戏的状态，当为false时，表示没有开始游戏，true表示开始游戏
    boolean isStart = false;

    // 创建一个定时器
    Timer timer = new Timer(100, this); // this必须实现ActionListener接口

    public MyPanel() {
        // 初始化蛇的头部和身体的初始值
        snakeX[0] = 100;
        snakeY[0] = 100;

        snakeX[1] = 75;
        snakeY[1] = 100;

        snakeX[2] = 50;
        snakeY[2] = 100;

        // 设置获取焦点为true
        this.setFocusable(true);
        // 添加监听
        this.addKeyListener(this); // this代表的是MyPanel，这个类要实现KeyListener类，并重写三个方法
        // 启动定时器
        timer.start(); // 去调用actionPerformed方法

        // 生成食物foodX和foodY坐标位置
        foodX = random.nextInt(COLS - 1) * GRID_SIZE;
        foodY = random.nextInt(ROWS - 1) * GRID_SIZE;
    }

    // 重写画组件的方法
    @Override
    protected void paintComponent(Graphics g) { // 是一个画笔
        // 调用父类值的方法做一些基本工作
        super.paintComponent(g);
        // 设置背景颜色
        this.setBackground(Color.BLACK);
        
        // 绘制游戏区域
        g.setColor(Color.DARK_GRAY);
        g.fillRect(0, 0, WIDTH, HEIGHT);
        
        // 绘制网格线（可选）
        g.setColor(Color.GRAY);
        for (int i = 0; i <= COLS; i++) {
            g.drawLine(i * GRID_SIZE, 0, i * GRID_SIZE, HEIGHT);
        }
        for (int i = 0; i <= ROWS; i++) {
            g.drawLine(0, i * GRID_SIZE, WIDTH, i * GRID_SIZE);
        }

        // 绘制蛇头
        g.setColor(Color.GREEN);
        g.fillRect(snakeX[0], snakeY[0], GRID_SIZE, GRID_SIZE);
        
        // 绘制蛇身
        g.setColor(Color.BLUE);
        for (int i = 1; i < len; i++) {
            g.fillRect(snakeX[i], snakeY[i], GRID_SIZE, GRID_SIZE);
        }

        // 绘制食物
        g.setColor(Color.RED);
        g.fillOval(foodX + 2, foodY + 2, GRID_SIZE - 4, GRID_SIZE - 4);

        // 放上开始提示的信息，并设置字体和颜色
        if (!isStart) {
            g.setColor(Color.WHITE);
            g.setFont(new Font("宋体", Font.BOLD, 30));
            g.drawString("按空格键开始游戏", 150, 400);
            g.drawString("使用方向键控制蛇", 180, 450);
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    // 在此方法中编写逻辑
    @Override
    public void keyPressed(KeyEvent e) {// KeyEvent键盘事件
        int keyCode = e.getKeyCode();
        if (keyCode == 32) { // 空格键的值是32
            // 游戏状态取反（一定不能直接写true）
            // 写true，无论按下几次一直都是true（我们要的是按一下消失，按两下显示）
            isStart = !isStart;
            // 并重新画组件
            repaint();
        } else if (keyCode == KeyEvent.VK_UP) { // 改变蛇头的方向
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

    // 实现ActionListener重写的方法，在里面编写移动的逻辑
    @Override
    public void actionPerformed(ActionEvent e) {
        if (isStart) {
            // 移动身体（后一个往前移）
            for (int i = len - 1; i > 0; i--) {
                snakeX[i] = snakeX[i - 1];
                snakeY[i] = snakeY[i - 1];
            }
           /* // 假如蛇头水平向右移动，则当前蛇头向前+25
            snakeX[0] += 25;
            // 判断，当前蛇头的值超出700，则x值从0开始
            if (snakeX[0]>=700){
                snakeX[0]=0;
            }*/

            // 根据蛇头的方向进行移动
            switch (direction) {
                // 向上，x轴不变，y-25
                case top:
                    snakeY[0] -= GRID_SIZE;
                    if (snakeY[0] < 0) {
                        snakeY[0] = HEIGHT - GRID_SIZE;
                    }
                    break;
                // 向下移，x轴不变，y+25
                case bottom:
                    snakeY[0] += GRID_SIZE;
                    if (snakeY[0] >= HEIGHT) {
                        snakeY[0] = 0;
                    }
                    break;
                // 向左移，y轴不变，x-25
                case left:
                    snakeX[0] -= GRID_SIZE;
                    if (snakeX[0] < 0) {
                        snakeX[0] = WIDTH - GRID_SIZE;
                    }
                    break;
                // 向右移，y轴不变，x+25
                case right:
                    snakeX[0] += GRID_SIZE;
                    if (snakeX[0] >= WIDTH) {
                        snakeX[0] = 0;
                    }
                    break;
            }

            // 判断蛇头x和食物x的坐标是否一致，并且蛇头y和食物y坐标一致，表示吃到食物
            if (snakeX[0] == foodX && snakeY[0] == foodY){
                // 蛇的长度加1
                len++;
                // 在重新生成一个新的食物
                foodX = random.nextInt(COLS - 1) * GRID_SIZE;
                foodY = random.nextInt(ROWS - 1) * GRID_SIZE;
            }

            // 重新画组件
            repaint();
            // 重新启动定时器
            timer.start(); // 100毫秒就调用一次方法
        }
    }
}