
import greenfoot.*;

public class Tail extends Actor {
    public Tail() {
        GreenfootImage img = new GreenfootImage(20,20);
        img.setColor(new Color(0,120,0));
        img.fillRect(2,2,16,16); // square block with padding
        setImage(img);
    }
}
