import javax.swing.*;

public class Chem extends Monster {
    private ImageIcon img;
    private int health;

    public Chem (Coordinate c) { //constrcutor
        super(c);
        img = new ImageIcon(getClass().getResource("/химия.png"));
        health = 50;
    }

    @Override
    public ImageIcon getImg() { //get image
        img = new ImageIcon(getClass().getResource("/химия.png"));
        return img;
    }

    public void decHealth(int damage) { //decHealth method (health mutator)
        health-=damage; //decrease health by amount of damage dealt on monster
        if (health<0) health = 0; // if health is less than 0, set health to 0
    }

    public String getName() { //returns name
        return "Chem";
    }

    public int getHealth() { //reutrns health
        return health;
    }
}
