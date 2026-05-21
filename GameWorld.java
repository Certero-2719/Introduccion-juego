import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * Write a description of class GameWorld here.
 * 
 * @author (your name) 
 * @version (a version number or a date)
 */
public class GameWorld extends World
{

    /**
     * Constructor for objects of class GameWorld.
     * 
     */
    
    private CrabPlayer crab;
    private CatPlayer cat;

    public GameWorld()
    {
        super(1000, 700, 1);

        prepare();
    }

    public void prepare()
    {
        crab = new CrabPlayer();
        cat = new CatPlayer();

        addObject(crab, 150, 300);
        addObject(cat, 850, 300);

        WolfEnemy wolf = new WolfEnemy();
        addObject(wolf, 500, 350);

        spawnWorms();
        spawnMice();
    }
    
    private void spawnWorms()
    {
        for(int i = 0; i < 5; i++)
        {
            addObject(
                new Worm(),
                Greenfoot.getRandomNumber(900) + 50,
                Greenfoot.getRandomNumber(600) + 50
            );
        }
    }

    private void spawnMice()
    {
        for(int i = 0; i < 5; i++)
        {
            addObject(
                new Mouse(),
                Greenfoot.getRandomNumber(900) + 50,
                Greenfoot.getRandomNumber(600) + 50
            );
        }
    }
    
    public void act()
    {
        checkWinner();
    }
    
    private boolean gameEnded = false;

private void checkWinner()
{
    if(gameEnded) return;

    // VICTORIA POR RECOLECCIÓN

    if(crab != null && crab.isAlive() && crab.getScore() >= 5)
    {
        endGame("GANA JUGADOR 1");
    }

    if(cat != null && cat.isAlive() && cat.getScore() >= 5)
    {
        endGame("GANA JUGADOR 2");
    }

    // VICTORIA POR SUPERVIVENCIA

    if(crab != null && !crab.isAlive())
    {
        endGame("GANA JUGADOR 2");
    }

    if(cat != null && !cat.isAlive())
    {
        endGame("GANA JUGADOR 1");
    }
}

    private void endGame(String message)
{
    gameEnded = true;

    showText(message, 500, 350);

    Greenfoot.stop();
}
}
