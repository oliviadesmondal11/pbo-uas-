
import greenfoot.*;
import java.util.*;

public class Player extends Actor {
    int dx = 1, dy = 0;
    int grow = 0;
    int moveDelay = 6;
    int timer = 0;
    java.util.List<Tail> body = new ArrayList<Tail>();

    public Player() {
        GreenfootImage img = new GreenfootImage(20, 20);
        img.setColor(new Color(34,139,34)); // head green
        img.fillOval(1,1,18,18); // rounded head
        img.setColor(Color.BLACK);
        img.fillOval(12,6,3,3); // eye
        setImage(img);
    }

    public void act() {
        timer++;
        handleInput();
        if (timer >= moveDelay) {
            moveSnake();
            eatFood();
            checkSelfCollision();
            checkWallCollision();
            timer = 0;
        }
    }

    private void handleInput() {
        if (Greenfoot.isKeyDown("up") && dy != 1)  { dx = 0; dy = -1; }
        if (Greenfoot.isKeyDown("down") && dy != -1){ dx = 0; dy = 1; }
        if (Greenfoot.isKeyDown("left") && dx != 1) { dx = -1; dy = 0; }
        if (Greenfoot.isKeyDown("right") && dx != -1){ dx = 1; dy = 0; }
    }

    private void moveSnake() {
        int oldX = getX();
        int oldY = getY();
        setLocation(oldX + dx, oldY + dy);

        if (grow > 0) {
            Tail t = new Tail();
            getWorld().addObject(t, oldX, oldY);
            body.add(0, t);
            grow--;
        } else if (!body.isEmpty()) {
            Tail last = body.remove(body.size() - 1);
            last.setLocation(oldX, oldY);
            body.add(0, last);
        }
    }

    private void eatFood() {
        Food f = (Food)getOneIntersectingObject(Food.class);
        if (f != null) {
            getWorld().removeObject(f);
            grow += 1;
            ((MyWorld)getWorld()).spawnFood();
            ((MyWorld)getWorld()).getScore().increment(1);
        }
    }

    private void checkSelfCollision() {
        for (Tail t : body) {
            if (getX() == t.getX() && getY() == t.getY()) {
                ((MyWorld)getWorld()).gameOver();
            }
        }
    }

    private void checkWallCollision() {
        if (getX() < 0 || getY() < 0 || getX() >= getWorld().getWidth() || getY() >= getWorld().getHeight()) {
            ((MyWorld)getWorld()).gameOver();
        }
    }
}
