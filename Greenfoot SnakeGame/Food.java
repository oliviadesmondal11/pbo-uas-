import greenfoot.*;

public class Food extends Actor {
    public Food() {
        GreenfootImage img = new GreenfootImage(20,20);
        img.setColor(Color.RED);
        img.fillOval(4,4,12,12);
        setImage(img);
    }
    
}
