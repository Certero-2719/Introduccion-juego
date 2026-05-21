import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class WolfEnemy here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class WolfEnemy extends Actor
{
    /**
     * Act - do whatever the WolfEnemy wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    private int speed = 3;

    public void act()
    {
        Player target = findNearestPlayer();

        if(target != null)
        {
            chasePlayer(target);
        }
        else
        {
            randomMovement();
        }

        checkEdges();
    }
    
    private Player findNearestPlayer()
    {
        Player nearest = null;

        double nearestDistance = Double.MAX_VALUE;

        for(Player player : getWorld().getObjects(Player.class))
        {
            if(player.isAlive())
            {
                double distance = distanceTo(player);

                if(distance < nearestDistance)
                {
                    nearestDistance = distance;
                    nearest = player;
                }
            }
        }

        return nearest;
    }
    
    private void chasePlayer(Player player)
    {
        turnTowards(player.getX(), player.getY());

        move(speed);
    }


    private void randomMovement()
    {
        move(speed);

        if(Greenfoot.getRandomNumber(100) < 5)
        {
            turn(Greenfoot.getRandomNumber(90) - 45);
        }
    }
    
    private double distanceTo(Actor actor)
    {
        int dx = getX() - actor.getX();
        int dy = getY() - actor.getY();

        return Math.sqrt(dx * dx + dy * dy);
    }


    private void checkEdges()
    {
        if(getX() <= 20 || getX() >= getWorld().getWidth() - 20)
        {
            turn(180);
        }

        if(getY() <= 20 || getY() >= getWorld().getHeight() - 20)
        {
            turn(180);
        }
    }
    
    
    
}
