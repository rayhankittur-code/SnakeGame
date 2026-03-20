import javax.swing.*;
public class GameFrame extends JFrame {
    GameFrame() {
      this.add(new GamePanel()); 
      this.setTitle("RayhanSnake.Java"); 
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
    public static void main(String[] args) {
    new GameFrame();
    }
}

