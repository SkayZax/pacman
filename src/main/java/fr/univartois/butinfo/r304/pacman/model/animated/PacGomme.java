package fr.univartois.butinfo.r304.pacman.model.animated;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacMan;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * Représente une pac-gomme dans le jeu.
 */
public class PacGomme extends AbstractAnimated {

    public PacGomme(PacmanGame game, double x, double y, Sprite sprite) {
        super(game, x, y, sprite);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // Logique de collision à compléter (fantômes, pac-gommes, etc.).
        if (other instanceof PacMan){
            this.setDestroyed(true);
        }
    }
}