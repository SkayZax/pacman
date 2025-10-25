package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

import java.util.Random;

public class Ghost extends AbstractAnimated {


    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */


    private final GhostColor color;
    private double speed;
    private int steps = 0;
    private Random random = new Random();

    public  Ghost(PacmanGame game, double xPosition, double yPosition, Sprite sprite,GhostColor color,double speed) {
        super(game, xPosition, yPosition, sprite);
        this.color = color;
        this.speed = speed;    }



    public GhostColor getColor() {
        return color;
    }


    @Override
    public void onDestruction()
        {
        super.onDestruction();
    }


    @Override
    public boolean onStep(long delta) {
        steps++;

        
        if (steps >= 60) {
            steps = 0;

            if (random.nextBoolean()) {
                
                setVerticalSpeed(0);
                setHorizontalSpeed(random.nextBoolean() ? this.speed : -this.speed);
            } else {
                
                setHorizontalSpeed(0);
                setVerticalSpeed(random.nextBoolean() ? this.speed : -this.speed);
            }
        }
        
        return super.onStep(delta);
    }

    
    public double getSpeed() {
        return this.speed;
    }

    
    public void setSpeed(int speed) {
        this.speed = speed;

    }
    


}
