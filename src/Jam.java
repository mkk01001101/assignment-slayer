import javax.swing.*; //import library

public class Jam  extends Player { //Player subclass Jam
    private static ImageIcon playerIcon; //player imageIcon
    private int health; //health field


    public Jam(Map m) { //Jam constructor
        super(m); //calls player constructor
        health = getMAX_HEALTH(); //set health to max health
    }

    public ImageIcon getPlayerIcon() { //return player icon
        playerIcon = new ImageIcon(getClass().getResource("/jam.png"));
        return playerIcon;
    }

    public String getName() { return "Jam"; } //return player name
    public int getMAX_HEALTH() { return 100; } //return max health

    public int getHealth() { return health; } //return player health



    public int decHealth(String m, int damage, boolean doDamage) { //decrease health method
        int d = damage; //set int d to damage

        if (m.equals("French") || m.equals("Boss")) d*=2; //if monster is french or boss

        if (doDamage) { //if doDamage is true
            health-=d; //decrease health
            if (health<0) health = 0; //set health to 0 if under 0
            if (health>getMAX_HEALTH()) health = getMAX_HEALTH(); //set health to maxhealth if over max health
        }

        return d; //return d
    }
}