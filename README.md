# Assignment Slayer: Code Warrior

A 2D maze RPG written in Java (Swing), made in secondary school. You play as one of three students and fight your way through a two-stage maze of monsters, which are your school courses, collecting treasure as you go. To win, you have to defeat the Comp Sci **Miniboss** at the end of stage 1 to get your **Report Card**, then beat the even angrier **Boss** at the end of stage 2.

<p align="center">
  <img src="screenshots/character-select.png" width="49%" alt="Character select screen">
  <img src="screenshots/boss-fight.png" width="49%" alt="Fighting the final boss">
  <img src="screenshots/shop.png" width="49%" alt="The shop">
  <img src="screenshots/win-screen.png" width="49%" alt="Win screen">
</p>

## Gameplay

- **Pick a student.** Each character is based on me or one of my friends. Their stats and weaknesses match how each of us got along with our courses:

  | Character | Difficulty | Max health | Weak to (takes double damage) |
  |-----------|-----------|-----------|--------------------------------|
  | Angle     | Easy      | 200       | Nothing                         |
  | Jam       | Medium    | 100       | French                          |
  | Mary      | Hard      | 50        | Chem, English                   |

  Everyone takes double damage from the final Boss.

- **Explore the maze.** Each run picks one of three hand-built map layouts. Every layout has two stages on a 12 × 8 grid.
- **Fight courses.** Comsci, French, Physics, Chem and English monsters stand in your way. Combat is turn-based: **attack**, **shield** (blocks the counter-attack) or **heal**.
- **Open treasure chests** for coins, health and the occasional rare weapon drop.
- **Shop and gear up.** Spend coins on better "weapons" (study habits) or on +20 health:

  | Weapon | Damage | Cost | Description |
  |--------|--------|------|-------------|
  | Take Notes | 10 | free (starting weapon) | 100% chance to deal 10 damage |
  | Do Homework | 20 | 200 | 100% chance to deal 20 damage |
  | Study | 30 | 250 | 100% chance to deal 30 damage |
  | Take Test | 40 | 300 | 100% chance to deal 40 damage |
  | Last Minute Cram Session | 50 | 500 | 40% chance to deal 50 damage, also deals 10 damage to player |

<p align="center">
  <img src="src/miniboss.png" height="90" alt="Miniboss">
  &nbsp;&nbsp;&nbsp;
  <img src="src/boss.png" height="90" alt="Boss">
</p>

### Controls

| Key | Action |
|-----|--------|
| `W` `A` `S` `D` / arrow keys | Move |
| `E` | Player info |
| `N` | Weapon list and equip |
| `M` | Monster list |
| `P` | Shop |
| `H` | Help |

## Running it

You need **Java 17 or newer**. [Adoptium Temurin](https://adoptium.net/) is a free download.

1. Download `AssignmentSlayer.jar` from the [Releases](../../releases) page.
2. Double-click it, or run:

   ```bash
   java -jar AssignmentSlayer.jar
   ```

If the window looks too big or blurry on a high-DPI or scaled display (common on Windows laptops), run it with scaling turned off:

```bash
java -Dsun.java2d.uiScale=1 -jar AssignmentSlayer.jar
```

The UI was laid out with fixed pixel positions in a 900 × 640 window and uses the Calibri font, so text can look slightly different on macOS or Linux, where Calibri isn't installed.

### Building from source

```bash
mkdir -p build
javac -encoding UTF-8 -d build src/*.java
cp src/*.png build/
java -cp build Main
```

You can also open the folder in IntelliJ IDEA (`Assignment Slayer.iml`) and run `Main`.

## Java concepts used

**Object-oriented design**
- **Abstract classes:** `Player`, `Monster` and `Weapon` define shared behaviour and abstract methods (`getName()`, `getImg()`, `getHealth()`, `getDamage()`…).
- **Inheritance:** 3 playable characters, 7 monster types (5 courses + `Miniboss` + `Boss`) and 5 weapons all extend those base classes, with `super(...)` constructor chaining.
- **Polymorphism and overriding:** each character overrides `decHealth(...)` to apply its own weaknesses, so the combat code just calls `player.decHealth(monsterName, …)` and the right rules apply.
- **Encapsulation:** private fields with accessor and mutator methods. `Coordinate` is a small value class.

**GUI (Java Swing / AWT)**
- A custom `JFrame` subclass for the loading screen, animated with a `javax.swing.Timer`.
- `JLayeredPane` to layer the map, monsters, treasure and player sprites.
- `JButton`s with image icons for the character-select screen.
- `JOptionPane.showOptionDialog` with custom buttons and icons, reused as the combat menu, shop, inventory and monster list (paged with ← / → buttons).
- Event handling: lambda `ActionListener`s for buttons, and an anonymous `KeyAdapter` subclass for keyboard movement and hotkeys.
- Absolute positioning (`null` layout) and images loaded with `getResource(...)` so they're bundled inside the jar.

**Data structures and algorithms**
- **2D arrays as the game world:** one `String[][]` per stage stores which directions you can move from each tile (e.g. `"RLU"`), one `char[][]` stores what's on each tile (`T` treasure, `M` miniboss, `B` boss, letters for each course), and a `Coordinate[][]` maps grid cells to pixel positions.
- **Collision and movement validation:** `moveIsValid()` checks walls, then returns a code for what you'd walk into (wall, empty, monster, treasure, boss, stage exit, win).
- **Shell sort** to order the weapon inventory by damage.
- **`ArrayList`s** of monsters, treasure, weapons and their on-screen labels, kept in sync as things are defeated or picked up.
- **Randomness:** random map layout, 50% monster hit chance, 40% cram-session hit chance, random coin amounts and a 4% rare weapon drop from chests.

**Language features**
- Switch expressions (`case 'R' -> …`, Java 14+), enhanced `for` loops, static and instance members, constants returned from overridden methods, and Unicode resource filenames.

## Project structure

```
src/
  Main.java              entry point: menus, character select, game loop, end screens
  LoadingScreen.java     animated loading window (JFrame subclass)
  Map.java               the 3 map layouts: walls, entity placement, coordinates
  Coordinate.java        x/y value class
  Player.java            abstract player: movement, combat, treasure, shop, inventory
    Angle / Jam / Mary   playable characters (health and weaknesses)
  Monster.java           abstract monster
    Comsci / French / Physics / Chem / English / Miniboss / Boss
  Weapon.java            abstract weapon
    TakeNotes / DoHomework / Study / TakeTest / LastMinuteCramSession
  Treasure.java          chest loot (coins, health, rare weapon)
  *.png                  art: maps, sprites, character cards, screens
```

## Credits

- **Code and game design:** me
- **Sprites, monsters, bosses and treasure:** [guanovich](https://github.com/guanovich)
- **Weapon art:** me
- Characters are based on me and two of my friends.

## License

**All rights reserved.** You're welcome to download, play and tinker with the code for your own personal, non-commercial use. You may not publish, distribute or share this game or any modified version of it.

The artwork (sprites, monsters, bosses and treasure) is © guanovich, all rights reserved, and may not be used, copied or reused in any way outside of playing this game.

See [LICENSE](LICENSE) for the full terms.
