import javax.swing.*;

public class Miniboss extends Monster {
    private Coordinate coordinates;
    private ImageIcon img;
    private int health;

    public Miniboss (Coordinate c) { //constructor
        super(c);
        img = new ImageIcon(getClass().getResource("/miniboss.png"));
        coordinates = new Coordinate (c.getX(), c.getY());
        health = 100;
    }

    @Override
    ImageIcon getImg() { //returns img
        img = new ImageIcon(getClass().getResource("/miniboss.png"));
        return img;
    }

    public void decHealth(int damage) { //decHealth method (health mutator)
        health-=damage; //decrease health by amount of damage dealt on monster
        if (health<0) health = 0; // if health is less than 0, set health to 0
    }

    public String getName() { //returns name
        return "Miniboss";
    }
    public int getHealth() { //returns health
        return health;
    }
}
