import javax.swing.*; //import library

public class Treasure { //treasure class
    public Coordinate coordinates; //fields
    private ImageIcon img; //fields
    private int money; //fields
    Weapon weapon; //fields

    public Treasure(Coordinate c) { //constructor
        img = new ImageIcon(getClass().getResource("/treasure.png")); //sets imageicon
        coordinates = new Coordinate (c.getX(), c.getY()); //assigns coordinates


        money = 0; //set amount of money to 0
        weapon = null; //set weapon to null

        money = ((int) (Math.random()*5) + 1) * 5; //can get anywhere from 5 to 25 coins
    }

    public ImageIcon getImg() { return img; } //return image icon
    public int getMoney() { return money; } //return amount of money in treasure
    public int heal() { return 5; } //return 5

    public Weapon getWeapon() { //gets weapon
        int p = (int) (Math.random()*100) + 1; //rand num for probabiltiy


        if (p<4) { //4% chance for the following:
            int w = (int) (Math.random()*3) + 1; //generate random nubmer out of 1-3

            switch (w) {
                case 1 -> weapon = new DoHomework(); //if rand number was 1 or 2 weapon is Do Homework
                case 2 -> weapon = new DoHomework();
                case 3 -> weapon = new Study(); //if rand number was 3 weapon is Study
            }
        }

        return weapon; //returns weapon
    }
}
