package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.animated.Pacman;
import fr.univartois.butinfo.r304.pacman.model.animated.Ghost;

/**
 * Représente une pac-gomme dans le jeu.
 */
public class PacGomme extends AbstractAnimated {

    public PacGomme(PacmanGame game, double x, double y, Sprite sprite) {
        super(game, x, y, sprite);
    }

    @Override
    public void onCollisionWithPacman(Pacman pacman) {
        // La pac-gomme est mangée
        setDestroyed(true);
        getSprite().destroy();

        // On informe le jeu qu'une pac-gomme a été consommée
        getGame().pacGumEaten(this);
    }

    @Override
    public void onCollisionWithGhost(Ghost ghost) {
        // Rien à faire
    }

    public PacmanGame getGame() {
        return game;
    }

    @Override
    public void onCollisionWithPacGomme(PacGomme pacGomme) {
        // Rien à faire
    }

    @Override
    public void onCollisionWith(IAnimated other) {

    }
}