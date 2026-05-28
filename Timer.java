import greenfoot.*;

public class Timer extends Actor
{
    private int frames = 5400;

    public void act()
    {
        updateTimer();
    }

    private void updateTimer()
    {
        if(frames > 0)
        {
            frames--;
        }

        int seconds = frames / 60;

        GreenfootImage image =
        new GreenfootImage(260,70);

        // Fondo exterior
        image.setColor(new Color(20,20,20));
        image.fillRect(0,0,260,70);

        // Fondo interior
        image.setColor(new Color(50,50,50));
        image.fillRect(4,4,252,62);

        // Barra superior amarilla
        image.setColor(Color.YELLOW);
        image.fillRect(0,0,260,6);

        GreenfootImage text =
        new GreenfootImage(
        "TIEMPO: " + seconds,
        32,
        Color.YELLOW,
        new Color(0,0,0,0)
        );

        image.drawImage(text, 20, 18);

        setImage(image);
    }

    public int getTimeLeft()
    {
        return frames / 60;
    }
}