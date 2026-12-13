import javax.swing.*;
import java.util.ArrayList;

public class Map { //map class, determines coordinates for things, where things are, has allowed moves on arrays in it
    public static String[][] walls1;
    public static String[][] walls2;
    private static ImageIcon map1;
    private static ImageIcon map2;
    private static char[][] onMap1;
    private static char[][] onMap2;
    private static Coordinate[][] c;
    private static ImageIcon m1;
    private static ImageIcon m2;
    public Coordinate start1, start2;
    public int mapNumber;
    public ArrayList<Monster> monsters1 = new ArrayList<Monster>();
    public ArrayList<Monster> monsters2 = new ArrayList<Monster>();
    public ArrayList<Treasure> treasure1 = new ArrayList<Treasure>();
    public ArrayList<Treasure> treasure2 = new ArrayList<Treasure>();
    public Monster boss;
    public Coordinate end1, end2;
    public int whichMap;

    public Map() {
        c = new Coordinate[8][12];
        mapNumber = (int) (Math.random()*3) + 1;
        whichMap = 1;

        int x, y = 10;
        for (int i=0; i<8; i++) {
            x = 20;
            for (int j=0; j<12; j++) {
                c[i][j] = new Coordinate(x, y);
                x+=74;
            }
            y+=75;
        }

        switch (mapNumber) {
            case 1 -> assignMapArrays1();
            case 2 -> assignMapArrays2();
            case 3 -> assignMapArrays3();
        }

        for (int i=0; i<8; i++) {
            for (int j=0; j<12; j++) {
                if (onMap1[i][j] == 'I') {
                    monsters1.add(new Comsci (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap1[i][j] == 'E') {
                    monsters1.add(new English (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap1[i][j] == 'P') {
                    monsters1.add(new Physics (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap1[i][j] == 'F') {
                    monsters1.add(new French (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap1[i][j] == 'C') {
                    monsters1.add(new Chem (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap1[i][j] == 'T') {
                    treasure1.add(new Treasure (new Coordinate(c[i][j].getX(), c[i][j].getY())));
                } else if (onMap1[i][j] == 'M') {
                    monsters1.add(new Miniboss (new Coordinate(c[i][j].getX(), c[i][j].getY())));
                }

                if (onMap2[i][j] == 'I') {
                    monsters2.add(new Comsci (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'E') {
                    monsters2.add(new English (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'P') {
                    monsters2.add(new Physics (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'F') {
                    monsters2.add(new French (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'C') {
                    monsters2.add(new Chem (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'T') {
                    treasure2.add(new Treasure (new Coordinate(c[i][j].getX(), c[i][j].getY())));
                } else if (onMap2[i][j] == 'M') {
                    monsters2.add(new Miniboss (new Coordinate(c[i][j].getX(), c[i][j].getY())));
                } else if (onMap2[i][j] == 'B') {
                    boss = new Boss (new Coordinate(c[i][j].getX(), c[i][j].getY()));
                }
            }
        }
    }

    public Map (int map) {
        c = new Coordinate[8][12];
        mapNumber = (int) (Math.random()*3) + 1;

        int x, y = 10;
        for (int i=0; i<8; i++) {
            x = 20;
            for (int j=0; j<12; j++) {
                c[i][j] = new Coordinate(x, y);
                x+=74;
            }
            y+=75;
        }

        switch (mapNumber) {
            case 1 -> assignMapArrays1();
            case 2 -> assignMapArrays2();
            case 3 -> assignMapArrays3();
        }

        for (int i=0; i<8; i++) {
            for (int j=0; j<12; j++) {
                if (onMap2[i][j] == 'I') {
                    monsters1.add(new Comsci (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'E') {
                    monsters1.add(new English (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'P') {
                    monsters1.add(new Physics (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'F') {
                    monsters1.add(new French (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                } else if (onMap2[i][j] == 'C') {
                    monsters1.add(new Chem (new Coordinate(c[i][j].getX(),c[i][j].getY())));
                }
            }
        }
    }

    private void assignMapArrays1() {
        m1 = new ImageIcon(getClass().getResource("/1.1.png"));
        m2 = new ImageIcon(getClass().getResource("/1.2.png"));

        walls1 = new String[][] {
                {"RD", "RL", "RL", "RL", "RL", "RL", "RL", "RL", "RL", "LD", "RD", "LD"},
                {"UD", "RD", "RL", "RL", "RL", "RL", "LD", "R", "LD", "UD", "RUD", "RLUD"},
                {"UD", "UD", "", "", "", "R", "RLU", "RL", "LU", "UD", "RUD", "LU"},
                {"UD", "RU", "RL", "RL", "RL", "RL", "RL", "RL", "RL", "LU", "RU", "LD"},
                {"RUD", "RL", "LD", "RD", "RL", "RL", "RL", "RLD", "RL", "RLD", "LD", "UD"},
                {"RU", "L", "UD", "UD", "RD", "RL", "LD", "RUD", "LD", "UD", "UD", "UD"},
                {"R", "RL", "RLU", "LU", "UD", "", "UD", "U", "UD", "UD", "U", "UD"},
                {"R", "RL", "RL", "RL", "RLU", "L", "RU", "RL", "LU", "RU", "RL", "LU"}
        };

        onMap1 = new char[][] {
                {'T', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'T', 'T', 'T'},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', 'T', ' ', ' ', 'T', 'T'},
                {' ', ' ', ' ', ' ', ' ', 'T', 'C', ' ', ' ', ' ', 'M', 'T'},
                {'E', 'T', ' ', ' ', ' ', ' ', ' ', ' ', 'P', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'F', ' '},
                {' ', 'T', 'I', ' ', ' ', ' ', 'T', 'P', ' ', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', 'I', ' ', ' ', 'T', ' ', ' ', 'T', ' '},
                {'T', 'T', ' ', ' ', ' ', 'T', ' ', ' ', ' ', 'C', ' ', 'T'}
        };

        start1 = new Coordinate(20,460);
        end1 = new Coordinate(908, 85);

        walls2 = new String[][] {
                {"D", "RD", "RL", "RL", "RL", "RL", "RL", "LD", "RD", "RL", "RLD", "LD"},
                {"UD", "UD", "RD", "RL", "RL", "RL", "LD", "UD", "UD", "", "UD", "UD"},
                {"UD", "UD", "UD", "RD", "RL", "LD", "UD", "UD", "UD", "", "UD", "UD"},
                {"UD", "UD", "RU", "RLU", "L", "UD", "UD", "UD", "UD", "", "UD", "UD"},
                {"UD", "RU", "RL", "RL", "RL", "LU", "UD", "UD", "UD", "R", "LU", "UD"},
                {"RU", "RL", "RL", "RL", "RL", "RL", "LU", "UD", "UD", "RD", "RL", "LU"},
                {"RD", "RL", "RL", "RL", "RL", "RL", "RL", "LU", "UD", "RUD", "RLD", "LD"},
                {"RU", "RL", "RL", "RL", "RL", "RL", "RL", "RL", "LU", "RU", "RLU", "LUD"}
        };

        onMap2 = new char[][] {
                {'T', ' ', 'I', ' ', ' ', ' ', ' ', 'T', ' ', 'F', ' ', 'T'},
                {' ', ' ', 'T', ' ', ' ', 'C', ' ', ' ', ' ', ' ', 'I', ' '},
                {' ', ' ', ' ', 'P', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', 'T', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', 'T', ' ', ' ', ' ', 'T', 'T', ' '},
                {'F', ' ', ' ', ' ', ' ', ' ', 'T', ' ', ' ', ' ', ' ', 'C'},
                {'E', ' ', ' ', ' ', ' ', ' ', ' ', 'T', ' ', 'B', 'T', 'T'},
                {'T', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'T', 'T', 'T', 'T'}
        };

        start2 = new Coordinate(20,85);
        end2 = new Coordinate(834, 610);
    }

    private void assignMapArrays2() {
        m1 = new ImageIcon(getClass().getResource("/2.1.png"));
        m2 = new ImageIcon(getClass().getResource("/2.2.png"));

        walls1 = new String[][] {
                {"RD", "RL", "L", "RD", "RLD", "RL", "RL", "RL", "LD", "RD", "RL", "LD"},
                {"RUD", "RL", "RL", "LU", "RU", "LD", "RD", "L", "UD", "UD", "D", "UD"},
                {"UD", "", "", "R", "LD", "UD", "RUD", "RL", "LUD", "UD", "UD", "UD"},
                {"RU", "RL", "RL", "LD", "UD", "UD", "RU", "L", "UD", "RU", "LU", "UD"},
                {"D", "RD", "RL", "LU", "UD", "RUD", "RL", "LD", "RU", "RL", "RL", "LU"},
                {"UD", "UD", "RD", "LD", "UD", "UD", "D", "RU", "RL", "LD", "RD", "LD"},
                {"UD", "RU", "LU", "UD", "UD", "UD", "UD", "", "RD", "LU", "RUD", "RLU"},
                {"RU", "RL", "RL", "LU", "RU", "LU", "RU", "RL", "RLU", "RL", "RLU", "L"}
        };
        onMap1 = new char[][] {
                {' ', ' ', 'T', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', 'F', ' ', 'T', 'C', ' ', ' ', 'T', ' ', ' ', 'T', ' '},
                {' ', ' ', ' ', 'T', 'T', ' ', ' ', 'P', ' ', ' ', 'I', ' '},
                {'T', ' ', ' ', 'P', 'T', ' ', ' ', 'T', ' ', 'T', ' ', ' '},
                {' ', ' ', ' ', 'T', ' ', ' ', 'T', ' ', ' ', ' ', ' ', 'E'},
                {' ', ' ', 'I', ' ', ' ', ' ', 'T', ' ', ' ', ' ', 'T', 'T'},
                {' ', ' ', 'T', ' ', 'F', ' ', ' ', ' ', 'T', 'E', 'M', 'T'},
                {'T', ' ', ' ', ' ', ' ', ' ', 'C', ' ', ' ', ' ', ' ', ' '}
        };

        start1 = new Coordinate(20,310);
        end1 = new Coordinate(908, 460);


        walls2 = new String[][] {
                {"RD", "RLD", "RL", "RL", "LD", "RD", "RLD", "RL", "RLD", "RL", "RL", "LD"},
                {"UD", "RU", "RL", "LD", "UD", "UD", "UD", "R", "LU", "", "", "UD"},
                {"UD", "", "", "UD", "RUD", "LU", "RU", "RL", "RLD", "L", "RD", "LU"},
                {"RUD", "RL", "RL", "LU", "U", "R", "RL", "RLD", "RLU", "LD", "UD", "RD"},
                {"UD", "RD", "RL", "RL", "RL", "LD", "D", "RUD", "LD", "UD", "RU", "LUD"},
                {"RU", "LU", "RD", "RL", "LD", "UD", "UD", "UD", "UD", "RU", "LD", "U"},
                {"R", "RL", "LUD", "R", "LU", "UD", "UD", "UD", "UD", "RD", "RLU", "LD"},
                {"", "", "RU", "RL", "RL", "LU", "RU", "LU", "RU", "LU", "R", "LU"}
        };
        onMap2 = new char[][] {
                {'T', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', 'P', ' ', 'T', ' ', ' ', ' ', 'T', 'E', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', 'I', ' ', ' ', ' ', 'T', 'T', 'F'},
                {' ', 'F', ' ', 'T', 'T', 'T', ' ', ' ', ' ', 'P', ' ', 'T'},
                {'E', ' ', ' ', ' ', ' ', ' ', 'T', ' ', ' ', ' ', 'B', 'T'},
                {' ', ' ', 'C', ' ', 'T', ' ', ' ', 'C', ' ', ' ', 'T', 'T'},
                {' ', ' ', ' ', 'T', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', ' ', 'T', ' ', ' ', ' ', 'T', ' ', ' ', 'I', 'T', ' '}
        };

        start2 = new Coordinate(20,460);
        end2 = new Coordinate(908, 235);
    }

    private void assignMapArrays3() {
        m1 = new ImageIcon(getClass().getResource("/3.1.png"));
        m2 = new ImageIcon(getClass().getResource("/3.2.png"));

        walls1 = new String[][] {
                {"RD", "RL", "L", "R", "RL", "RLD", "RL", "RL", "RL", "RL", "RL", "LD"},
                {"UD", "R", "RL", "RL", "LD", "RUD", "LD", "D", "R", "RL", "LD", "UD"},
                {"RUD", "RLD", "RL", "LD", "UD", "U", "UD", "RU", "RL", "RLD", "LU", "U"},
                {"UD", "UD", "", "UD", "RUD", "RL", "RLU", "LD", "", "UD", "RD", "RLD"},
                {"UD", "RU", "RL", "LUD", "U", "RD", "RL", "RLU", "RL", "LU", "RU", "LUD"},
                {"RUD", "LD", "D", "RUD", "RL", "RLU", "LD", "R", "RL", "RL", "LD", "UD"},
                {"U", "UD", "RUD", "LU", "RD", "RL", "RLU", "RL", "RL", "RL", "LU", "UD"},
                {"R", "LU", "RU", "L", "RU", "RL", "RL", "RL", "RL", "RL", "RL", "LU"}
        };

        onMap1 = new char[][] {
                {' ', ' ', 'T', 'T', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'E'},
                {' ', 'T', ' ', ' ', 'I', 'P', ' ', 'T', 'T', ' ', 'F', ' '},
                {' ', 'F', ' ', 'T', ' ', 'T', ' ', ' ', ' ', ' ', ' ', 'T'},
                {' ', ' ', ' ', ' ', ' ', 'E', ' ', 'T', ' ', 'C', 'T', 'T'},
                {' ', 'T', ' ', ' ', 'T', ' ', ' ', ' ', ' ', ' ', 'T', 'M'},
                {' ', 'E', 'T', ' ', ' ', ' ', 'I', 'T', ' ', ' ', 'F', ' '},
                {'T', ' ', ' ', 'P', ' ', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {' ', ' ', ' ', 'T', 'C', ' ', ' ', ' ', ' ', ' ', ' ', 'T'}
        };

        start1 = new Coordinate(20,535);
        end1 = new Coordinate(908, 235);


        walls2 = new String[][] {
                {"RD", "RLD", "RL", "LD", "RD", "RL", "RL", "RL", "LD", "RD", "RLD", "RLD"},
                {"UD", "UD", "R", "LU", "UD", "RD", "RL", "LD", "RU", "RLU", "RLU", "LU"},
                {"UD", "RU", "RL", "L", "UD", "UD", "", "RUD", "RLD", "RL", "RL", "LD"},
                {"UD", "RD", "RL", "LD", "UD", "UD", "", "UD", "UD", "D", "", "UD"},
                {"UD", "UD", "D", "UD", "UD", "RU", "RL", "LU", "UD", "UD", "", "UD"},
                {"UD", "UD", "UD", "UD", "RU", "RL", "RL", "RL", "LU", "RU", "LD", "UD"},
                {"RU", "LU", "RU", "LUD", "RD", "RL", "RLD", "RL", "RL", "RLD", "LU", "UD"},
                {"R", "RL", "RL", "RLU", "LU", "R", "RLU", "RL", "L", "RU", "RL", "LU"}
        };

        onMap2 = new char[][] {
                {'T', ' ', ' ', 'E', 'T', ' ', ' ', ' ', ' ', 'T', 'T', 'T'},
                {' ', 'P', 'T', ' ', ' ', 'T', ' ', 'T', ' ', 'B', 'T', 'T'},
                {' ', ' ', ' ', 'T', ' ', ' ', ' ', 'E', ' ', ' ', ' ', 'F'},
                {' ', 'T', ' ', ' ', 'P', ' ', ' ', ' ', ' ', 'T', ' ', ' '},
                {' ', ' ', 'T', ' ', ' ', 'T', ' ', 'T', ' ', ' ', ' ', ' '},
                {' ', ' ', ' ', ' ', ' ', ' ', ' ', ' ', 'T', ' ', 'E', ' '},
                {' ', 'C', 'F', ' ', 'T', ' ', ' ', ' ', ' ', ' ', ' ', ' '},
                {'T', ' ', 'I', ' ', ' ', 'T', 'C', ' ', 'T', 'I', ' ', 'T'}
        };

        start2 = new Coordinate(20,235);
        end2 = new Coordinate(908, 10);
    }

    public ImageIcon getMap1() {
        return m1;
    }
    public ImageIcon getMap2() {
        return m2;
    }

    public static int cArrayGetI(Coordinate coord) {
        for (int i=0; i<8; i++) {
            for (int j=0; j<12; j++) {
                if (c[i][j].getX() == coord.getX() && c[i][j].getY() == coord.getY()) {
                    return i;
                }
            }
        }
        return -1;
    }
    public static int cArrayGetJ(Coordinate coord) {
        for (int i=0; i<8; i++) {
            for (int j=0; j<12; j++) {
                if (c[i][j].getX() == coord.getX() && c[i][j].getY() == coord.getY()) {
                    return j;
                }
            }
        }
        return -1;
    }

    public static char[][] getOnMap1() {
        return onMap1;
    }
    public static char[][] getOnMap2() {
        return onMap2;
    }

    public static void removeOnMap1(int x, int y) {
        onMap1[x][y] = ' ';
    }
    public static void removeOnMap2(int x, int y) {
        onMap2[x][y] = ' ';
    }
}