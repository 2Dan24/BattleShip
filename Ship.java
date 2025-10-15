import java.util.ArrayList;
/**
 * The Ship class is used for creating a new ShipType, ArrayList and a method that 
 * determines if a ship has been sunk.
 *
 * @author Daniel Ricci
 * @version May 16, 2023
 */
public class Ship
{
    ////Fields////
    private ShipType shipType;
    private ArrayList<Tile> tiles;
    
    ////Method that has a fixed set of pre-defined values for ships
    public enum ShipType
    {
        CARRIER, BATTLESHIP, CRUISER, SUBMARINE, DESTROYER
    }
    
    ////Constructors////
    /**
     * Constructor for default variables ().
     */
    public Ship(ShipType newShipType)
    {
        shipType = newShipType;
        tiles = new ArrayList<Tile>();
    }
    
    ////Methods////
    /**
     * Method to get ShipType
     * @return shiptype
     */
     public ShipType getShipType()
    {
        return shipType;
    }
    
    /**
     * Method to set ShipType
     * @param newShipType
     */
    public void setShipType(ShipType newShipType)
    {
        shipType = newShipType;
    }
    
    /**
     * Method that gets the tiles in the ArrayList
     * @return tiles
     */
    public ArrayList<Tile> getTiles()
    {
        return tiles;
    }
    
    /**
     * Method that adds tiles to the ArrayList
     * @return Tiles
     */
    public ArrayList<Tile> addTile(Tile newTile)
    {
       tiles.add(newTile);
       return tiles;
    }
    
    
    /**
     * Method that determines whether or not a ship has been sunk
     * @return true
     * @return false
     */
    public boolean sunk()
    {
        for(Tile t : tiles)
        {
            if(! t.getHit())
            {
                return false;
            }
        }
        return true;
    }
}