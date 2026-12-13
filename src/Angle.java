import javax.swing.*; //import library

public class Angle extends Player { //player subclass Angle
    private static ImageIcon playerIcon; //imageIcon field
    private int health; //health field

    public Angle(Map m) { //constructor
        super(m); //call Player constructor
        health = getMAX_HEALTH(); //set health to max health
    }


    public ImageIcon getPlayerIcon() { //get player icon; returns appropriate player ImageIcon
        playerIcon = new ImageIcon(getClass().getResource("/angle.png"));
        return playerIcon;
    }
    public String getName() { return "Angle"; } //returns name
    public int getMAX_HEALTH() { return 200; } //returns max health

    public int getHealth() { return health; } //returns player health


    public int decHealth(String m, int damage, boolean doDamage) { //decrease player health
        int d = damage; //set int d to damage

        if (m.equals("Boss")) d*=2; //if monster is a boss

        if (doDamage) { //if doDamage is true
            health-=d; //decrease health
            if (health<0) health = 0; //if health is under 0, set to 0
            if (health>getMAX_HEALTH()) health = getMAX_HEALTH(); //if health is over max health, set to max health
        }

        return d; //returns d
    }
}