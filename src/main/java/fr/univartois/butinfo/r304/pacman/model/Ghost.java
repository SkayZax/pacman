package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

import java.util.Random;

public class Ghost extends AbstractAnimated {

    public enum ghostColor{
        RED("red"),
        PINK("pink"),
        BLUE("BLUE");
        private final String colorName;

        private ghostColor(String colorName) {
            this.colorName = colorName;
        }

        public String getColorName() {
            return colorName;
        }


    }

    /**
     * Crée une nouvelle instance de AbstractAnimated.
     *
     * @param game      Le jeu dans lequel l'objet animé évolue.
     * @param xPosition La position en x initiale de l'objet animé.
     * @param yPosition La position en y initiale de l'objet animé.
     * @param sprite    L'instance de {@link Sprite} représentant l'objet animé.
     */


    protected Ghost(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);

    }


    @Override
    public void onDestruction()
        {
        super.onDestruction();
    }


    @Override
    public void onDespawn() {

    }



    
    @Override
    public boolean onStep(long delta)
        {
            Random random = new Random();
            random.nextInt(4);
            switch (random.nextInt(4)) {
                case 0:
                    this.setX(this.getX() - 1);

                case 1:
                    this.setX(this.getX() + 1);

                case 2:
                    this.setY(this.getY() - 1);

                case 3:
                    this.setY(this.getY() + 1);

            }
            return true;

        }



    @Override
    public void onCollisionWith(IAnimated other) {

    }


}
