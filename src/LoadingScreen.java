import javax.swing.*; //import libraries
import java.awt.*; //import libraries

public class LoadingScreen extends JFrame { //LoadingScreen class
    public LoadingScreen() throws InterruptedException { //constructor, throws InterruptedException
        ImageIcon img = new ImageIcon(getClass().getResource("/HTS_steampunk_logo_small.png")); //assign image to img
        ImageIcon imgMed = new ImageIcon(getClass().getResource("/HTS_steampunk_logo_medium.png")); //assign image to imgMed
        JLabel l1 = new JLabel(); //new label l1
        JLabel l2 = new JLabel(); //new label l2
        JLabel l3 = new JLabel(); //new label l3
        JPanel p1 = new JPanel(); //new panel p1
        JPanel p2 = new JPanel(); //new panel p2

        this.setIconImage(img.getImage()); //set program icon to img
        this.setTitle("Assignment Slayer: Code Warrior"); //set program title to Assignment Slayer: Code Warrior

        this.setLayout(null); //set layout of frame to null (layout is determined by the program author)
        this.setResizable(false); //set the window to not resizable
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //when x is clicked, close window
        this.setSize(900, 640); //set size of frame
        this.setLocationRelativeTo(null); //open program on center of screen
        this.getContentPane().setBackground(Color.black); //set background colour of frame to black

        l1.setBorder(BorderFactory.createEmptyBorder(10, 0, -15, 0)); //set border of label l1
        l1.setIconTextGap(15); //set gap between image and text to 15 pixels in label l1
        this.add(p1); this.add(p2); //add panels p1 and p2 to frame
        p1.add(l1); p1.add(l2); //add labels l1, l2 to panel p1
        p2.add(l3); //add label l3 to panel p2

        p1.setBackground(Color.black); //set background colour of panel p1 to black
        p2.setBackground(Color.black); //set background colour of panel p2 to black
        p1.setBounds(143,40,600,400); //set x,y coordinates, width,height of panel p1
        p2.setBounds(290, 475, 315, 100); //set x,y coordinates, width,height of panel p2
        l1.setText("ASSIGNMENT SLAYER:"); //set text of label l1 to ASSIGNMENT SLAYER:
        l2.setText("CODE WARRIOR"); //set text of label l2 to CODE WARRIOR
        l3.setText("Loading..."); //set text of label l3 to Loading...

        l1.setHorizontalAlignment(SwingConstants.CENTER); //set horizontal alignment of label l1 to center
        l2.setHorizontalAlignment(SwingConstants.CENTER); //set horizontal alignment of label l2 to center
        l3.setHorizontalAlignment(SwingConstants.CENTER); //set horizontal alignment of label l3 to center
        l1.setForeground(Color.white); //set text colour of label l1 to white
        l2.setForeground(Color.white); //set text colour of label l2 to white
        l3.setForeground(Color.gray); //set text colour of label l3 to gray
        l1.setFont(new Font("Calibri", Font.PLAIN, 60)); //set font of label l1 text
        l2.setFont(new Font("Calibri", Font.PLAIN, 60)); //set font of label l2 text
        l3.setFont(new Font("Calibri", Font.PLAIN, 37)); //set font of label l3 text
        l1.setIcon(imgMed); //set icon of label l1 to imgMed
        l1.setHorizontalTextPosition(JLabel.CENTER); //set horizontal text position of label l1 to center
        l1.setVerticalTextPosition(JLabel.BOTTOM); //set vertical text position of label l1 to bottom
        l3.setHorizontalTextPosition(JLabel.CENTER); //set horizontal text position of label l3 to center

        this.setVisible(true); //make frame visible

        Timer timer = new Timer(500, e -> { //new timer - every half second,
            String text = l3.getText(); //get text from label l3
            if (text.equals("Loading...")) { //if text says Loading...
                l3.setText("Loading."); //change text to Loading.
            } else if (text.equals("Loading.")) { //else if text says Loading.
                l3.setText("Loading.."); //change text to Loading..
            } else if (text.equals("Loading..")) { //else if text says Loading..
                l3.setText("Loading..."); //change text to Loading...
            } else { //else
                l3.setText("Loading"); //change text to Loading
            }
        });

        timer.start(); //start timer
        Thread.sleep(5000); //sleep for 5 seconds
        timer.stop(); //stop timer

        this.getContentPane().remove(p1); //remove panel p1 from frame
        this.getContentPane().remove(p2); //remove panel p2 from frame
        this.revalidate(); //revalidate frame
        this.repaint(); //repaint frame
    }
}