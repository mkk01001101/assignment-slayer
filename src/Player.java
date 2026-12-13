import javax.swing.*; //import library
import java.util.ArrayList; //import library

public abstract class Player { //player class
    private int health; //health var
    public boolean shield; //if shield is in use, this is true; else false
    private int money; //var for number of coins
    private ArrayList<Weapon> weapons = new ArrayList<Weapon>(); //arraylist for all weapons owned
    private Coordinate currentPosition; //Coordinate for current position of player label on screen
    private Weapon equippedWeapon; //equipped weapon variable
    public boolean specialItem; //special item boolean; true if found, else otherwise

    public Player(Map m) { //constructor for player, set everything to default
        health = 100; //set health to 100
        money = 100; //set money to 100
        weapons.add(new TakeNotes()); //set weapon to take notes
        currentPosition = new Coordinate(m.start1.getX(), m.start1.getY()); //set currentPosition to starting coordinates on map1
        equippedWeapon = weapons.get(0); //set equipped weapon to first weapon in weapons (empty)
        specialItem = false; //set specialItem boolean to false
    }

    abstract ImageIcon getPlayerIcon(); //abstract method for getting player icon
    abstract String getName(); //abstract method for getting player name
    public abstract int getMAX_HEALTH(); //abstract method for getting max health of player


    public int getHealth() {
        return health;
    } //method for getting health


    public int decHealth(String m, int damage, boolean doDamage) { //decHealth method
        this.health-=damage; //decrease health by damage param
        if (health<0) { health = 0; } //if health is less than 0 now, set it to 0

        return damage; //return damage done
    }

    public void move(char dir, JLabel pL) { //move method
        if (dir == 'R') { //if moving right
            pL.setBounds(pL.getX()+74, pL.getY(), pL.getWidth(), pL.getHeight()); //change coordinates
            this.setCurrentPosition(pL.getX(), pL.getY()); //update current position
        } else if (dir == 'L') { //else if moving left
            pL.setBounds(pL.getX()-74, pL.getY(), pL.getWidth(), pL.getHeight()); //change coordinates
            this.setCurrentPosition(pL.getX(), pL.getY()); //update current position
        } else if (dir == 'U') { //else if moving up
            pL.setBounds(pL.getX(), pL.getY()-75, pL.getWidth(), pL.getHeight()); //change coordinates
            this.setCurrentPosition(pL.getX(), pL.getY()); //update current position
        } else if (dir == 'D') { //else if moving down
            pL.setBounds(pL.getX(), pL.getY()+75, pL.getWidth(), pL.getHeight()); //change coordinates
            this.setCurrentPosition(pL.getX(), pL.getY()); //update current position
        }
    }

    public int fightMonster(char c, JLabel pL, JLayeredPane p) { //fight monster
        String[] responses = {"attack", "shield", "heal"}; //different button labels
        int chosenAction; //chosen action int, gets the response from the option dialog
        int playerPosX = 0, playerPosY = 0; //player position: x and y
        int forLoopSize = 0; //size of for loop
        Monster m = null; //set monster m to null

        if (Main.m.whichMap == 1) forLoopSize = Main.m.monsters1.size(); //if currently on map1, set for loop size to monsters1 arraylist length
        else if (Main.m.whichMap == 2) forLoopSize = Main.m.monsters2.size(); //else if currently on map2, set for loop size to monsters2 arraylist length

        if (c == 'R') { //if character is moving right
            playerPosX = Main.player.getCurrentPosition().getX()+74;  playerPosY = Main.player.getCurrentPosition().getY(); //update x,y positions
        } else if (c == 'L') { //else if character is moving left
            playerPosX = Main.player.getCurrentPosition().getX()-74;  playerPosY = Main.player.getCurrentPosition().getY(); //update x,y positions
        } else if (c == 'U') { //else if character is moving up
            playerPosX = Main.player.getCurrentPosition().getX();   playerPosY = Main.player.getCurrentPosition().getY()-75; //update x,y positions
        } else if (c == 'D') { //else if character is moving down
            playerPosX = Main.player.getCurrentPosition().getX();   playerPosY = Main.player.getCurrentPosition().getY()+75; //update x,y positions
        }


        for (int i = 0; i<forLoopSize; i++) { //for loop
            if (Main.m.whichMap == 1) { //if on map1
                m = Main.m.monsters1.get(i); //set m equal to current monster in monster1 list
            } else if (Main.m.whichMap == 2) { //if on map2
                m = Main.m.monsters2.get(i); //set m equal to current monster in monster2 list
            }

            assert m != null;
            //if player x coordinate and y coordinate is equal to one of the monster coordinates in the monster list
            if (playerPosX == m.coordinate.getX() && playerPosY == m.coordinate.getY()) {

                while (Main.getPlayerHealth(this) > 0 && m.getHealth()>0) { //while both player and monster are alive
                    shield = false; //set shield to false

                    //popup with options to attack, shield, or heal
                    chosenAction = JOptionPane.showOptionDialog(null,
                            "Health: " + m.getHealth() + "\n\n\n" + this.getName() + "'s health: "
                                    + Main.getPlayerHealth(this) + " / " + this.getMAX_HEALTH(),
                            m.getName() + " vs " + this.getName(), JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE,
                            m.getImg(), responses, 0);

                    if (chosenAction == 0) attack(m); //if user wants to attack, attack
                    else if (chosenAction == 1) shield = true; //if user wants to shield, shield
                    else if (chosenAction == 2) healthRegen(); //if user wants to heal, call healthRegen

                    if ((chosenAction == 0 || chosenAction == 1 || chosenAction == 2) && !shield && m.getHealth()!=0) { //if chosen action is one of buttons and shield is not on
                        m.dealDamage(Main.player); //monster deals damage on player
                    }


                    if (m.getHealth() <= 0) { //if monster died
                        if (m.getName().equals("Miniboss")) { //if the monster is a miniboss
                            specialItem = true; //set specialItem to true

                            //popup that says that user got the special item
                            JOptionPane.showOptionDialog(null, "Congratulations, you have\nacquired a Report Card.",
                                    "Special Item Found!", JOptionPane.YES_OPTION, JOptionPane.INFORMATION_MESSAGE,
                                    new ImageIcon(getClass().getResource("/t_open.png")), new String[] {"OK"}, 0);
                        }

                        if (Main.m.whichMap == 1) p.remove(Main.monsterLabels1.get(i)); //if on map1, remove current monster's label from monsterLabels1
                        else if (Main.m.whichMap == 2) p.remove(Main.monsterLabels2.get(i)); //else if on map2, remove current monster's label from monsterLabels2
                        p.repaint(); p.revalidate(); //repaint, revalidate layered pane p

                        if (Main.m.whichMap == 1) Map.removeOnMap1(Map.cArrayGetI(m.coordinate), Map.cArrayGetJ(m.coordinate)); //if on map1, remove the monster from the map array
                        else if (Main.m.whichMap == 2) Map.removeOnMap2(Map.cArrayGetI(m.coordinate), Map.cArrayGetJ(m.coordinate)); //if on map2, remove the monster from the map array
                        Main.player.move(c, pL); //move to where the monster was
                        return 1; //return 1
                    }
                }
            }
        }

        return 0; //return 0 (if player died)
    }

    public int fightBoss (char c, JLabel pL, JLayeredPane p) { //fight Boss; everything same as fightMonster, but no loop because the boss has its own label
        String[] responses = {"attack", "shield", "heal"};
        int chosenAction;
        int playerPosX = 0, playerPosY = 0;
        Monster m = null;

        if (c == 'R') {
            playerPosX = Main.player.getCurrentPosition().getX()+74;  playerPosY = Main.player.getCurrentPosition().getY();
        } else if (c == 'L') {
            playerPosX = Main.player.getCurrentPosition().getX()-74;  playerPosY = Main.player.getCurrentPosition().getY();
        } else if (c == 'U') {
            playerPosX = Main.player.getCurrentPosition().getX();   playerPosY = Main.player.getCurrentPosition().getY()-75;
        } else if (c == 'D') {
            playerPosX = Main.player.getCurrentPosition().getX();   playerPosY = Main.player.getCurrentPosition().getY()+75;
        }



        if (playerPosX == Main.m.boss.coordinate.getX() && playerPosY == Main.m.boss.coordinate.getY()) {

            while (Main.getPlayerHealth(this)>0 && Main.m.boss.getHealth()>0) {
                shield = false;

                chosenAction = JOptionPane.showOptionDialog(null,
                        "Health: " + Main.m.boss.getHealth() + "\n\n\n" + this.getName() + "'s health: "
                                + Main.getPlayerHealth(this) + " / " + this.getMAX_HEALTH(),
                        Main.m.boss.getName() + " vs " + this.getName(), JOptionPane.YES_NO_CANCEL_OPTION, JOptionPane.INFORMATION_MESSAGE,
                        Main.m.boss.getImg(), responses, 0);

                if (chosenAction == 0) attack(Main.m.boss);
                else if (chosenAction == 1) shield = true;
                else if (chosenAction == 2) healthRegen();

                if ((chosenAction == 0 || chosenAction == 1 || chosenAction == 2) && !shield && Main.m.boss.getHealth()!=0) {
                    Main.m.boss.dealDamage(Main.player);
                }

                if (Main.m.boss.getHealth() <= 0) {
                    if (Main.m.whichMap == 1) p.remove(Main.bossLabel);
                    else if (Main.m.whichMap == 2) p.remove(Main.bossLabel);
                    p.repaint(); p.revalidate();
                    if (Main.m.whichMap == 1) Map.removeOnMap1(Map.cArrayGetI(Main.m.boss.coordinate), Map.cArrayGetJ(Main.m.boss.coordinate));
                    else if (Main.m.whichMap == 2) Map.removeOnMap2(Map.cArrayGetI(Main.m.boss.coordinate), Map.cArrayGetJ(Main.m.boss.coordinate));
                    Main.player.move(c, pL);
                    return 1;
                }
            }
        }

        return 0;
    }

    public void attack(Monster m) { //attack method;
        if (!equippedWeapon.getName().equals("Last Minute Cram Session")) { //if weapon is any weapon but last minute cram session
            m.decHealth(equippedWeapon.getDamage()); //just decrease monster health
        }

        //if weapon is lastMinuteCramSession, damage on monster = 50, health of player -= 10, chance of hitting = 40%
        else if (equippedWeapon.getName().equals("Last Minute Cram Session")) {
            int p = (int) (Math.random()*100) + 1; //generate random number from 1-100

            if (p <= 40) { //if p is less than 40
                m.decHealth(equippedWeapon.getDamage()); //decrease health of monster
                Main.player.decHealth(m.getName(), 10, true); //decrease health of player
            }
        }
    }

    public void healthRegen() { //regenerate health
        this.decHealth("", -5, true); //increase player health by 5
    }

    //treasure method; if there is a treasure where the player is going to move, open and remove the treasure, then move where it was

    public void treasure(JLayeredPane p, JLabel pL, char c) {
        boolean bool1 = false, bool2 = false;
        int xPos = Main.player.getCurrentPosition().getX();
        int yPos = Main.player.getCurrentPosition().getY();
        int treasureXPos, treasureYPos;

        if (Main.m.whichMap == 1) {
            for (int i = 0; i<Main.m.treasure1.size(); i++) {
                treasureXPos = Main.m.treasure1.get(i).coordinates.getX();
                treasureYPos = Main.m.treasure1.get(i).coordinates.getY();

                if (c == 'R') {
                    bool1 = xPos+74 == treasureXPos;
                    bool2 = yPos == treasureYPos;
                } else if (c == 'L') {
                    bool1 = xPos-74 == treasureXPos;
                    bool2 = yPos == treasureYPos;
                } else if (c == 'U') {
                    bool1 = xPos == treasureXPos;
                    bool2 = yPos-75 == treasureYPos;
                } else if (c == 'D') {
                    bool1 = xPos == treasureXPos;
                    bool2 = yPos+75 == treasureYPos;
                }

                if (bool1 && bool2) {
                    openAndRemoveTreasure(i, p);
                    Main.player.move(c, pL);
                    break;
                }
            }
        }
        else if (Main.m.whichMap == 2) {
            for (int i = 0; i<Main.m.treasure2.size(); i++) {
                treasureXPos = Main.m.treasure2.get(i).coordinates.getX();
                treasureYPos = Main.m.treasure2.get(i).coordinates.getY();

                if (c == 'R') {
                    bool1 = xPos+74 == treasureXPos;
                    bool2 = yPos == treasureYPos;
                } else if (c == 'L') {
                    bool1 = xPos-74 == treasureXPos;
                    bool2 = yPos == treasureYPos;
                } else if (c == 'U') {
                    bool1 = xPos == treasureXPos;
                    bool2 = yPos-75 == treasureYPos;
                } else if (c == 'D') {
                    bool1 = xPos == treasureXPos;
                    bool2 = yPos+75 == treasureYPos;
                }

                if (bool1 && bool2) {
                    openAndRemoveTreasure(i, p);
                    Main.player.move(c, pL);
                    break;
                }
            }
        }
    }

    //open and remove treasure method; opens treasure specified in treasure() method, removes it from the frame and from the map array in Map

    public static void openAndRemoveTreasure(int i, JLayeredPane p) {
        if (Main.m.whichMap == 1) {
            Main.player.openTreasure(Main.m.treasure1.get(i));
            p.remove(Main.treasureLabels1.get(i));
            p.repaint();
            p.revalidate();
            Map.removeOnMap1(Map.cArrayGetI(Main.m.treasure1.get(i).coordinates), Map.cArrayGetJ(Main.m.treasure1.get(i).coordinates));
        }
        else if (Main.m.whichMap == 2) {
            Main.player.openTreasure(Main.m.treasure2.get(i));
            p.remove(Main.treasureLabels2.get(i));
            p.repaint();
            p.revalidate();
            Map.removeOnMap2(Map.cArrayGetI(Main.m.treasure2.get(i).coordinates), Map.cArrayGetJ(Main.m.treasure2.get(i).coordinates));
        }
    }

    //open treasure method; gets coins, health, and possible weapon from the treasure, gives everything to player, shows what player got in a popup

    public void openTreasure(Treasure t) {
        String coins = "", weapon = "", h;
        Weapon tempWeapon;

        tempWeapon = t.getWeapon();

        if (t.getMoney()!=0) coins += "+ " + t.getMoney() + " coins\n";

        boolean contains = false;
        if (tempWeapon!=null) {
            for (Weapon w : weapons) {
                if (w.getName().equals(tempWeapon.getName())) contains = true;
            }
        }
        if (tempWeapon!=null && !contains) weapon += "+ 1x " + tempWeapon.getName() + "\n";
        if (t.heal() + Main.getPlayerHealth(this) > getMAX_HEALTH()) {
            h = "";
        } else h = "+ " + t.heal() + " health";

        JOptionPane.showMessageDialog(null,
                coins + weapon + h,
                "", JOptionPane.INFORMATION_MESSAGE, new ImageIcon(getClass().getResource("/t_open.png")));

        this.decHealth("", -t.heal(), true);
        if (Main.getPlayerHealth(this) > this.getMAX_HEALTH()) this.decHealth("", -200, true);

        money += t.getMoney();

        if (tempWeapon!=null && !contains) {
            weapons.add(tempWeapon);
        }
    }

    /* move is valid method; if wall is encountered -1 is returned, if monster is encountered 1 is returned, if treasure is encountered 2 is returned
     * if boss is encountered 10 is returned, if user won game 4 is returned, if nothing is encountered 0 is returned */

    public int moveIsValid(char c) {
        char onMap = 0;
        int xCoord = this.currentPosition.getX(), yCoord = this.currentPosition.getY();

        if (Main.m.whichMap == 1) {
            if (Map.walls1[Map.cArrayGetI(this.currentPosition)][Map.cArrayGetJ(this.currentPosition)].indexOf(c) == -1) {
                return -1;
            }
        } else if (Main.m.whichMap == 2) {
            if (Map.walls2[Map.cArrayGetI(this.currentPosition)][Map.cArrayGetJ(this.currentPosition)].indexOf(c) == -1) {
                return -1;
            }
        }

        switch (c) {
            case 'R' -> xCoord+=74;
            case 'L' -> xCoord-=74;
            case 'U' -> yCoord-=75;
            case 'D' -> yCoord+=75;
        }

        if (Main.m.whichMap == 1) {
            if (xCoord == Main.m.end1.getX() && yCoord == Main.m.end1.getY()) { return 3; }

            if (c == 'R') { onMap = Map.getOnMap1()[Map.cArrayGetI(this.currentPosition)][Map.cArrayGetJ(this.currentPosition)+1]; }
            if (c == 'L') { onMap = Map.getOnMap1()[Map.cArrayGetI(this.currentPosition)][Map.cArrayGetJ(this.currentPosition)-1]; }
            if (c == 'U') { onMap = Map.getOnMap1()[Map.cArrayGetI(this.currentPosition)-1][Map.cArrayGetJ(this.currentPosition)]; }
            if (c == 'D') { onMap = Map.getOnMap1()[Map.cArrayGetI(this.currentPosition)+1][Map.cArrayGetJ(this.currentPosition)]; }

        } else if (Main.m.whichMap == 2) {
            if (xCoord == Main.m.end2.getX() && yCoord == Main.m.end2.getY()) { return 4; }

            if (c == 'R') { onMap = Map.getOnMap2()[Map.cArrayGetI(this.currentPosition)][Map.cArrayGetJ(this.currentPosition)+1]; }
            if (c == 'L') { onMap = Map.getOnMap2()[Map.cArrayGetI(this.currentPosition)][Map.cArrayGetJ(this.currentPosition)-1]; }
            if (c == 'U') { onMap = Map.getOnMap2()[Map.cArrayGetI(this.currentPosition)-1][Map.cArrayGetJ(this.currentPosition)]; }
            if (c == 'D') { onMap = Map.getOnMap2()[Map.cArrayGetI(this.currentPosition)+1][Map.cArrayGetJ(this.currentPosition)]; }
        }


        if (onMap == 'T') {
            return 2;
        } else if (onMap == 'I' || onMap == 'P' || onMap == 'E' || onMap == 'C' || onMap == 'F' || onMap == 'M') {
            return 1;
        } else if (onMap == 'B') {
            return 10;
        }
        else return 0;
    }

    /* go to next map method; changes player position to starting position in map2, removes everything from map1 from frame
     * and puts everything form map2 onto the frame */

    public void goToNextMap(JLabel pL, JLabel l, JLayeredPane p, char c) {
        this.setCurrentPosition(Main.m.start2.getX(), Main.m.start2.getY());
        pL.setBounds(this.getCurrentPosition().getX(), this.getCurrentPosition().getY(), 35,55);
        l.setIcon(Main.m.getMap2()); //set icon for label l to map2
        Main.m.whichMap = 2;

        for (int i = 0; i<Main.m.monsters1.size(); i++) {
            p.remove(Main.monsterLabels1.get(i));
            p.repaint();
            p.revalidate();
        }
        for (int i = 0; i<Main.m.treasure1.size(); i++) {
            p.remove(Main.treasureLabels1.get(i));
            p.repaint();
            p.revalidate();
        }
        for (int i = 0; i<Main.m.monsters2.size(); i++) {
            Main.monsterLabels2.add(new JLabel(Main.m.monsters2.get(i).getImg()));
            Main.monsterLabels2.get(i).setBounds(Main.m.monsters2.get(i).coordinate.getX()-15, Main.m.monsters2.get(i).coordinate.getY()-5, 60, 65);
            p.add (Main.monsterLabels2.get(i), JLayeredPane.PALETTE_LAYER);
        }
        for (int i = 0; i<Main.m.treasure2.size(); i++) {
            Main.treasureLabels2.add(new JLabel(Main.m.treasure2.get(i).getImg()));
            Main.treasureLabels2.get(i).setBounds(Main.m.treasure2.get(i).coordinates.getX()-10, Main.m.treasure2.get(i).coordinates.getY(), 50, 55);
            p.add (Main.treasureLabels2.get(i), JLayeredPane.PALETTE_LAYER);
        }

        Main.bossLabel = new JLabel(Main.m.boss.getImg());
        Main.bossLabel.setBounds(Main.m.boss.coordinate.getX()-20, Main.m.boss.coordinate.getY()-4, 75, 70);
        p.add(Main.bossLabel, JLayeredPane.PALETTE_LAYER);

        if (c == 'R') Main.weirdBug = true;
    }
    //show player info method; shows a message dialog with player's health, coins, equipped weapon, and damage that weapon does

    public void showPlayerInfo() {
        JOptionPane.showMessageDialog(null,
                Main.player.getName() + ":\n\nHealth: " + Main.getPlayerHealth(this) + " / " + this.getMAX_HEALTH() + "\nCoins: " + money + "\nWeapon: " + equippedWeapon.getName() + "\n"
                + "Weapon damage: " + equippedWeapon.getDamage(),
                "Player Info", JOptionPane.INFORMATION_MESSAGE, Main.player.getPlayerIcon());

    }
    //show weapons list method; goes through all weapons owned and shows their damage and cost, allows user to equip other weapons

    public void showWeaponsList() {
        int counter = 0;
        double howManyButtons = 0;
        String status = "equipped";
        String[] responses = new String[]{""};
        int userResponse = -2;

        sortWeaponList();

        while (userResponse!=-1) {

            if (weapons.get(counter).getName().equals(equippedWeapon.getName())) status = "equipped";
            else status = "equip";

            if (counter != 0 && weapons.size() > 2 && counter != weapons.size() - 1) {
                responses = new String[]{"<--", status, "-->"};
                howManyButtons = 3;
            } else if (counter == weapons.size() - 1 && weapons.size() > 1) {
                responses = new String[]{"<--", status};
                howManyButtons = 2.5;
            } else if (counter == 0 && weapons.size() > 1) {
                responses = new String[]{status, "-->"};
                howManyButtons = 2;
            } else if (weapons.size() == 1) {
                responses = new String[]{status};
                howManyButtons = 1;
            }


            userResponse = JOptionPane.showOptionDialog(null,
                    weapons.get(counter).getName() + ":\nDamage: " + weapons.get(counter).getDamage() + "\n\nCost: " + weapons.get(counter).getCost(),
                    "Weapon List",
                    JOptionPane.YES_NO_CANCEL_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    weapons.get(counter).getImg(),
                    responses,
                    0);

            if (userResponse!=-1) {
                if (howManyButtons == 3) {
                    if (userResponse == 0) counter--;
                    else if (userResponse == 1 && status.equals("equip")) equippedWeapon = weapons.get(counter);
                    else if (userResponse == 1 && status.equals("equipped")) {/*do nothing*/}
                    else if (userResponse == 2) counter++;

                } else if (howManyButtons == 2.5) {
                    if (userResponse == 0) counter--;
                    else if (userResponse == 1 && status.equals("equip")) equippedWeapon = weapons.get(counter);
                    else if (userResponse == 1 && status.equals("equipped")) {/*do nothing*/}

                } else if (howManyButtons == 2) {
                    if (userResponse == 0 && status.equals("equip")) equippedWeapon = weapons.get(counter);
                    else if (userResponse == 0 && status.equals("equipped")) {/*do nothing*/}
                    else if (userResponse == 1) counter++;

                } else if (howManyButtons == 1) {
                    if (userResponse == 0 && status.equals("equip")) equippedWeapon = weapons.get(counter);
                    else if (userResponse == 0 && status.equals("equipped")) {/*do nothing*/}
                }
            }
        }
    }

    //show monsters list method; shows all monsters in popup windows

    public void showMonstersList() {
        int counter = 0;
        double howManyButtons = 0;
        String[] responses = new String[]{""};
        ArrayList<Monster> monsterList = new ArrayList<Monster>();
        int userResponse = -2;

        monsterList.add(new Comsci(new Coordinate(0,0)));
        monsterList.add(new French(new Coordinate(0,0)));
        monsterList.add(new Physics(new Coordinate(0,0)));
        monsterList.add(new Chem(new Coordinate(0,0)));
        monsterList.add(new English(new Coordinate(0,0)));
        monsterList.add(new Miniboss(new Coordinate(0,0)));
        monsterList.add(new Boss(new Coordinate(0,0)));


        while (userResponse!=-1) {

            if (counter != 0 && counter != monsterList.size() - 1) {
                responses = new String[]{"<--", "-->"};
                howManyButtons = 2;
            } else if (counter == monsterList.size() - 1) {
                responses = new String[]{"<--"};
                howManyButtons = 1.5;
            } else if (counter == 0) {
                responses = new String[]{"-->"};
                howManyButtons = 1;
            }


            userResponse = JOptionPane.showOptionDialog(null,
                    monsterList.get(counter).getName() + ":\n\nHealth: " + monsterList.get(counter).getHealth()
                            + "\nDamage: " + Main.player.decHealth(monsterList.get(counter).getName(), 5, false),
                    "Monster List",
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.INFORMATION_MESSAGE,
                    monsterList.get(counter).getImg(),
                    responses,
                    0);

            if (userResponse!=-1) {
                if (howManyButtons == 2) {
                    if (userResponse == 0) counter--;
                    else if (userResponse == 1) counter++;

                } else if (howManyButtons == 1.5) {
                    if (userResponse == 0) counter--;

                } else if (howManyButtons == 1) {
                    if (userResponse == 0) counter++;
                }
            }
        }
    }

    //sort weapons list method; sorts the weapons from least to greatest based on how much damage they do

    public static void sortWeaponList() {

        //shell sort weapons list
        int n = Main.player.weapons.size();
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                Weapon temp = Main.player.weapons.get(i);
                int j = i;
                while (j >= gap && Main.player.weapons.get(j - gap).getDamage() > temp.getDamage()) {
                    Main.player.weapons.set(j, Main.player.weapons.get(j - gap));
                    j -= gap;
                }
                Main.player.weapons.set(j, temp);
            }
        }
    }

    //show shop method; shows all weapons in game, allows user to buy new weapons and to buy +20 health, uses popup windows

    public void showShop() {
        int counter = 0;
        double howManyButtons = 0;
        String status = "owned";
        String[] responses = new String[]{""};
        int userResponse = -2;
        ArrayList<Weapon> w;

        sortWeaponList();
        w = new ArrayList<Weapon>(weapons);

        if (weapons.size() == 2 && w.get(1).getDamage() == 30) w.add(1, new DoHomework());
        else if (weapons.size() == 2 && w.get(1).getDamage() == 20) w.add(new Study());
        else if (weapons.size() == 1) {
            w.add(new DoHomework());
            w.add(new Study());
        }
        w.add(new TakeTest());
        w.add(new LastMinuteCramSession());


        while (userResponse!=-1) {

            if (counter != w.size()) {
                if (w.get(counter).getName().equals(equippedWeapon.getName())) status = "owned";
                else status = "buy";
            }

            if (counter != 0 && w.size() > 2 && counter != w.size()) {
                responses = new String[]{"<--", status, "-->"};
                howManyButtons = 3;
            } else if (counter == w.size() && w.size() > 1) {
                responses = new String[]{"<--", "buy"};
                howManyButtons = 2.5;
            } else if (counter == 0 && w.size() > 1) {
                responses = new String[]{status, "-->"};
                howManyButtons = 2;
            } else if (w.size() == 1) {
                responses = new String[]{status};
                howManyButtons = 1;
            }

            if (counter < w.size()) {
                userResponse = JOptionPane.showOptionDialog(null,
                        w.get(counter).getName() + ":\nDamage: " + w.get(counter).getDamage() + "\nDescription: " + w.get(counter).getDesc()
                                + "\n\nCost: " + w.get(counter).getCost() + "\n(Player Coins: " + money + ")",
                        "Shop",
                        JOptionPane.YES_NO_CANCEL_OPTION,
                        JOptionPane.INFORMATION_MESSAGE,
                        w.get(counter).getImg(),
                        responses,
                        0);
            }
            else {
                userResponse = JOptionPane.showOptionDialog(null,
                        "+20 health" + "\n\nCost: " + 100 + "\n(Player health: " + Main.getPlayerHealth(this) +
                                " / " + Main.player.getMAX_HEALTH() + ")\n(Player Coins: " + money + ")",
                        "Shop",
                        JOptionPane.YES_NO_CANCEL_OPTION,
                        JOptionPane.INFORMATION_MESSAGE,
                        new ImageIcon(getClass().getResource("/health.png")),
                        responses,
                        0);
            }

            if (userResponse!=-1) {
                if (howManyButtons == 3) {
                    if (userResponse == 0) counter--;
                    else if (userResponse == 1 && status.equals("buy") && money>=w.get(counter).getCost()) {
                        weapons.add(w.get(counter));
                        money-=w.get(counter).getCost();
                        equippedWeapon = w.get(counter);
                    }
                    else if (userResponse == 1 && status.equals("owned")) {/*do nothing*/}
                    else if (userResponse == 2) counter++;

                } else if (howManyButtons == 2.5) {
                    if (userResponse == 0) counter--;
                    else if (userResponse == 1 && status.equals("buy") && money>=100) {
                        Main.player.decHealth("", -20, true);
                        money-=100;
                    }
                    else if (userResponse == 1 && status.equals("owned")) {/*do nothing*/}

                } else if (howManyButtons == 2) {
                    if (userResponse == 0 && status.equals("buy") && money>=w.get(counter).getCost()) {
                        weapons.add(w.get(counter));
                        money-=w.get(counter).getCost();
                        equippedWeapon = w.get(counter);
                    }
                    else if (userResponse == 0 && status.equals("owned")) {/*do nothing*/}
                    else if (userResponse == 1) counter++;

                } else if (howManyButtons == 1) {
                    if (userResponse == 0 && status.equals("buy") && money>=w.get(counter).getCost()) {
                        weapons.add(w.get(counter));
                        money-=w.get(counter).getCost();
                        equippedWeapon = w.get(counter);
                    }
                    else if (userResponse == 0 && status.equals("owned")) {/*do nothing*/}
                }
            }
        }
    }
    public void setCurrentPosition(int x, int y) { //set current position method
        this.currentPosition = new Coordinate(x,y); //updates current position
    }

    public Coordinate getCurrentPosition() { return this.currentPosition; } //returns current position of player
}
