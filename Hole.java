import java.util.HashSet;

public class Hole {
    private int row;
    private int col;
    private boolean hasNut;

    //initialise the attributes 
    public Hole(int row, int col) {
        this.row = row;
        this.col = col;
        this.hasNut = false; //default 
    }

    //getters and setters 

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean hasNut() {
        return hasNut;
    }

    public void setNut(boolean hasNut) {
        this.hasNut = hasNut;
    }
}
