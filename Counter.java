import greenfoot.*;

public class Counter extends Actor
{
    private int value = 0;

    private String label;

    private Color mainColor;

    public Counter(String text, Color color)
    {
        label = text;

        mainColor = color;

        updateImage();
    }

    public void setValue(int newValue)
    {
        value = newValue;

        updateImage();
    }
    
    private void updateImage()
    {
        GreenfootImage image =
        new GreenfootImage(260,70);

        // Fondo exterior
        image.setColor(new Color(30,30,30));
        image.fillRect(0,0,260,70);

        // Fondo interior
        image.setColor(new Color(60,60,60));
        image.fillRect(4,4,252,62);

        // Línea decorativa
        image.setColor(mainColor);
        image.fillRect(0,0,260,6);

        // Texto principal
        GreenfootImage text =
        new GreenfootImage(
        label + value,
        32,
        Color.WHITE,
        new Color(0,0,0,0)
        );

        image.drawImage(text, 20, 18);

        setImage(image);
    }
}