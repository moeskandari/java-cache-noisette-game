import javax.swing.*;

public class Squirrel {
    //attributes
    public static int UP = 0;
    public static int RIGHT = 90;
    public static int DOWN = 180;
    public static int LEFT = 270;
    
    private String colour;
    private int directionAngle; // 0:up  90:rigt  180:down  270:left
    private int headrow; //row of head of S
    private int headcol; // col of head of S 
    private boolean hasNut;
    private boolean isLShaped;
    private int flowerRow;
    private int flowerCol;

    //constructor
    public Squirrel(String colour, int directionAngle, int headrow, int headcol, boolean hasNut){
        //initialize the attributes 
        this.colour=colour;
        this.directionAngle=directionAngle;
        this.headrow=headrow;
        this.headcol=headcol;
        this.hasNut=hasNut;

        //set the broen and black squirrel to l shape
        this.isLShaped = colour.equals("Brown") || colour.equals("Black");
        setFlowerPos();
    }

    //getter for image of the head 
    public Picture getHeadImage(){
        String nut;
        if (hasNut){
            nut = "Nut";
        }
        else{
            nut = "";
        }
        return new Picture("icons/" + colour + "Squirrel1" + nut + ".png", directionAngle);
    }

    //getter for image of the boddy 
    public Picture getBodyImage(){
        return new Picture("icons/" + colour + "Squirrel2.png", directionAngle);
    }

    //head row getter
    public int getHeadRow(){
        return headrow;
    }

    //head col getter
    public int getHeadcol(){
        return headcol;
    }

    //colour getter
    public String getColour(){
        return colour;
    }

    //direction getter
    public  int getDirectionAngle(){
        return directionAngle;
    }

    //has nuts getter
    public boolean hasNut(){
        return hasNut;
    }

    //nut setter
    public void setNut(boolean hasNut){
        this.hasNut=hasNut;
    }

    public void moveUp(){
        this.headrow--;
        if (isLShaped){
            this.flowerRow--;
        }
    }

    public void moveDown(){
        this.headrow++;
        if (isLShaped){
            this.flowerRow++;
        }
    }

    public void moveLeft(){
        this.headcol--;
        if (isLShaped){
            this.flowerCol--;
        }
    }

    public void moveRight(){
        this.headcol++;
        if (isLShaped){
            this.flowerCol++;
        }
    }

    //drop the nut methos
    public void dropNut(){
        this.hasNut = false;
    }

    public boolean isLShaped(){
        return isLShaped;
    }

    public int getFlowerRow(){
        return flowerRow;
    }

    public int getFlowerCol(){
        return flowerCol;
    }


    //get the body position based on which way its facing 
    public int[][] getBodyPositions(){
        int [][] positions; 
        if (isLShaped){
            positions = new int[2][2]; // 2 position for being l shaped 
        }
        else{
            positions = new int[1][2]; //1 position for only squirrel
        }
        int bodyRow = headrow;
        int bodyCol = headcol;

        if (directionAngle == UP) {
            bodyRow++;
        } else if (directionAngle == DOWN) {
            bodyRow--;
        } else if (directionAngle == LEFT) {
            bodyCol++;
        } else if (directionAngle == RIGHT) {
            bodyCol--;
        }

        positions[0] = new int[]{bodyRow, bodyCol};
        if (isLShaped){
            positions[1] = new int[]{flowerRow, flowerCol};//set the second position the flower
        }
        return positions;
    }

    private void setFlowerPos(){
        if (!isLShaped){
            return;
        }

        if (colour.equals("Brown")){ //for brown squirrels place flower on right of thir head

            flowerRow = headrow;
            flowerCol = headcol;
            
            if (directionAngle == UP){
                flowerCol++;
            }
            
            if (directionAngle == DOWN){
                flowerCol--;
            }
            
            if (directionAngle == LEFT){
                flowerRow--;
            }
            
            if (directionAngle == RIGHT){
                flowerRow++;
            }
        }

        else if (colour.equals("Black")){ //for black squirrel place on the right of its body 
            int bodyRow = headrow;
            int bodyCol = headcol;

            if (directionAngle == UP){
                bodyRow++; //body one below head 
                flowerRow = bodyRow; //set flower and body row 
                flowerCol = bodyCol+1; //flower one col right of body 
            }
            
            if (directionAngle == DOWN){
                bodyRow--;
                flowerRow = bodyRow; 
                flowerCol = bodyCol-1; 
            }
            
            if (directionAngle == LEFT){
                bodyCol++; //body one right of the head
                flowerRow = bodyRow-1; //flower one below body
                flowerCol = bodyCol; //set flower and body col
            }
            
            if (directionAngle == RIGHT){
                bodyCol--;
                flowerRow = bodyRow+1; 
                flowerCol = bodyCol; 
            }

        }

        
    
    }
}
