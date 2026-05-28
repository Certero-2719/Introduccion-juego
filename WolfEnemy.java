import greenfoot.*;

public class WolfEnemy extends Actor
{
    private int baseSpeed = 2;
    private int speed = 1;
    private int collisionCooldown = 0;

    private GreenfootImage up;
    private GreenfootImage down;
    private GreenfootImage left;
    private GreenfootImage right;

    public WolfEnemy()
    {
        up = new GreenfootImage("wolf_up.png");
        down = new GreenfootImage("wolf_down.png");
        left = new GreenfootImage("wolf_left.png");
        right = new GreenfootImage("wolf_right.png");

        scaleImages();

        setImage(down);

        setRotation(0);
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
        setRotation(0);
        updateDifficulty();
        if(collisionCooldown > 0)
        {
            collisionCooldown--;
        }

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
        int dx = 0;
        int dy = 0;

        if(player.getX() > getX())
        {
            dx = speed;
        }
        else if(player.getX() < getX())
        {
            dx = -speed;
        }

        if(player.getY() > getY())
        {
            dy = speed;
        }
        else if(player.getY() < getY())
        {
            dy = -speed;
        }

        updateDirectionSprite(dx, dy);

        moveWolf(dx, dy);
    }

    private void randomMovement()
    {
        int dx = Greenfoot.getRandomNumber(3) - 1;
        int dy = Greenfoot.getRandomNumber(3) - 1;

        dx *= speed;
        dy *= speed;

        updateDirectionSprite(dx, dy);

        moveWolf(dx, dy);
    }

    private void updateDirectionSprite(int dx, int dy)
    {
        setRotation(0);

        if(Math.abs(dx) > Math.abs(dy))
        {
            if(dx > 0)
            {
                setImage(right);
            }
            else if(dx < 0)
            {
                setImage(left);
            }
        }
        else
        {
            if(dy > 0)
            {
                setImage(down);
            }
            else if(dy < 0)
            {
                setImage(up);
            }
        }
    }

    private void moveWolf(int dx, int dy)
    {
        int oldX = getX();
        int oldY = getY();

        setLocation(oldX + dx, oldY + dy);

        if((isTouching(Rock.class) || isTouching(Bush.class))
        && collisionCooldown == 0)
        {
            setLocation(oldX, oldY);

            collisionCooldown = 15;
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
        int x = getX();
        int y = getY();

        if(x < 20)
        {
            setLocation(20, y);
        }

        if(x > getWorld().getWidth() - 20)
        {
            setLocation(getWorld().getWidth() - 20, y);
        }

        if(y < 20)
        {
            setLocation(x, 20);
        }

        if(y > getWorld().getHeight() - 20)
        {
            setLocation(x, getWorld().getHeight() - 20);
        }
    }
    
  private void updateDifficulty()
{
    GameWorld world =
    (GameWorld)getWorld();

    int timeLeft =
    world.getTimer().getTimeLeft();

    // Últimos 20 segundos
    if(timeLeft <= 20)
    {
        speed = 4;
    }

    // Final
    else if(timeLeft <= 60)
    {
        speed = 3;
    }

    // Mitad
    else if(timeLeft <= 120)
    {
        speed = 2;
    }

    // Inicio
    else
    {
        speed = 1;
    }
}
}