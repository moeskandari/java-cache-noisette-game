import javax.swing.*;
import java.awt.*;
import java.util.HashSet;

public class Board extends JFrame {
    
    //attribiuts
    private int SIZE = 4; //size of the board 

    private JButton[][] gridButtons; //2d array for all the grid bottons 
    private Squirrel[] squirrels;

    private Squirrel selectedSquirrel;

    //4 sets for holes 
    private HashSet<Hole> holes;
    private Point flower; //for flowers 
    private int currentLevel ; //to store the current level number 
    

    //constructor
    public Board(int level){
        setTitle("Cache Noisettes level:" +level); // title 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //stp the program when press quit
        setSize(600, 600);
        setLayout(new BorderLayout()); //Boarder layout 

        gridButtons = new JButton[SIZE][SIZE]; //initialize 
        
        //a grid layoit for the actual grid game 
        JPanel gridPanel = new JPanel(new GridLayout(SIZE, SIZE));
        
        //loop through row and col 
        for (int row =0; row < SIZE ; row ++){
            for (int col =0; col < SIZE ; col ++){
                gridButtons[row][col] = new JButton();
                //empty pictures 0 degree rotation 
                Picture emptyPicture = new Picture("icons/Empty.png", 0);
                //idrow black lines as a grid 
                gridButtons[row][col].setBorder(BorderFactory.createLineBorder(Color.BLACK));
                gridButtons[row][col].setIcon(emptyPicture);
                int r = row;
                int c = col;
                //action listner 
                gridButtons[row][col].addActionListener(e -> selectedSquirrel(r, c));
                gridPanel.add(gridButtons[row][col]);//add bottons to thegrid 

            }
        }

        //add the bord on the screen
        add(gridPanel, BorderLayout.CENTER);
        
        //add arrow buttons
        addArrowButtons();

        //initialize squirrels and holes
        squirrels = new Squirrel[2];
        holes = new HashSet<>();
        flower =null;
        currentLevel = level; //set the current level
        loadLevel(level);//load the current level

     
        setLocationRelativeTo(null);
        setVisible(true);
    }

    //drow the arrows and add the action listner all in one method 
    private void addArrowButtons(){
        JPanel topPanel = new JPanel();
        JPanel bottomPanel = new JPanel();
        JPanel leftPanel = new JPanel();
        JPanel rightPanel = new JPanel();

        //rotate the images so they point in all directions 
        JButton upButton = new JButton(new Picture("icons/Arrow.png", 0));
        JButton downButton = new JButton(new Picture("icons/Arrow.png", 180));
        JButton leftButton = new JButton(new Picture("icons/Arrow.png", 270));
        JButton rightButton = new JButton(new Picture("icons/Arrow.png", 90));

        //add the action listners 
        upButton.addActionListener(e -> moveSelectedSquirrel(0));
        downButton.addActionListener(e -> moveSelectedSquirrel(180));
        leftButton.addActionListener(e -> moveSelectedSquirrel(270));
        rightButton.addActionListener(e -> moveSelectedSquirrel(90));

        //add the buttons to the panels
        topPanel.add(upButton);
        bottomPanel.add(downButton);
        leftPanel.add(leftButton);
        rightPanel.add(rightButton);

        //add the panels to window
        add(topPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.SOUTH);
        add(leftPanel, BorderLayout.WEST);
        add(rightPanel, BorderLayout.EAST);
    }


    private void selectedSquirrel(int row, int col){
        //check if the position clicked has squiral
        for (Squirrel squirrel: squirrels){
            if (squirrel != null && squirrel.getHeadRow() == row && squirrel.getHeadcol() == col){
                selectedSquirrel = squirrel;
                System.out.println("selected "+ squirrel.getColour() + "squirrel");
                return;
            }
        }
        selectedSquirrel = null;
        System.out.println("no squirrel was selected! ");
    }

    private void moveSelectedSquirrel(int direction){
        if (selectedSquirrel == null){
            System.out.println("no squirrel was selected ");
            return;
        }

        //calculate new position 
        int newRow = selectedSquirrel.getHeadRow();
        int newCol = selectedSquirrel.getHeadcol();

        if (direction == 0){
            newRow--;
        }
        if (direction == 180){
            newRow++;
        }
        if (direction == 270){
            newCol--;
        }
        if (direction == 90){
            newCol++;
        }

        //check if the move is allowed
        if (isMoveAllowed(selectedSquirrel, newRow, newCol)){
            //update squiral position
            if (direction == 0){
                selectedSquirrel.moveUp();
            }
            if (direction == 180){
                selectedSquirrel.moveDown();
            }
            if (direction == 270){
                selectedSquirrel.moveLeft();
            }
            if (direction == 90){
                selectedSquirrel.moveRight();
            }

            //check if the nut should drop
            if (selectedSquirrel.hasNut()){
                for (Hole hole : holes){
                    if (hole.getRow() == selectedSquirrel.getHeadRow() &&
                        hole.getCol() == selectedSquirrel.getHeadcol()&&
                        !hole.hasNut())
                    {
                        selectedSquirrel.dropNut();
                        hole.setNut(true);
                        System.out.println(selectedSquirrel.getColour() + "squirrel droped a nut at" + hole.getRow() +"," + hole.getCol());
                        break;
                    }
                }
            }

            //this will instead of clearing and placing squirrels
            updateBord();
            checkWin();
        }

        else{
            //move is not allowed dont move squirrel 
            System.out.println("move is not allowed ");
        }
    }


    private boolean isMoveAllowed(Squirrel squirrel, int newRow, int newCol){
        //check if the new head position allowed
        if (newRow < 0 || newRow >= SIZE || newCol < 0 || newCol >= SIZE){
            return false;
        }

        //checkthe body position 
        int [][] newBodyPositions = calculateNewBodyPositions(squirrel, newRow, newCol);
        for (int[] pos: newBodyPositions){
            int bodyRow = pos[0];
            int bodyCol = pos[1];
            if (bodyRow < 0 || bodyRow >= SIZE || bodyCol < 0 || bodyCol >= SIZE) {
                return false;
            }
        }
        //check the flower position for the L shaped 
        if (squirrel.isLShaped()){
            int newFlowerRow = squirrel.getFlowerRow();
            int newFlowerCol = squirrel.getFlowerCol();

            //check if the new flower position within bound 
            if (newFlowerRow < 0 || newFlowerRow >= SIZE || newFlowerCol < 0 || newFlowerCol >= SIZE){
                return false;
            }
        }
        

        //check the collition between other squirrels
        for (Squirrel other : squirrels) {
            if (other != null && other != squirrel) {
                // Check head overlap
                if (newRow == other.getHeadRow() && newCol == other.getHeadcol()) {
                    return false;
                }
                // Check for body part
                int[][] otherBody = other.getBodyPositions();
                for (int[] pos : newBodyPositions) {
                    for (int[] otherPos : otherBody) {
                        if (pos[0] == otherPos[0] && pos[1] == otherPos[1]) {
                            return false;
                        }
                    }
                }
                // Check new head against other body
                for (int[] otherPos : otherBody) {
                    if (newRow == otherPos[0] && newCol == otherPos[1]) {
                        return false;
                    }
                }
                // Check new body against other head
                for (int[] pos : newBodyPositions) {
                    if (pos[0] == other.getHeadRow() && pos[1] == other.getHeadcol()) {
                        return false;
                    }
                }
            }
        }

        //check colition with flower 
        if (flower != null){
            if (newRow == flower.x && newCol == flower.y){
                return false;
            }
            for (int[] pos : newBodyPositions){
                if (pos[0] == flower.x && pos[1] == flower.y){
                    return false;
                }
            }
        }

        return true; //if the ove is valid 
    }

    //get the body position based on which way its facing 
    public int[][] calculateNewBodyPositions(Squirrel squirrel, int newRow, int newCol){
        int [][] positions;
        if (squirrel.isLShaped()){
            positions = new int[2][2];
        }
        else{
            positions = new int[1][2];
        }
        int bodyRow = newRow;
        int bodyCol = newCol;
        int flowerRow = newRow;
        int flowerCol = newCol;

        if (squirrel.getDirectionAngle() == Squirrel.UP) {
            bodyRow++;
            if (squirrel.isLShaped()){
                if (squirrel.getColour().equals("Brown")){
                    flowerRow = newRow;
                    flowerCol = newCol + 1;
                }
                else if (squirrel.getColour().equals("Black")){
                    flowerRow = bodyRow;
                    flowerCol = bodyCol+1;
                }
            }
        } 
        else if (squirrel.getDirectionAngle() == Squirrel.DOWN) {
            bodyRow--;
            if (squirrel.isLShaped()){
                if (squirrel.getColour().equals("Brown")){
                    flowerRow = newRow;
                    flowerCol = newCol-1;
                }
                else if (squirrel.getColour().equals("Black")){
                    flowerRow = bodyRow;
                    flowerCol = bodyCol-1;
                }
            }
        } 
        else if (squirrel.getDirectionAngle() == Squirrel.LEFT) {
            bodyCol++;
            if (squirrel.isLShaped()){
                if (squirrel.getColour().equals("Brown")){
                    flowerRow = newRow -1;
                    flowerCol = newCol;
                }
                else if (squirrel.getColour().equals("Black")){
                    flowerRow = newRow +1;
                    flowerCol = bodyCol;
                }
            }
        } 
        else if (squirrel.getDirectionAngle() == Squirrel.RIGHT) {
            bodyCol--;
            if (squirrel.isLShaped()){
                if (squirrel.getColour().equals("Brown")){
                    flowerRow = newRow+ 1;
                    flowerCol = newCol;
                }
                else if (squirrel.getColour().equals("Black")){
                    flowerRow = newRow+1;
                    flowerCol = bodyCol;
                }
            }
        }

        positions[0] = new int[]{bodyRow, bodyCol}; //first position as the body 
        if (squirrel.isLShaped()){
            positions[1] = new int[]{flowerRow, flowerCol};//second position as the flower 
        }
        return positions;
    }


    //this will take care of clearig the board placing new squirrels and all other things in 1 
    //there for i can only use this at the end of every other drowing or clearing methods
    private void updateBord(){
        //clear the board 
        for (int row = 0; row < SIZE; row++) {
            for (int col = 0; col < SIZE; col++) {
                gridButtons[row][col].setIcon(new Picture("icons/Empty.png", 0));
            }
        }
        //drow holes 
        for (Hole hole : holes){
            String holepic;
            if (hole.hasNut() == true){
                holepic = "icons/HoleNut.png";
            }
            else {
                holepic = "icons/Hole.png";
            }
            gridButtons[hole.getRow()][hole.getCol()].setIcon(new Picture(holepic, 0));
        }
        
        if (flower != null){
            gridButtons[flower.x][flower.y].setIcon(new Picture("icons/Flower.png", 0));
        }
        //drw squirrels
        for (Squirrel squirrel : squirrels) {
            if (squirrel != null) {
                int row = squirrel.getHeadRow();
                int col = squirrel.getHeadcol();
                gridButtons[row][col].setIcon(squirrel.getHeadImage());

                int[][] bodyPositions = squirrel.getBodyPositions();
                for (int[] pos : bodyPositions) {
                    int bodyRow = pos[0];
                    int bodyCol = pos[1];
                    if (bodyRow >= 0 && bodyRow < SIZE && bodyCol >= 0 && bodyCol < SIZE) {
                        gridButtons[bodyRow][bodyCol].setIcon(squirrel.getBodyImage());
                    }

                    //if is l shape drow the flower
                    if (squirrel.isLShaped()){ //checl l shape
                        int flowerRow = bodyPositions[1][0]; //second position
                        int flowerCol = bodyPositions[1][1];

                        //check if the flower within boundry
                        if (flowerRow >= 0 && flowerRow < SIZE && flowerCol >= 0 && flowerCol < SIZE){
                            gridButtons[flowerRow][flowerCol].setIcon(new Picture("icons/SquirrelFlower.png", 0));
                        }
                    }
                }
            }
        }


    }


    private void loadLevel(int level){
        squirrels = new Squirrel[4]; //max amount of squirrels 
        holes.clear();

        //fixed holes
        holes.add(new Hole(0, 2));
        holes.add(new Hole(1, 0));
        holes.add(new Hole(2, 1));
        holes.add(new Hole(3, 3));

        flower = null;
        selectedSquirrel = null;
        currentLevel = level;

        //update the window title with level 
        setTitle("Cache Noisettes Level: " + level);

        //array to hold the flowers
        Point[] flowerArray = new Point[1]; //maximum 1 flower
        //call the levels
        boolean allowed = Level.loadLevel(level, squirrels, flowerArray);
        if (allowed){
            flower = flowerArray[0];
        }
        else{
            System.out.println("invalid level "+ level+"going back to level 1");
            Level.loadLevel(1, squirrels, flowerArray); //set back to level 1
            currentLevel = 1;
        }

        updateBord();
        System.out.println("loading level "+ currentLevel); //debug message of the current level

    }

    //win condition 
    private void checkWin(){
        int totalNuts = 0;

        //add the number of squirrels with nuts 
        for (Squirrel squirrel : squirrels){
            if (squirrel != null && squirrel.hasNut()){
                totalNuts++;
            }
        }

        //if the all the squirrels dont have nuts then win 
        if (totalNuts == 0){
            JOptionPane.showMessageDialog(this, "woow you have won", "congragulation", JOptionPane.INFORMATION_MESSAGE);
            dispose();// close the game and show the message 
            SwingUtilities.invokeLater(Main::levelSelectionMenu); //show the level secting again in a loop 
            
        }

    }



}