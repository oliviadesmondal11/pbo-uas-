
import greenfoot.*;

public class MyWorld extends World {

    private Score score;
    private YouLose youLose;

    public MyWorld() {    
        super(30, 20, 20); // 30x20 grid, 20px cells
        score = new Score();
        youLose = new YouLose();
        prepare();
    }

    private void prepare() {
        Player player = new Player();
        addObject(player, 15, 10); // center-ish
        addObject(score, 3, 1);
        spawnFood();
    }

    public void spawnFood() {
        Food f = new Food();
        int x = Greenfoot.getRandomNumber(getWidth());
        int y = Greenfoot.getRandomNumber(getHeight());
        addObject(f, x, y);
    }

    public void gameOver() {
        addObject(youLose, getWidth()/2, getHeight()/2);
        Greenfoot.stop();
    }

    public Score getScore() {
        return score;
    }
}
