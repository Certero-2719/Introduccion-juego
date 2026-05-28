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
    private GreenfootImage up;
    private GreenfootImage down;
    private GreenfootImage left;
    private GreenfootImage right;    
    private int wormsCollected = 0;

    public CrabPlayer()
    {
        up = new GreenfootImage("rabbit_up.png");
        down = new GreenfootImage("rabbit_down.png");
        left = new GreenfootImage("rabbit_left.png");
        right = new GreenfootImage("rabbit_right.png");

        scaleImages();

        setImage(down);
    }
    
    private void scaleImages()
    {
        up.scale(48,48);
        down.scale(48,48);
        left.scale(48,48);
        right.scale(48,48);
    }
    
    public void act()
    {
        if(!isAlive()) return;

        movement();

        collectWorm();

        checkWolfCollision();
    }
     private void collectWorm()
{
    Worm worm =
    (Worm)getOneIntersectingObject(Worm.class);

    if(worm != null)
    {
        getWorld().removeObject(worm);

        wormsCollected++;

        // Greenfoot.playSound("collect.wav");
    }
}
    protected void movePlayer(int dx, int dy)
{
    int oldX = getX();
    int oldY = getY();

    setLocation(oldX + dx, oldY + dy);

    if(isTouching(Rock.class) ||
    isTouching(Bush.class))
    {
        setLocation(oldX, oldY);
    }
}

        private void movement()
    {
        boolean sprinting =
        Greenfoot.isKeyDown("shift");
    
        updateStamina(sprinting);
    
        if(Greenfoot.isKeyDown("w"))
        {
            movePlayer(0,-currentSpeed);
    
            setImage(up);
        }
    
        if(Greenfoot.isKeyDown("s"))
        {
            movePlayer(0,currentSpeed);
    
            setImage(down);
        }
    
        if(Greenfoot.isKeyDown("a"))
        {
            movePlayer(-currentSpeed,0);
    
            setImage(left);
        }
    
        if(Greenfoot.isKeyDown("d"))
        {
            movePlayer(currentSpeed,0);
    
            setImage(right);
        }
    }
    
    public int getWormsCollected()
    {
        return wormsCollected;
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
