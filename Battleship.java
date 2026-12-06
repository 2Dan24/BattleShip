import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;

import java.util.Arrays;
/**
 * The Battleship class is used for creating a game board that has five preset ship locations
 * and can detect hits, misses and even when a ship has been sunk.
 *
 * @author Daniel Ricci
 * @version 1.5 
 */
public class Battleship
{
    ////Fields////
    private final int WINDOW_WIDTH = 700;
    private final int WINDOW_HEIGHT = 550;
    private String number[] = {" ", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
    private String letter[] = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
    private JButton reset;
    JFrame frame = new JFrame();
    JDialog over = new JDialog(frame, "You Won!", true);

    int sunk = 0;

    Ship ships[][] = new Ship[10][10];
    
    /**
     * Method that creates the game and game board
     */
    public void Board(int difficulty)
    {
        ///SETTING TITLE OF FRAME///
        frame.setTitle("BATTLESHIP");

        ///STOP RUNNING THE PROGRAM WHEN CLOSED///
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 

        ///SETTING SIZE OF THE JFrame///
        frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        ///WINDOW CANNOT BE RESIZED///
        frame.setResizable(false);

        //Creating a Reset button to add to end game popup
        reset = new JButton();
        reset .setText("RESET");
        reset.setSize(50, 50);
       

        ///CREATING NEW JPanels AND ADDING BUTTONS///
        JPanel panel = new JPanel(new GridLayout(10, 0, 20, 3));
        panel.setSize(100, 400);

        for(int i = 0; i <= 9; i++)
        { 
            JButton button = new JButton(letter[i]);
            panel.add(button);
        }

        JPanel panel2 = new JPanel(new GridLayout(0, 11, 12, 0));
        for(int i = 0; i <= 10; i++)
        {
            JButton button2 = new JButton(number[i]);
            panel2.add(button2);
        }

        JPanel panel3 = new JPanel(new GridLayout(10, 10, 2, 3));
        panel3.setSize(100, 400);

        placement(difficulty);

        //Custom colors added to the X and O for hit and miss
        Color miss = new Color(58, 156, 186);
        Color hit = new Color(189, 3, 3);
    
        //Nested loop going through row and column and placing the ships
        for( int row = 0; row < 10 ; row++)
        {

            for( int column = 0; column < 10; column++)
            {
                JButton tileButton = new JButton();
                Tile tile = new Tile(tileButton);
                Ship ship  = ships[row][column];
                if(ship != null)
                {
                    ship.addTile(tile);
                }

                panel3.add(tileButton);

                //Method that determines if a ship has been sunk, hit or missed
                tileButton.addActionListener(new ActionListener() 
                    {

                        @Override
                        public void actionPerformed(ActionEvent e) 
                        {
                            if(ship != null)
                            {
                                tileButton.setText("X");
                                tile.setHit(true);

                                if(ship.sunk())
                                {
                                    for(Tile t : ship.getTiles())
                                    {
                                        t.getButton().setForeground(hit);
                                    }
                                sunk++;

                                    if(sunk == 5){
                                        JLabel gameOver = new JLabel ("Game Over", JLabel.CENTER);
                                        over.setSize(200, 300);
                                        over.setLocationRelativeTo(frame);
                                        over.setResizable(false);
                                        over.add(reset, BorderLayout.SOUTH);
                                        //Adding label to window
                                        over.add(gameOver);
                                        over.setVisible(true);
                                    }
                                }

                            }
                            else
                            {
                                tileButton.setText("O");
                                tileButton.setForeground(miss);
                            }
                        }

                    });
                
                //Method that resets the end game popup
                reset.addActionListener(new ActionListener()
                    {
                        @Override
                        public void actionPerformed(ActionEvent e) 
                        {
                            if(tileButton != null)
                            {
                                tileButton.setText(" ");
                                tile.setHit(false);
                                tileButton.setForeground(Color.BLACK);
                                over.dispose();
                            }
                        }

                    });
            }
            
            //Creating color for the game board
            Color bs = new Color(0, 247, 181);
            Color bg = new Color(41, 74, 65);

            //Setting the game board to the custom colors
            panel.setBackground(bg);
            panel2.setBackground(bg);
            panel3.setBackground(bs);

            //Adding the panels to the frame
            frame.add(panel, BorderLayout.WEST); 
            frame.add(panel2, BorderLayout.NORTH);
            frame.add(panel3, BorderLayout.CENTER);
            frame.setVisible(true);
        }
    }

    public void placement(int difficulty){
        Ship carrier = new Ship(Ship.ShipType.CARRIER);
        Ship battleship = new Ship(Ship.ShipType.BATTLESHIP);
        Ship cruiser = new Ship(Ship.ShipType.CRUISER);
        Ship submarine = new Ship(Ship.ShipType.SUBMARINE);
        Ship destroyer = new Ship(Ship.ShipType.DESTROYER);

        if (difficulty == 1){
        ships[0][3] = ships[1][3] = ships[2][3] = cruiser;
        ships[0][4] = ships[1][4] = ships[2][4] = ships[3][4] = ships[4][4] = carrier;
        ships[0][5] = ships[1][5] = ships[2][5] = ships[3][5] = battleship;
        ships[6][3] = ships[7][3] = ships[8][3] = submarine;
        ships[6][5] = ships[7][5] = destroyer;
        }

        if (difficulty == 2){
        ships[6][5] = ships[7][5] = ships[8][5] = cruiser;
        ships[1][4] = ships[1][5] = ships[1][6] = ships[1][7] = ships[1][8] = carrier;
        ships[3][7] = ships[4][7] = ships[5][7] = ships[6][7] = battleship;
        ships[6][1] = ships[6][2] = ships[6][3] = submarine;
        ships[1][1] = ships[1][2] = destroyer;
        }

        if (difficulty == 3){
        ships[2][5] = ships[2][6] = ships[2][7] = cruiser;
        ships[3][0] = ships[4][0] = ships[5][0] = ships[6][0] = ships[7][0] = carrier;
        ships[9][0] = ships[9][1] = ships[9][2] = ships[9][3] = battleship;
        ships[0][0] = ships[0][1] = ships[0][2] = submarine;
        ships[8][9] = ships[9][9] = destroyer;
        }
    }
}
