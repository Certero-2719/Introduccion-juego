import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class CatPlayer here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class CatPlayer extends Player
{
    /**
     * Act - do whatever the CatPlayer wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private int miceCollected = 0;

    public void act()
    {
        movement();
        collectMouse();
        checkWolfCollision();
    }

    private void movement()
    {
        int dx = 0;
        int dy = 0;

        if(Greenfoot.isKeyDown("up")) dy -= speed;
        if(Greenfoot.isKeyDown("down")) dy += speed;
        if(Greenfoot.isKeyDown("left")) dx -= speed;
        if(Greenfoot.isKeyDown("right")) dx += speed;

        movePlayer(dx, dy);
    }

    private void collectMouse()
    {
        Mouse mouse = (Mouse)getOneIntersectingObject(Mouse.class);

        if(mouse != null)
        {
            removeTouching(Mouse.class);
            miceCollected++;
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
        return miceCollected;
    }
}
