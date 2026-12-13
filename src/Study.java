import javax.swing.*;

public class Study extends Weapon {
    private String name;
    private int damage;
    private ImageIcon img;


    public Study() { //constructor
        name = "Study";
        damage = 30;
    }

    public String getName() { //returns name
        return name;
    }

    public int getDamage() { //returns damage
        return damage;
    }

    public Icon getImg() { //returns img
        img = new ImageIcon(getClass().getResource("/study.png"));
        return img;
    }

    public int getCost() { //returns cost
        return 250;
    }

    public String getDesc() { //returns desc
        return "100% chance to deal " + damage + " damage";
    }
}
