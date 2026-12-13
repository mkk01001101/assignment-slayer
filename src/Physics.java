import javax.swing.*;

public class Physics extends Monster {
    private ImageIcon img;
    private int health;

    public Physics (Coordinate c) { //coordinate
        super(c);
        img = new ImageIcon(getClass().getResource("/physics.png"));
        health = 50;
    }

    @Override
    public ImageIcon getImg() { //returns img
        img = new ImageIcon(getClass().getResource("/physics.png"));
        return img;
    }

    public void decHealth(int damage) { //decHealth method (health mutator)
        health-=damage; //decrease health by amount of damage dealt on monster
        if (health<0) health = 0; // if health is less than 0, set health to 0
    }

    public String getName() { //returns name
        return "Physics";
    }
    public int getHealth() { //returns health
        return health;
    }
}
