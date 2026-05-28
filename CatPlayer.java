import greenfoot.*;

public class CatPlayer extends Player
{
    private GreenfootImage up;
    private GreenfootImage down;
    private GreenfootImage left;
    private GreenfootImage right;

    public CatPlayer()
    {
        up = new GreenfootImage("hare_up.png");
        down = new GreenfootImage("hare_down.png");
        left = new GreenfootImage("hare_left.png");
        right = new GreenfootImage("hare_right.png");

        scaleImages();

        setImage(down);
    }

    private void scaleImages()
    {
        up.scale(72,72);
        down.scale(72,72);
        left.scale(72,72);
        right.scale(72,72);
    }

    public void act()
    {
        if(!alive)
        {
            return;
        }

        movement();

        collectMouse();

        checkWolfCollision();
    }

    private void movement()
    {
        boolean sprinting =
        Greenfoot.isKeyDown("enter");

        updateStamina(sprinting);

        if(Greenfoot.isKeyDown("up"))
        {
            movePlayer(0,-currentSpeed);

            setImage(up);
        }

        if(Greenfoot.isKeyDown("down"))
        {
            movePlayer(0,currentSpeed);

            setImage(down);
        }

        if(Greenfoot.isKeyDown("left"))
        {
            movePlayer(-currentSpeed,0);

            setImage(left);
        }

        if(Greenfoot.isKeyDown("right"))
        {
            movePlayer(currentSpeed,0);

            setImage(right);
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


    private void collectMouse()
    {
        Mouse mouse =
        (Mouse)getOneIntersectingObject(Mouse.class);

        if(mouse != null)
        {
            getWorld().removeObject(mouse);

            miceCollected++;

            // Greenfoot.playSound("collect.wav");
        }
    }

    private void checkWolfCollision()
    {
        WolfEnemy wolf =
        (WolfEnemy)getOneIntersectingObject(WolfEnemy.class);

        if(wolf != null)
        {
            die();
        }
    }

    public int getMiceCollected()
    {
        return miceCollected;
    }
}