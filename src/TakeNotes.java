import javax.swing.*;

public class TakeNotes extends Weapon {

    private String name;
    private int damage;
    private ImageIcon img;

    public TakeNotes() {
        name = "Take Notes";
        damage = 10;
    }

    public String getName() { //returns name
        return name;
    }

    public int getDamage() { //returns damage
        return damage;
    }

    public Icon getImg() { //returns image
        img = new ImageIcon(getClass().getResource("/take_notes.png"));
        return img;
    }

    public int getCost() { //returns cost
        return 0;
    }

    public String getDesc() { //returns desc
        return "100% chance to deal " + damage + " damage";
    }
}
