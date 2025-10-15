import java.awt.*;
import java.awt.event.*;
import javax.swing.*;
import javax.swing.event.*;
import javax.swing.JPanel;
import javax.swing.JFrame;
import java.util.Arrays;
import java.awt.event.ActionListener;
/**
 * The Battleship class is used for creating a game board that has five preset ship locations
 * and can detect hits, misses and even when a ship has been sunk.
 *
 * @author Daniel Ricci
 * @version 1 May 07, 2023
 */
public class Battleship extends JFrame
{
    ////Fields////
    private JFrame frame;
    private JPanel panel;
    private JPanel panel2;
    private JPanel panel3;
    private final int WINDOW_WIDTH = 700;
    private final int WINDOW_HEIGHT = 550;
    private String number[] = {" ", "1", "2", "3", "4", "5", "6", "7", "8", "9", "10"};
    private String letter[] = {"A", "B", "C", "D", "E", "F", "G", "H", "I", "J"};
    private JButton reset;
    private JButton tileButton;
    
    /**
     * Method that holds the game
     */
    public void BattleShipGame()
    {
        Board();
    }

    
    /**
     * Method that creates the game and game board
     */
    public void Board()
    {
       

        ///SETTING TITLE OF FRAME///
       this.setTitle("BATTLESHIP");

        ///STOP RUNNING THE PROGRAM WHEN CLOSED///
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); 

        ///SETTING SIZE OF THE JFrame///
        this.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);

        ///WINDOW CANNOT BE RESIZED///
        this.setResizable(false);

        //Creating a panel and adding Reset button to panel
        JPanel panelR = new JPanel();
        reset = new JButton();
        reset .setText("RESET");
        reset.setSize(50, 50);
        panelR.add(reset);
        this.add(panelR, BorderLayout.SOUTH);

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

        //Creating the ships
        Ship carrier = new Ship(Ship.ShipType.CARRIER);
        Ship battleship = new Ship(Ship.ShipType.BATTLESHIP);
        Ship cruiser = new Ship(Ship.ShipType.CRUISER);
        Ship submarine = new Ship(Ship.ShipType.SUBMARINE);
        Ship destroyer = new Ship(Ship.ShipType.DESTROYER);

        //Creating an array for the ships and placing them in hardcoded areas of the board
        Ship ships[][] = new Ship[10][10];
        ships[0][2] = ships[1][2] = ships[2][2] = cruiser;
        ships[0][5] = ships[0][6] = ships[0][7] = ships[0][8] = ships[0][9] = carrier;
        ships[9][0] = ships[8][0] = ships[7][0] = ships[6][0] = battleship;
        ships[9][4] = ships[9][5] = ships[9][6] = submarine;
        ships[4][8] = ships[4][9] = destroyer;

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
                                }

                            }
                            else
                            {
                                tileButton.setText("O");
                                tileButton.setForeground(miss);
                            }
                        }

                    });
                
                //Method that resets the game board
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
            this.add(panel, BorderLayout.WEST); 
            this.add(panel2, BorderLayout.NORTH);
            this.add(panel3, BorderLayout.CENTER);
            this.add(panelR, BorderLayout.SOUTH);
            this.setVisible(true);
        }
    }

    
}