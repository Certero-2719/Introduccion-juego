import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class CrabPlayer here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CrabPlayer extends Player
{
    /**
     * Act - do whatever the CrabPlayer wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private int wormsCollected = 0;

    public void act()
    {
        movement();
        collectWorm();
        checkWolfCollision();
    }

    private void movement()
    {
        int dx = 0;
        int dy = 0;

        if(Greenfoot.isKeyDown("w")) dy -= speed;
        if(Greenfoot.isKeyDown("s")) dy += speed;
        if(Greenfoot.isKeyDown("a")) dx -= speed;
        if(Greenfoot.isKeyDown("d")) dx += speed;

        movePlayer(dx, dy);
    }

    private void collectWorm()
    {
        Worm worm = (Worm)getOneIntersectingObject(Worm.class);

        if(worm != null)
        {
            removeTouching(Worm.class);
            wormsCollected++;
        }
    }

    private void checkWolfCollision()
    {
        if(isTouching(WolfEnemy.class))
        {
            die();
        }
    }

    public int getScore()
    {
        return wormsCollected;
    }
    
}
