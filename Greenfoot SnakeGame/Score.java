
import greenfoot.*;

public class Score extends Actor {
    private int points = 0;

    public Score() {
        updateImage();
    }

    public void increment(int n) {
        points += n;
        updateImage();
    }

    private void updateImage() {
        GreenfootImage img = new GreenfootImage(120, 30);
        img.setColor(new Color(255,255,255,200));
        img.fillRect(0,0,120,30);
        img.setColor(Color.BLACK);
        img.drawString("Score: " + points, 6, 20);
        setImage(img);
    }
}
