import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionListener;
import java.util.HashSet;

public class GamePanel extends JPanel implements MouseMotionListener, KeyListener {

    int x,y;
    int playerX = 500;
    DataLoader dataLoader;
    HashSet<Integer> keyEvent = new HashSet<>();

    GamePanel() {
        addMouseMotionListener(this);
        setFocusable(true);
        addKeyListener(this);
        requestFocus();
        dataLoader = new DataLoader();
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        for(Image currImage:dataLoader.getImages()){
            g.drawImage(currImage.getImage(), currImage.getX(), currImage.getY(),null);
        }

        //player
        g.setColor(Color.MAGENTA);
        g.fillRect(playerX,60, 50, 100);
        if (keyEvent.contains(KeyEvent.VK_D)) {
            for(Image currImage:dataLoader.getImages()){
                currImage.x -= 1;
            }
        }
        if (keyEvent.contains(KeyEvent.VK_A)) {
            for(Image currImage:dataLoader.getImages()){
                currImage.x += 1;
            }
        }
    }

    @Override
    public void mouseDragged(MouseEvent e) {

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        x = e.getX();
        y = e.getY();
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        keyEvent.add(e.getKeyCode());
    }

    @Override
    public void keyReleased(KeyEvent e) {
        keyEvent.remove(e.getKeyCode());
    }
}
