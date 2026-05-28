import greenfoot.*;
import java.util.ArrayList;

public class GameWorld extends World
{
    private CrabPlayer rabbit;
    private CatPlayer hare;
    private WolfEnemy wolf;

    private Counter rabbitCounter;
    private Counter hareCounter;
    private Timer timer;
    private boolean gameEnded = false;
    private GreenfootSound music;
    private ArrayList<int[]> usedPositions;
    private StaminaBar rabbitBar;
    private StaminaBar hareBar;
    
    public GameWorld()
    {
        super(1000, 700, 1);

        setBackground("background.png");

        usedPositions = new ArrayList<int[]>();

        prepare();

        music = new GreenfootSound("music.wav");

        music.playLoop();
    }

    private void prepare()
    {
        spawnPlayers();
        reservePlayerZones();
        spawnWolf();
        spawnRocks();
        spawnBushes();
        spawnWorms();
        spawnMice();
        createHUD();
    }

        private void reservePlayerZones()
    {
        usedPositions.add(new int[]{150,150});
    
        usedPositions.add(new int[]{850,550});
    
        usedPositions.add(new int[]{500,350});
    }
    private void spawnPlayers()
    {
        rabbit = new CrabPlayer();

        addObject(rabbit, 150, 150);

        hare = new CatPlayer();

        addObject(hare, 850, 550);
    }

    private void spawnWolf()
    {
        wolf = new WolfEnemy();

        addObject(wolf, 500, 350);
    }

    private void spawnWorms()
    {
        for(int i = 0; i < 5; i++)
        {
            int[] pos = getValidPosition();

            addObject(new Worm(), pos[0], pos[1]);
        }
    }

    private void spawnMice()
    {
        for(int i = 0; i < 5; i++)
        {
            int[] pos = getValidPosition();

            addObject(new Mouse(), pos[0], pos[1]);
        }
    }

    private void spawnRocks()
    {
        for(int i = 0; i < 4; i++)
        {
            int[] pos = getValidPosition();

            addObject(new Rock(), pos[0], pos[1]);
        }
    }

    private void spawnBushes()
    {
        for(int i = 0; i < 5; i++)
        {
            int[] pos = getValidPosition();

            addObject(new Bush(), pos[0], pos[1]);
        }
    }

    private void createHUD()
    {
        rabbitCounter = new Counter("CONEJO: ", Color.GREEN);

        addObject(rabbitCounter, 120, 30);

        hareCounter = new Counter("LIEBRE: ", Color.CYAN);

        addObject(hareCounter, 850, 30);
        rabbitBar = new StaminaBar(rabbit, Color.GREEN);
        addObject(rabbitBar, 120, 80);
        
        hareBar =
        new StaminaBar(hare, Color.CYAN);
        
        addObject(hareBar, 850, 80);
        timer = new Timer();

        addObject(timer, 500, 30);
    }
    

    public void act()
    {
        if(gameEnded) return;

        updateHUD();

        checkWinCondition();
    }

    private void updateHUD()
    {
        rabbitCounter.setValue(rabbit.getWormsCollected());

        hareCounter.setValue(hare.getMiceCollected());
    }

    private void checkWinCondition()
    {
        if(!rabbit.isAlive())
        {
            endGame("GANA LA LIEBRE");
        }

        else if(!hare.isAlive())
        {
            endGame("GANA EL CONEJO");
        }

        else if(rabbit.getWormsCollected() >= 5)
        {
            endGame("GANA EL CONEJO");
        }

        else if(hare.getMiceCollected() >= 5)
        {
            endGame("GANA LA LIEBRE");
        }

        else if(timer.getTimeLeft() <= 0)
        {
            if(rabbit.getWormsCollected() >
            hare.getMiceCollected())
            {
                endGame("GANA EL CONEJO");
            }
            else if(hare.getMiceCollected() >
            rabbit.getWormsCollected())
            {
                endGame("GANA LA LIEBRE");
            }
            else
            {
                endGame("EMPATE");
            }
        }
    }

    private void endGame(String message)
    {
        gameEnded = true;

        music.stop();

        Greenfoot.setWorld(new EndScreen(message));
    }

    public Timer getTimer()
{
    return timer;
}
    
    private int[] getValidPosition()
{
    int attempts = 0;

    while(attempts < 200)
    {
        int x =
        Greenfoot.getRandomNumber(800) + 100;

        int y =
        Greenfoot.getRandomNumber(500) + 100;

        boolean valid = true;

        for(int[] pos : usedPositions)
        {
            int dx = x - pos[0];
            int dy = y - pos[1];

            double distance =
            Math.sqrt(dx * dx + dy * dy);

            if(distance < 90)
            {
                valid = false;

                break;
            }
        }

        if(valid)
        {
            usedPositions.add(new int[]{x,y});

            return new int[]{x,y};
        }

        attempts++;
    }

    
    return new int[]{500,350};
    
    
}
}