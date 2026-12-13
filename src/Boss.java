import javax.swing.*;

public class Boss extends Monster {
    private Coordinate coordinates;
    private ImageIcon img;
    private int health;

    public Boss (Coordinate c) {
        super(c);
        img = new ImageIcon(getClass().getResource("/boss.png"));
        coordinates = new Coordinate (c.getX(), c.getY());
        health = 200;
    }

    public void decHealth(int damage) { //decHealth method (health mutator)
        health-=damage; //decrease health by amount of damage dealt on monster
        if (health<0) health = 0; // if health is less than 0, set health to 0
    }

    @Override
    ImageIcon getImg() {
        img = new ImageIcon(getClass().getResource("/boss.png"));
        return img;
    }

    public String getName() {
        return "Boss";
    }
    public int getHealth() {
        return health;
    }
}
