import java.awt.Point; //for representing the flower

public class Level {
    
    //mathod to load a specific level
    public static boolean loadLevel(int level, Squirrel[] squirrels, Point[] flower){
        switch (level) {
            case 1:
                return level1(squirrels, flower);
            case 2:
                return level2(squirrels, flower);
            case 3:
                return level3(squirrels, flower);
            case 4:
                return level4(squirrels, flower);
            case 5:
                return level5(squirrels, flower);
            case 6:
                return level6(squirrels, flower);
            case 7:
                return level7(squirrels, flower);
            case 8:
                return level8(squirrels, flower);
            case 9:
                return level9(squirrels, flower);
            case 10:
                return level10(squirrels, flower);
            case 11:
                return level11(squirrels, flower);
            case 12:
                return level12(squirrels, flower);
            case 13:
                return level13(squirrels, flower);
            case 14:
                return level14(squirrels, flower);
            case 15:
                return level15(squirrels, flower);
            case 16:
                return level16(squirrels, flower);
            case 17:
                return level17(squirrels, flower);
            case 18:
                return level18(squirrels, flower);
            case 19:
                return level19(squirrels, flower);
            case 20:
                return level20(squirrels, flower);
            case 21:
                return level21(squirrels, flower);
            case 22:
                return level22(squirrels, flower);
            case 23:
                return level23(squirrels, flower);
            case 24:
                return level24(squirrels, flower);
            case 25:
                return level25(squirrels, flower);
            default:
                return false;
        }
    }

    //level methods
    private static boolean level1(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Red", Squirrel.RIGHT, 1, 1, true);
        squirrels[1] = new Squirrel("Grey", Squirrel.DOWN, 2, 3, true);
        flower[0] = null; //no flower in level 1
        return true; //succesfull
    }

    private static boolean level2(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Brown", Squirrel.UP, 0, 1, true);
        squirrels[1] = new Squirrel("Grey", Squirrel.LEFT, 2, 2, true);
        flower[0] = new Point(1, 0); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level3(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.RIGHT, 0, 1, true);
        squirrels[1] = new Squirrel("Red", Squirrel.LEFT, 3, 0, true);
        flower[0] = new Point(0, 2); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level4(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.LEFT, 3, 2, true);
        squirrels[1] = new Squirrel("Brown", Squirrel.DOWN, 1, 3, true);
        flower[0] = new Point(1, 0); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level5(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Brown", Squirrel.LEFT, 2, 2, true);
        squirrels[1] = new Squirrel("Black", Squirrel.DOWN, 3, 1, true);
        flower[0] = new Point(0, 2); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level6(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.LEFT, 3, 1, true);
        squirrels[1] = new Squirrel("Red", Squirrel.LEFT, 2, 0, true);
        flower[0] = new Point(1, 0); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level7(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Brown", Squirrel.RIGHT, 0, 1, true);
        squirrels[1] = new Squirrel("Red", Squirrel.UP, 0, 3, true);
        flower[0] = new Point(0, 2); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level8(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.DOWN, 2, 3, true);
        squirrels[1] = new Squirrel("Red", Squirrel.RIGHT, 3, 2, true);
        flower[0] = new Point(3, 3); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level9(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Brown", Squirrel.RIGHT, 0, 1, true);
        squirrels[1] = new Squirrel("Black", Squirrel.UP, 1, 2, true);
        flower[0] = new Point(0, 2); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level10(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.DOWN, 2, 3, true);
        squirrels[1] = new Squirrel("Brown", Squirrel.UP, 2, 0, true);
        flower[0] = new Point(3, 3); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level11(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.DOWN, 1, 2, true);
        squirrels[1] = new Squirrel("Brown", Squirrel.DOWN, 2, 3, true);
        flower[0] = new Point(1, 0); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level12(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.LEFT, 3, 2, true);
        squirrels[1] = new Squirrel("Grey", Squirrel.DOWN, 2, 2, true);
        flower[0] = new Point(2, 1); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level13(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Grey", Squirrel.UP, 2, 2, true);
        squirrels[1] = new Squirrel("Brown", Squirrel.DOWN, 3, 1, true);
        flower[0] = new Point(0, 2); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level14(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.UP, 2, 0, true);
        squirrels[1] = new Squirrel("Brown", Squirrel.DOWN, 1, 1, true);
        flower[0] = new Point(3, 3); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level15(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Red", Squirrel.DOWN, 3, 0, true);
        squirrels[1] = new Squirrel("Black", Squirrel.LEFT, 3, 1, true);
        flower[0] = new Point(2, 1); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level16(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Red", Squirrel.RIGHT, 0, 3, true);
        squirrels[1] = new Squirrel("Brown", Squirrel.RIGHT, 1, 3, true);
        squirrels[2] = new Squirrel("Brown", Squirrel.RIGHT, 2, 2, true);
        flower[0] = null; //no flower in level 1
        return true; //succesfull
    }

    private static boolean level17(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("grey", Squirrel.DOWN, 2, 3, true);
        squirrels[1] = new Squirrel("Brown", Squirrel.UP, 2, 0, true);
        squirrels[2] = new Squirrel("Red", Squirrel.RIGHT, 3, 2, true);
        flower[0] = new Point(1, 0); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level18(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Brown", Squirrel.UP, 0, 0, true);
        squirrels[1] = new Squirrel("Red", Squirrel.LEFT, 2, 0, true);
        squirrels[2] = new Squirrel("Black", Squirrel.LEFT, 3, 1, true);
        flower[0] = new Point(3, 3); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level19(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Brown", Squirrel.UP, 0, 0, true);
        squirrels[1] = new Squirrel("Black", Squirrel.LEFT, 2, 0, true);
        squirrels[2] = new Squirrel("Red", Squirrel.RIGHT, 3, 1, true);
        flower[0] = new Point(3, 3); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level20(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Brown", Squirrel.DOWN, 1, 3, true);
        squirrels[1] = new Squirrel("Red", Squirrel.UP, 1, 1, true);
        squirrels[2] = new Squirrel("Black", Squirrel.LEFT, 3, 1, true);
        flower[0] = null; //no flower in level 1
        return true; //succesfull
    }

    private static boolean level21(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.DOWN, 1, 1, true);
        squirrels[1] = new Squirrel("Grey", Squirrel.DOWN, 2, 2, true);
        squirrels[2] = new Squirrel("Red", Squirrel.LEFT, 3, 2, true);
        flower[0] = new Point(1, 0); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level22(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Black", Squirrel.DOWN, 1, 2, true);
        squirrels[1] = new Squirrel("Red", Squirrel.RIGHT, 1, 1, true);
        squirrels[2] = new Squirrel("Brown", Squirrel.DOWN, 2, 3, true);
        flower[0] = null; //no flower in level 1
        return true; //succesfull
    }

    private static boolean level23(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Brown", Squirrel.LEFT, 1, 1, true);
        squirrels[1] = new Squirrel("Black", Squirrel.UP, 2, 2, true);
        squirrels[2] = new Squirrel("Red", Squirrel.RIGHT, 3, 1, true);
        flower[0] = new Point(0, 2); //no flower in level 1
        return true; //succesfull
    }

    private static boolean level24(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Grey", Squirrel.DOWN, 1, 1, true);
        squirrels[1] = new Squirrel("Red", Squirrel.UP, 1, 3, true);
        squirrels[2] = new Squirrel("Black", Squirrel.UP, 2, 2, true);
        flower[0] = null; //no flower in level 1
        return true; //succesfull
    }

    private static boolean level25(Squirrel[] squirrels, Point[] flower){

        squirrels[0] = new Squirrel("Grey", Squirrel.UP, 0, 0, true);
        squirrels[1] = new Squirrel("Red", Squirrel.LEFT, 1, 1, true);
        squirrels[2] = new Squirrel("Black", Squirrel.DOWN, 1, 3, true);
        squirrels[3] = new Squirrel("Brown", Squirrel.UP, 2, 2, true);
        flower[0] = null; //no flower in level 1
        return true; //succesfull
    }
    
}
