
import greenfoot.*;

public class YouLose extends Actor {
    public YouLose() {
        GreenfootImage img = new GreenfootImage(200, 60);
        img.setColor(Color.BLACK);
        img.fill();
        img.setColor(Color.RED);
        img.drawString("YOU LOSE", 70, 35);
        setImage(img);
    }
}
