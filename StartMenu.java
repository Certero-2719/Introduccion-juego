import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StartMenu here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StartMenu extends World
{

    /**
     * Constructor for objects of class StartMenu.
     * 
     */
    public StartMenu()
    {
        super(1000, 700, 1);

        setBackground("start_background.png");

        prepare();
    }
    
        private void prepare()
    {
        GreenfootImage start =
        new GreenfootImage(
        "PRESIONA SPACE",
        48,
        Color.YELLOW,
        new Color(0,0,0,0)
        );
    
        getBackground().drawImage(start, 250, 560);
    }
    
    public void act()
    {
        if(Greenfoot.isKeyDown("space"))
        {
            Greenfoot.setWorld(new GameWorld());
        }
    }
}
