# Cache Noisettes

A small sliding-puzzle game written in Java Swing. You control squirrels on a 4x4 board and have to walk each one onto a hole to drop its nut, without crashing into another squirrel, a flower, or the edge of the board. 25 hand-built levels.

Two of the squirrel colours (brown and black) are L-shaped: moving the head also drags a flower square along behind it, which blocks extra tiles and makes those levels trickier.

## Running it

No build tool, just plain javac:

```
javac *.java
java Main
```

That opens a level picker, then launches the board in a Swing window.

## Controls

- Click a squirrel to select it (console prints which one you picked).
- Use the four arrow buttons around the board to move it one tile at a time.
- A squirrel drops its nut automatically when it lands on an empty hole.
- Clear every nut to win; you're dropped back at the level picker after.

## Files

- `Main.java`: level select dialog and entry point.
- `Board.java`: the JFrame, grid rendering, movement and collision rules, win check.
- `Squirrel.java`: squirrel state, position, direction, nut, and the extra flower offset for L-shaped ones.
- `Level.java`: the 25 levels, each just a few lines placing squirrels and an optional flower.
- `Hole.java`: row/col/has-nut for the four fixed holes.
- `Picture.java`: loads an image and rotates it, used for both icons and the directional squirrel sprites.
- `icons/`: sprites. `levels/`: level preview bitmaps, unused by the game itself.

## What I learnt

Collision detection got messy fast once flowers and L-shaped squirrels entered the picture. Every rule (bounds, other squirrels, the flower) has to be checked against both the new head and the new body position, and that logic lives in one long method in `Board.java`. It works, but it's the kind of code where I wouldn't trust myself to add a sixth check without breaking the first five.

Swing's `ImageIcon` doesn't rotate images, so `Picture.java` does its own `AffineTransform` rotation for every arrow and squirrel sprite. That was the first time I'd had to think about image transforms instead of just loading a file and displaying it.

Hardcoding 25 levels as Java methods works, but it means every new level needs a recompile, and there's no way to tell whether a level is actually solvable without playing it myself.

## What I'd do differently

I'd pull movement and collision rules out of `Board` into their own class that only knows about grid positions, not Swing. Right now the game logic and the GUI code are tangled together, which makes it hard to test the rules without opening a window.

I'd store levels as data (JSON or a simple text grid) instead of Java methods, so adding or tweaking a level doesn't need a recompile, and a level file could be checked by a solver before I ship it.

I'd also drop the `.class` files from git. They're build output and just add noise to every diff; a `.gitignore` would have caught that from day one.
