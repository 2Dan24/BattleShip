import javax.swing.JButton;
/**
 * The Tile class is used to create new JButtons and to see if a ship has been hit.
 *
 * @author Daniel Ricci
 * @version May 16, 2023
 */
public class Tile
{
    ////Fields////
    private boolean hit;
    private JButton button;
    
    ////Constructor////
    /**
     * Constructor for default variables.
     * @param JButton newButton
     */
    public Tile(JButton newButton)
    {
        button = newButton;
        hit = false;
    }
    
    ////Methods////
    /**
     * Method to get 
     * @return hit
     */
    public boolean getHit()
    {
        return hit;
    }

    /**
     * Method to set a hit on the ship
     * @param 
     * @return newHit
     */
    public boolean setHit(boolean newHit)
    {
        hit= newHit;
        return newHit;
    }
    
    /**
    * Method to get button
    * @return button
    */
    public JButton getButton()
    {
        return button;
    }
    
    /**
    * Method to set button
    * @param JButton newButton
    * @return newButton
    */
    public JButton setButton(JButton newButton)
    {
        button = newButton;
        return newButton;
    }  
}
