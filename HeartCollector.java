import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.Random;
import java.util.ArrayList;

public class HeartCollector extends JPanel implements ActionListener, KeyListener {
    private int boyX = 225;
    private int boyY = 400;
    private int heartX;
    private int heartY;
    private int score = 0;
    private int lives = 3;
    private boolean gameOver = false;
    private long startTime;
    private ArrayList<Particle> particles = new ArrayList<Particle>();
    
    private int gameSpeed = 3;
    private int frameCount = 0;
    private Timer gameTimer;
    private Random random = new Random();
    
    public HeartCollector() {
        this.setPreferredSize(new Dimension(600, 700));
        this.setBackground(new Color(45, 52, 54));
        this.setFocusable(true);
        this.setFocusTraversalKeysEnabled(false);
        this.addKeyListener(this);
        this.requestFocus();
        
     
        this.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                requestFocus();
            }
        });
        
      
        heartX = 275;
        heartY = 140;
        startTime = System.currentTimeMillis();
        
        // Game timer
        gameTimer = new Timer(20, this);
        gameTimer.start();
    }
    
    private void spawnNewHeart() {
        heartX = random.nextInt(550);
        heartY = 140;
    }
    
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // background
        g2d.setColor(new Color(45, 52, 54));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        // title
        g2d.setFont(new Font("Arial", Font.BOLD, 32));
        g2d.setColor(new Color(255, 195, 0));
        g2d.drawString("Heart Collector", 160, 45);
        
        // game area
        g2d.setColor(new Color(55, 62, 64));
        g2d.fillRect(20, 120, 560, 500);
        g2d.setStroke(new BasicStroke(2));
        g2d.setColor(new Color(255, 71, 87));
        g2d.drawRect(20, 120, 560, 500);
        
        if (!gameOver) {
            //  falling heart
            drawHeart(g2d, heartX, heartY, 30);
            
            // boy
            drawBoy(g2d, boyX, boyY);
        }
        
        //  score
        g2d.setFont(new Font("Arial", Font.BOLD, 48));
        g2d.setColor(new Color(255, 195, 0));
        g2d.drawString(String.valueOf(score), 250, 660);
        
        //  lives
        g2d.setFont(new Font("Arial", Font.PLAIN, 14));
        g2d.setColor(new Color(255, 255, 255));
        g2d.drawString("Lives: " + lives, 50, 80);
        
        if (gameOver) {
            drawGameOverScreen(g2d);
        }
    }
    
    private void drawGameOverScreen(Graphics2D g2d) {
      
        g2d.setColor(new Color(0, 0, 0, 230));
        g2d.fillRect(0, 0, getWidth(), getHeight());
        
        
        g2d.setColor(new Color(255, 71, 87));
        g2d.setStroke(new BasicStroke(3));
        g2d.drawRect(80, 150, 440, 400);
        
        // Game Over 
        g2d.setFont(new Font("Arial", Font.BOLD, 60));
        g2d.setColor(new Color(255, 71, 87));
        FontMetrics fm = g2d.getFontMetrics();
        String gameOverStr = "GAME OVER";
        int x = (getWidth() - fm.stringWidth(gameOverStr)) / 2;
        g2d.drawString(gameOverStr, x, 220);
        
        // Final score
        g2d.setFont(new Font("Arial", Font.BOLD, 40));
        g2d.setColor(new Color(255, 195, 0));
        String finalScore = "Score: " + score;
        fm = g2d.getFontMetrics();
        x = (getWidth() - fm.stringWidth(finalScore)) / 2;
        g2d.drawString(finalScore, x, 290);
        
        // Restart 
        g2d.setFont(new Font("Arial", Font.PLAIN, 20));
        g2d.setColor(new Color(255, 195, 0));
        String restartStr = "Press SPACE to Restart";
        fm = g2d.getFontMetrics();
        x = (getWidth() - fm.stringWidth(restartStr)) / 2;
        g2d.drawString(restartStr, x, 360);
        
        // Exit
        g2d.setFont(new Font("Arial", Font.PLAIN, 16));
        g2d.setColor(new Color(200, 200, 200));
        String exitStr = "Press ESC to Exit";
        fm = g2d.getFontMetrics();
        x = (getWidth() - fm.stringWidth(exitStr)) / 2;
        g2d.drawString(exitStr, x, 400);
    }
    
    private void drawHeart(Graphics2D g2d, int x, int y, int size) {
        g2d.setColor(new Color(255, 71, 87));
        
        int halfSize = size / 2;
        g2d.fillOval(x, y, halfSize, halfSize);
        g2d.fillOval(x + halfSize, y, halfSize, halfSize);
        
        int[] xPoints = {x, x + size, x + size / 2};
        int[] yPoints = {y + halfSize, y + halfSize, y + size + 5};
        g2d.fillPolygon(xPoints, yPoints, 3);
    }
    
    private void drawBoy(Graphics2D g2d, int x, int y) {
        // Head 
        g2d.setColor(new Color(255, 220, 180));
        g2d.fillOval(x + 15, y - 15, 25, 25);
        
        // Body 
        g2d.setColor(new Color(70, 130, 180));
        g2d.fillRect(x + 12, y + 12, 26, 30);
        
      
	  
        // Arms
        g2d.setColor(new Color(255, 220, 180));
        g2d.fillRect(x + 2, y + 15, 10, 20);
        g2d.fillRect(x + 38, y + 15, 10, 20);
        
        // Legs
        g2d.setColor(new Color(50, 50, 100));
        g2d.fillRect(x + 12, y + 42, 8, 15);
        g2d.fillRect(x + 30, y + 42, 8, 15);
        
        // Shoes
        g2d.setColor(new Color(30, 30, 30));
        g2d.fillRect(x + 12, y + 57, 8, 5);
        g2d.fillRect(x + 30, y + 57, 8, 5);
        
        // Eyes
        g2d.setColor(Color.BLACK);
        g2d.fillOval(x + 19, y - 8, 4, 4);
        g2d.fillOval(x + 27, y - 8, 4, 4);
        
        // Mouth
        g2d.setColor(new Color(100, 50, 50));
        g2d.drawLine(x + 22, y - 2, x + 25, y - 2);
    }
    
    public void actionPerformed(ActionEvent e) {
        if (gameOver) {
            repaint();
            return;
        }
        
        frameCount++;
        
        // heart position
        heartY += gameSpeed;
        
        
        if (heartY + 30 >= boyY && heartY <= boyY + 54 &&
            heartX + 30 >= boyX && heartX <= boyX + 50) {
            score += 10;
            spawnNewHeart();
        }
        
        
        if (heartY > 620) {
            lives--;
            if (lives <= 0) {
                gameOver = true;
            } else {
                spawnNewHeart();
            }
        }
        
        repaint();
    }
    
    public void keyPressed(KeyEvent e) {
        int keyCode = e.getKeyCode();
        
        // game over restart
        if (gameOver) {
            if (keyCode == KeyEvent.VK_SPACE) {
                resetGame();
                return;
            } else if (keyCode == KeyEvent.VK_ESCAPE) {
                System.exit(0);
                return;
            }
        }
        
        // movements
        if (!gameOver) {
            if (keyCode == KeyEvent.VK_LEFT && boyX > 20) {
                boyX -= 20;
            }
            if (keyCode == KeyEvent.VK_RIGHT && boyX < 530) {
                boyX += 20;
            }
        }
    }
    
    public void keyReleased(KeyEvent e) {}
    public void keyTyped(KeyEvent e) {}
    
    private void resetGame() {
        boyX = 225;
        boyY = 400;
        score = 0;
        lives = 3;
        gameSpeed = 3;
        gameOver = false;
        frameCount = 0;
        particles.clear();
        startTime = System.currentTimeMillis();
        spawnNewHeart();
        repaint();
    }
    
    private class Particle {
        private int x, y;
        public Particle(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                JFrame frame = new JFrame("Heart Collector");
                HeartCollector game = new HeartCollector();
                frame.add(game);
                frame.pack();
                frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                frame.setLocationRelativeTo(null);
                frame.setResizable(false);
                frame.setVisible(true);
                game.requestFocus();
            }
        });
    }
}
