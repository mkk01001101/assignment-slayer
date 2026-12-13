import javax.swing.*; //import library

public abstract class Monster { //Monster class
    public Coordinate coordinate; //coordinate field

    public Monster(Coordinate c) { //constructor
        coordinate = c; //sets coordinate to param c
    }

    abstract void decHealth(int damage); //abstract method to decrease monster health
    abstract ImageIcon getImg(); //abstract method to get image icon
    abstract String getName(); //abstract method to get name
    abstract int getHealth(); //getHealth accessor method


    public void dealDamage(Player p) { //dealDamage to player; 50% chance of hitting player
        int prob = (int) (Math.random()*100) + 1;
        if (prob>50) p.decHealth(this.getName(), 5, true);
    }
}