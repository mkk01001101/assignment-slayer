import javax.swing.*;

public class TakeTest extends Weapon {
    private String name;
    private int damage;
    private ImageIcon img;


    public TakeTest() {
        name = "Take Test";
        damage = 40;
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    public Icon getImg() {
        img = new ImageIcon(getClass().getResource("/take_test.png"));
        return img;
    }

    public int getCost() {
        return 300;
    }

    public String getDesc() {
        return "100% chance to deal " + damage + " damage";
    }
}
