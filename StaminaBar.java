import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class StaminaBar here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class StaminaBar extends Actor
{
    /**
     * Act - do whatever the StaminaBar wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    
    private Player player;

    private Color barColor;

    public StaminaBar(Player target, Color color)
    {
        player = target;

        barColor = color;

        updateBar();
    }

    public void act()
    {
        updateBar();
    }
    
    private void updateBar()
    {
        GreenfootImage image =
        new GreenfootImage(220,30);

        // Fondo
        image.setColor(new Color(30,30,30));
        image.fillRect(0,0,220,30);

        // Interior
        image.setColor(new Color(60,60,60));
        image.fillRect(3,3,214,24);

        int width =
        (int)((player.getStamina() /
        (double)player.getMaxStamina()) * 214);

        image.setColor(barColor);

        image.fillRect(3,3,width,24);

        setImage(image);
    }
    
}
