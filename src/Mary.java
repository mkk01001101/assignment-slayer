import javax.swing.*; //import library

public class Mary  extends Player { //Mary subclass extends Player class
    private static ImageIcon playerIcon; //player imageIcon
    private int health; //health field

    public Mary(Map m) { //Mary constructor
        super(m); //call player constructor
        health = getMAX_HEALTH(); //set health to max health
    }

    public ImageIcon getPlayerIcon() { //returns player imageicon
        playerIcon = new ImageIcon(getClass().getResource("/mary.png"));
        return playerIcon;
    }
    public String getName() { return "Mary"; } //return player name
    public int getMAX_HEALTH() { return 50; } //returns player max health
    public int getHealth() { return health; } //returns player health



    public int decHealth(String m, int damage, boolean doDamage) { //decHealth method
        int d = damage; //set int d to damage

        if (m.equals("Chem") || m.equals("English") ||  m.equals("Boss")) d*=2; //if monster is chem, english, or boss

        if (doDamage) { //if doDamage is true
            health-=d; //decrease health
            if (health<0) health = 0; //if health under 0 set to 0
            if (health>getMAX_HEALTH()) health = getMAX_HEALTH(); //if health over max, set to max
        }

        return d; //return d
    }
}