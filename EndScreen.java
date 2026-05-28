import greenfoot.*;

public class EndScreen extends World
{
    public EndScreen(String winner)
    {
        super(1000, 700, 1);

        setBackground("end_background.png");

        prepare(winner);
    }
    
        private void prepare(String winner)
    {
        showText("PRESIONA R PARA REINICIAR", 500, 620);
    
        if(winner.equals("GANA EL CONEJO"))
        {
            WinnerActor rabbit =
            new WinnerActor("rabbit_win.png", 320, 320);
    
            addObject(rabbit, 500, 340);
        }
    
        else if(winner.equals("GANA LA LIEBRE"))
        {
            WinnerActor hare =
            new WinnerActor("hare_win.png", 320, 320);
    
            addObject(hare, 500, 340);
        }
    }
    
    public void act()
    {
        if(Greenfoot.isKeyDown("r"))
        {
            Greenfoot.setWorld(new StartMenu());
        }
    }
}