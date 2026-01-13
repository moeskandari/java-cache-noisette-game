import javax.swing.*;

public class Main {
    public static void main(String[] args){
        SwingUtilities.invokeLater(() -> levelSelectionMenu());
        
    }

    public static void levelSelectionMenu(){
        JComboBox<String> selector = new JComboBox<>(new String[] {"level 1", "level 2", "level 3", "level 4", "level 5", "level 6", "level 7", 
    "level 8", "level 9", "level 10", "level 11", "level 12", "level 13", "level 14", "level 15", "level 16", "level 17", "level 18", "level 19", 
"level 20", "level 21", "level 22", "level 23", "level 24", "level 25"});
        JPanel panel = new JPanel();
        panel.add(new JLabel("select level"));//label of text
        panel.add(selector);

        //show the menu with ok and cancell option 
        int result = JOptionPane.showConfirmDialog(null, panel, "choose level", 
        JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);

        if (result == JOptionPane.OK_OPTION){ //if user clicked OK
            String selected = (String) selector.getSelectedItem();//get selected level as string
            //convert the level thingy to int by removing the "level "
            int level = Integer.parseInt(selected.replace("level ", ""));
            
            //create the game board
            try{
                Board board = new Board(level);
                board.setVisible(true);
            }
            catch (Exception e){ //incase of any exeption
                System.err.println("game board failed :" + e.getMessage());
            }
        }

        else{ //if user pressed cancell or quit 
            System.exit(0);//exit program 

        }
    }

}
