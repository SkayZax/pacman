package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.animated.Ghost;
import fr.univartois.butinfo.r304.pacman.model.animated.PacGomme;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

public class PacMan extends AbstractAnimated {

    private final IntegerProperty life;
    private final IntegerProperty score;

    public PacMan(PacmanGame game, double x, double y, Sprite sprite, int initialLife) {
        super(game, x, y, sprite);
        this.life = new SimpleIntegerProperty(initialLife);
        this.score = new SimpleIntegerProperty(0);
    }

    // Propriétés (pour le binding côté contrôleur)
    public IntegerProperty lifeProperty() {
        return life;
    }

    public IntegerProperty scoreProperty() {
        return score;
    }

    // Getters de valeurs courantes
    public int getLife() {
        return life.get();
    }

    public int getScore() {
        return score.get();
    }

    // Setters utilitaires
    public void setLife(int value) {
        life.set(value);
    }

    public void setScore(int value) {
        score.set(value);
    }

    public void addScore(int delta) {
        score.set(score.get() + delta);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // Logique de collision à compléter (fantômes, pac-gommes, etc.).
        if (other instanceof PacGomme ){
            //instanceof c'st pour en gros quand PacGomme verifié avec true et false
            addScore(10);
        }
        if (other instanceof Ghost){
            other.setDestroyed(true);
            setLife(getLife()-1);
            if (getLife() > 0) {
                setX(5*game.getSpriteStore().getSpriteSize());
                setY(7*game.getSpriteStore().getSpriteSize());
            }
        }
        if(getLife() == 0){
            game.playerIsDead();
        }

    }
}