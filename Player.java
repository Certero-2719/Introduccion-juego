import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class Player here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class Player extends Actor
{
    /**
     * Act - do whatever the Player wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    protected int speed = 4;
    protected boolean alive = true;

    public void movePlayer(int dx, int dy)
    {
        setLocation(getX() + dx, getY() + dy);
    }

    public boolean isAlive()
    {
        return alive;
    }

    public void die()
    {
        alive = false;

    World world = getWorld();

    if(world != null)
    {
        world.removeObject(this);
    }
    }
    
    public void act()
    {
        // Add your action code here.
    }
}
