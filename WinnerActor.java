import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class WinnerActor here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class WinnerActor extends Actor
{
    /**
     * Act - do whatever the WinnerActor wants to do. This method is called whenever
     * the 'Act' or 'Run' button gets pressed in the environment.
     */
    public void act()
    {
        // Add your action code here.
    }
    public WinnerActor(String imageName,
    int width,
    int height)
    {
        GreenfootImage image =
        new GreenfootImage(imageName);

        image.scale(width, height);

        setImage(image);
    }
}
