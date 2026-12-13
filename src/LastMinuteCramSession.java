import javax.swing.*; //import library

public class LastMinuteCramSession extends Weapon { //weapon subclass
    private String name; //name field
    private int damage; //damage field
    private ImageIcon img; //img field

    public LastMinuteCramSession() { //constructor
        name = "Last Minute Cram Session"; //set name
        damage = 50; //set damage
    }

    public String getName() {
        return name;
    } //returns name

    public int getDamage() {
        return damage;
    } //returns damage

    public Icon getImg() { //returns img
        img = new ImageIcon(getClass().getResource("/last_minute_cram_session.png"));
        return img;
    }

    public int getCost() {
        return 500;
    } //returns cost of item, 500 in this case

    public String getDesc() {
        return "40% chance to deal " + damage + " damage, also deals 10 damage to player"; //returns description of weapon
    }
}
