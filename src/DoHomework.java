import javax.swing.*;

public class DoHomework extends Weapon {
    private String name;
    private int damage;
    private ImageIcon img;


    public DoHomework() { //constructor
        name = "Do Homework";
        damage = 20;
    }

    public String getName() { //reutrns name
        return name;
    }
    public int getDamage() { //reutnrs damage
        return damage;
    }

    public Icon getImg() { //reutrns image
        img = new ImageIcon(getClass().getResource("/do_homework.png"));
        return img;
    }

    public int getCost() { //reutrns cost
        return 200;
    }

    public String getDesc() { //returns description
        return "100% chance to deal " + damage + " damage";
    }
}
