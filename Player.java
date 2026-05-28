import greenfoot.*;

public class Player extends Actor
{
    protected int wormsCollected = 0;
    protected int miceCollected = 0;

    protected boolean alive = true;

    protected int stamina = 100;

    protected int maxStamina = 100;

    protected int normalSpeed = 4;

    protected int sprintSpeed = 7;

    protected int currentSpeed = 4;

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
            world.addObject(
            new Explosion(),
            getX(),
            getY()
            );

            world.removeObject(this);
        }
    }

    protected void updateStamina(boolean sprinting)
    {
        if(sprinting && stamina > 0)
        {
            currentSpeed = sprintSpeed;

            stamina--;
        }
        else
        {
            currentSpeed = normalSpeed;

            if(stamina < maxStamina)
            {
                stamina++;
            }
        }
    }

    public int getStamina()
    {
        return stamina;
    }

    public int getMaxStamina()
    {
        return maxStamina;
    }
    
    
}