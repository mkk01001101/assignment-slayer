import javax.swing.*; //import library
import java.awt.*; //import library
import java.awt.event.KeyAdapter; //import library
import java.awt.event.KeyEvent; //import library
import java.util.ArrayList; //import library

public class Main { //Main class
    static JButton playButton = new JButton(); //play button initialization
    static JButton helpButton = new JButton(); //help button initialization
    static Player player = null; //player variable
    static Map m; //map variable
    public static ArrayList<JLabel> monsterLabels1 = new ArrayList<JLabel>(); //list of labels for monsters on map 1
    public static ArrayList<JLabel> monsterLabels2 = new ArrayList<JLabel>(); //list of labels for monsters on map 2
    public static ArrayList<JLabel> treasureLabels1 = new ArrayList<JLabel>(); //list of labels for treasure on map 1
    public static ArrayList<JLabel> treasureLabels2 = new ArrayList<JLabel>(); //list of labels for treasure on map 2
    public static JLabel bossLabel; //label for final boss
    static boolean weirdBug = false; //fix for bug that occurs when map1 switches to map2


    public static void main(String[] args) throws InterruptedException { //main method
        JFrame f = new LoadingScreen(); //initializes new JFrame and goes to constructor, which is designed to look like a loading screen
        mainMenu(f); //call mainMenu method
    }


    public static void mainMenu(JFrame f) { //main menu method with one JFrame parameter, outputs the main menu onto the screen, checks which button was pressed
        JPanel p = new JPanel(); //new panel p
        JLabel l1 = new JLabel(); //new label l1
        JLabel l2 = new JLabel(); //new label l1

        f.add(p); f.add(playButton); f.add(helpButton); //add panel p and buttons playButton and helpButton to JFrame f
        p.add(l1); p.add(l2); //add labels l1 and l2 to panel p
        p.setBackground(Color.black); //set panel colour to black
        p.setBounds(143,190,600,200); //set x,y coordinates and width and height to panel p

        l1.setBorder(BorderFactory.createEmptyBorder(10, 0, -15, 0)); //set border for label
        l1.setForeground(Color.white); //set text colour on label l1 to white
        l2.setForeground(Color.white); //set text colour on label l2 to white
        l1.setText("ASSIGNMENT SLAYER:"); //set text for label l1 to ASSIGNMENT SLAYER:
        l2.setText("CODE WARRIOR"); //set text for label l2 to CODE WARRIOR
        l1.setHorizontalAlignment(SwingConstants.CENTER); //set horizontal alignment of label l1 to center
        l2.setHorizontalAlignment(SwingConstants.CENTER); //set horizontal alignment of label l2 to center
        l1.setFont(new Font("Calibri", Font.PLAIN, 55)); //set font of label l1 to calibri, plain, size 55
        l2.setFont(new Font("Calibri", Font.PLAIN, 55)); //set font of label l2 to calibri, plain, size 55


        playButton.setBounds(325, 355, 100, 35); //set x,y coordinates and width, height of button playButton
        helpButton.setBounds(475, 355, 100, 35); //set x,y coordinates and width, height of button helpButton
        playButton.setText("PLAY"); //set text of play button to PLAY
        helpButton.setText("HELP"); //set text of help button to HELP
        playButton.setForeground(Color.white); //set text colour of play button to white
        helpButton.setForeground(Color.white); //set text colour of help button to white
        playButton.setFont(new Font("Calibri", Font.PLAIN, 24)); //set font of play button text to calibri, plain, size 24
        helpButton.setFont(new Font("Calibri", Font.PLAIN, 24)); //set font of help button text to calibri, plain, size 24
        playButton.setBackground(new Color(160,160,160)); //set background colour of play button to grey
        helpButton.setBackground(new Color(160,160,160)); //set background colour of help button to grey
        playButton.setBorderPainted(false); //turn off border for play button
        helpButton.setBorderPainted(false); //turn off border for help button
        playButton.setFocusPainted(false); //turn off border for play button text
        helpButton.setFocusPainted(false); //turn off border for help button text
        playButton.setMargin(new Insets(10,0,0,0)); //set margins for play button so text is vertically aligned
        helpButton.setMargin(new Insets(10,0,0,0)); //set margins for help button so text is vertically aligned

        playButton.addActionListener(e -> { //add action listener for play button
            //if button is clicked
            chooseDifficulty(f); //choose character (angela (easy, gets things done, time management), james (medium, gets things done most of the time), marie (hard, procrastinates, asks for extensions, horrible luck)
            f.getContentPane().remove(p); //remove panel p from frame f
            f.getContentPane().remove(playButton); //remove play button from frame f
            f.getContentPane().remove(helpButton); //remove help button from frame f
            f.revalidate(); //revalidate frame f
            f.repaint(); //repaint frame f
        });

        helpButton.addActionListener(e -> displayControls()); //add action listener for help button (if clicked display controls)
    }

    public static void chooseDifficulty(JFrame f) { //chooseDifficulty method, outputs characters onto screen as buttons and inputs whatever they press
        m = new Map(); //make a new map
        JButton angleCharacter = new JButton(new ImageIcon(Main.class.getResource("/angle_character.png"))); //new button for character Angle
        JButton jamCharacter = new JButton(new ImageIcon(Main.class.getResource("/jam_character.png"))); //new button for character Jam
        JButton maryCharacter = new JButton(new ImageIcon(Main.class.getResource("/mary_character.png"))); //new button for character Mary

        f.add(angleCharacter); f.add(jamCharacter); f.add(maryCharacter); //add buttons to frame
        angleCharacter.setBounds(0,0,293, 604); //setbounds for Angle character button
        jamCharacter.setBounds(293,0,296,604); //setbounds for Jam character button
        maryCharacter.setBounds(589, 0, 295, 604); //setbounds for Mary character button
        angleCharacter.setFocusPainted(false); jamCharacter.setFocusPainted(false); maryCharacter.setFocusPainted(false); //get rid of focus border on buttons
        angleCharacter.setBackground(Color.black); //set background colour of button to black
        jamCharacter.setBackground(Color.black); //set background colour of button to black
        maryCharacter.setBackground(Color.black); //set background colour of button to black

        angleCharacter.addActionListener(e -> { //listen for button press
            player = new Angle(m); //set player to new Angle character
            removeCharacterButtons(f, angleCharacter, jamCharacter, maryCharacter); //call method to remove character buttons
        });
        jamCharacter.addActionListener(e -> { //listen for button press
            player = new Jam(m); //set player to new Jam character
            removeCharacterButtons(f, angleCharacter, jamCharacter, maryCharacter); //call method to remove character buttons
        });
        maryCharacter.addActionListener(e -> { //listen for button press
            player = new Mary(m); //set player to new Mary character
            removeCharacterButtons(f, angleCharacter, jamCharacter, maryCharacter); //call method to remove character buttons
        });
    }

    public static void removeCharacterButtons(JFrame f, JButton a, JButton j, JButton m) { //removes character buttons from frame and calls gamePlay method
        f.getContentPane().remove(a); //remove panel p from frame f
        f.getContentPane().remove(j); //remove play button from frame f
        f.getContentPane().remove(m); //remove help button from frame f
        f.revalidate(); //revalidate frame f
        f.repaint(); //repaint frame f
        gamePlay(f); //call gamePlay method
    }

    public static void gamePlay(JFrame f) { //gamePlay method
        JLayeredPane p = new JLayeredPane(); //make a new JLayeredPane
        JLabel l = new JLabel(); //make a new label l

        p.setBounds(0,0,900,650); //set bounds of layered pane p
        p.add(l, JLayeredPane.DEFAULT_LAYER); //add label l to layered pane p at the default layer
        l.setIcon(m.getMap1()); //set icon for label l to map1
        f.add(p); //add layered pane p to frame
        l.setBounds(0,-24,900,650); //set coordinates, width, height of label l

        for (int i = 0; i<m.monsters1.size(); i++) { //go through all monsters on map1
            monsterLabels1.add(new JLabel(m.monsters1.get(i).getImg())); //add a JLabel with the image of each monster to arrayList monsterLabels1
            monsterLabels1.get(i).setBounds(m.monsters1.get(i).coordinate.getX()-15, m.monsters1.get(i).coordinate.getY()-5, 60, 65); //set bounds for labels in monsterLabels1
            p.add (monsterLabels1.get(i), JLayeredPane.PALETTE_LAYER); //add labels from monsterLabels1 to layered pane p
        }
        for (int i = 0; i<m.treasure1.size(); i++) { //go through all treasure  on map1
            treasureLabels1.add(new JLabel(m.treasure1.get(i).getImg())); //add a JLabel with the image of the treasures to arrayList treasureLabels1
            treasureLabels1.get(i).setBounds(m.treasure1.get(i).coordinates.getX()-10, m.treasure1.get(i).coordinates.getY(), 50, 55); //set bounds for labels in treasureLabels1
            p.add (treasureLabels1.get(i), JLayeredPane.PALETTE_LAYER); //add labels from treasureLabels1 to layered pane p
        }

        JLabel pL = new JLabel(); //make new JLabel for player (player label = pL)
        p.add(pL, JLayeredPane.PALETTE_LAYER); //add player label to layered pane p at the palette layer
        pL.setBounds(m.start1.getX(),m.start1.getY(),35, 55); //set bounds for player label
        pL.setIcon(player.getPlayerIcon()); //gets player's ImageIcon
        pL.setFocusable(true); //make player label focusable
        pL.requestFocusInWindow(); //request focus to label pL in the gui window



        pL.addKeyListener(new KeyAdapter() { //listens to key presses on player label
            @Override
            public void keyPressed(KeyEvent e) { //when a key is pressed
                if (e.getKeyCode() == 39 || e.getKeyChar() == 'd') nextStep('R', pL, l, p, f); //if D or → is pressed, call nextStep method with 'R' as character parameter
                if (e.getKeyCode() == 37 || e.getKeyChar() == 'a') nextStep('L', pL, l, p, f); //if A or ← is pressed, call nextStep method with 'L' as character parameter
                if (e.getKeyCode() == 38 || e.getKeyChar() == 'w') nextStep('U', pL, l, p, f); //if W or ↑ is pressed, call nextStep method with 'U' as character parameter
                if (e.getKeyCode() == 40 || e.getKeyChar() == 's') nextStep('D', pL, l, p, f); //if S or ↓ is pressed, call nextStep method with 'D' as character parameter

                if (e.getKeyChar() == 'h') displayControls(); //if H is pressed, call method to display controls
                if (e.getKeyChar() == 'e') player.showPlayerInfo(); //if E is pressed, call method to show player info
                if (e.getKeyChar() == 'n') player.showWeaponsList(); //if N is pressed, call method to show weapon info
                if (e.getKeyChar() == 'm') player.showMonstersList(); //if M is pressed, call method to show monster list
                if (e.getKeyChar() == 'p') player.showShop(); //is P is pressed, call method to show shop
            }
        });
    }

    public static void nextStep(char c, JLabel pL, JLabel l, JLayeredPane p, JFrame f) { //next step method
        int winLoss; //signifies if it was a win or a loss

        if (player.moveIsValid(c) == 3) player.goToNextMap(pL, l, p, c); //is move is valid returns 3 (if player goes through 'door' to next map), go to next map
        else if (player.moveIsValid(c) == 2) player.treasure(p, pL, c); //else if move is valid returns 2 (player encounters a treasure) call treasure method

        else if (player.moveIsValid(c) == 1) { //else if player move is valid returns 1 (monster encountered)

            winLoss = player.fightMonster(c, pL, p); //fight monster
            if (winLoss == 0) endScreen(p, f, false); //if fightMonster returned 0, show end screen with win parameter as false
        }
        else if (c == 'R' && player.moveIsValid(c) == 0) { //else if player is moving right and move is valid returns 0 (move is valid, nothing in the way)
            if (weirdBug) weirdBug = false; //if the bug didn't happen
            else player.move('R', pL); //move right
        }
        else if (player.moveIsValid(c) == 0) player.move(c, pL); //else if move is valid returns 0, move

        else if (player.moveIsValid(c) == 10) { //else if move is valid returns 10 (boss encountered)
            winLoss = player.fightBoss(c, pL, p); //fight boss
            if (winLoss == 0) endScreen(p, f, false); //if fightBoss returned 0, show end screen with win param as false
        }
        else if (player.moveIsValid(c) == 4) endScreen(p, f, true); //else if move is valid returns 4, show end screen with win param as true
    }

    public static void displayControls() { //displayControls method
        //show message dialog, with controls and win condition as the message
        JOptionPane.showMessageDialog(null,
                "WASD to move\n'h' for help\n'e' for player info\n'm' for monster list\n'n' for weapon list\n'p' for shop\n\n"
                        + "Win Condition:\n     1. Find Report Card\n     2. Defeat the final boss",
                "Help/Controls", JOptionPane.INFORMATION_MESSAGE);
    }

    public static int getPlayerHealth(Player p) { //get player health, because inside Player this.getHealth() is buggy
        return p.getHealth(); //return player health
    }


    public static void endScreen(JLayeredPane p, JFrame f, boolean win) { //method to show end screen (game is won/lost)
        JPanel panel = new JPanel(); //make new panel
        JLabel label = new JLabel(); // make new label

        if (win && player.specialItem) label.setIcon(new ImageIcon(Main.class.getResource("/win_screen.png"))); //if game is won, set label icon to win screen
        if (!win) label.setIcon(new ImageIcon(Main.class.getResource("/you_lost.png"))); //if game is lost, set label icon to loss screen

        f.getContentPane().remove(p); //remove panel p from frame
        f.revalidate(); //revalidate frame
        f.repaint(); //repaint frame

        panel.add(label); //add label to panel
        f.add(panel); //add panel to frame f

        panel.setBounds(0,0,900,650); //set bounds for panel
        label.setBounds(0,0,899,649); //set bounds for label

        label.setFocusable(true); //make label focusable
        label.requestFocusInWindow(); //request focus for label in window

        label.addKeyListener(new KeyAdapter() { //listen for key presses
            @Override
            public void keyPressed(KeyEvent e) { //if any key is pressed
                f.dispose(); //close the frame (end program)
            }
        });

    }
}
