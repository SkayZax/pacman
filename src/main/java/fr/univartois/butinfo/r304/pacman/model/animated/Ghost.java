package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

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


    private final ghostColor color;

    public  Ghost(PacmanGame game, double xPosition, double yPosition, Sprite sprite,ghostColor color) {
        super(game, xPosition, yPosition, sprite);
        this.color = color;
    }



    public ghostColor getColor() {
        return color;
    }


    @Override
    public void onDestruction()
        {
        super.onDestruction();
    }


    @Override
    public void onDespawn() {

    }














}
