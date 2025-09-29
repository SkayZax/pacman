package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;

public class Ghost implements IAnimated{

    int xPosition;
    int yPosition;
    Sprite sprite;
    PacmanGame game;
    double speedHorizontal;
    double speedVertical;
    boolean destroyed;

    public Ghost(PacmanGame game, int xPosition, int yPosition, Sprite sprite,double speedHorizontal,double speedVertical , boolean destroyed){
        this.game = game;
        this.xPosition = xPosition;
        this.yPosition = yPosition;
        this.sprite = sprite;
        this.destroyed = destroyed;

    }
    @Override
    public int getWidth() {
        return this.sprite.getWidth();
    }

    @Override
    public int getHeight() {
        return this.sprite.getHeight();
    }

    @Override
    public void setX(double xPosition) {
        this.xPosition = (int) xPosition;
    }

    @Override
    public int getX() {
        return xPosition;
    }

    @Override
    public DoubleProperty xProperty() {
        return null;
    }

    @Override
    public void setY(double yPosition) {
        this.yPosition = (int) yPosition;

    }

    @Override
    public int getY() {
        return this.yPosition;
    }

    @Override
    public DoubleProperty yProperty() {
        return null;
    }

    @Override
    public void setHorizontalSpeed(double speed) {
       this.speedHorizontal = speed;    }

    @Override
    public double getHorizontalSpeed() {
        return speedHorizontal;
    }

    @Override
    public void setVerticalSpeed(double speed) {
        this.speedVertical = speed;
    }

    @Override
    public double getVerticalSpeed() {
        return speedVertical;
    }

    @Override
    public void setSprite(Sprite sprite) {
        this.sprite = sprite;
    }

    @Override
    public Sprite getSprite() {
        return this.sprite;
    }

    @Override
    public ObjectProperty<Sprite> spriteProperty() {
        return null;
    }

    @Override
    public ObjectProperty<Image> imageProperty() {
        return null;
    }

    @Override
    public void setDestroyed(boolean destroyed) {
        this.destroyed = destroyed;
    }

    @Override
    public boolean isDestroyed() {
        return destroyed;
    }

    @Override
    public BooleanProperty destroyedProperty() {
        return null;
    }

    @Override
    public void onCreation() {

    }

    @Override
    public void onSpawn() {

    }

    @Override
    public boolean onStep(long timeDelta) {
        return false;
    }

    @Override
    public boolean isCollidingWith(IAnimated other) {
        return false;
    }

    @Override
    public void onCollisionWith(IAnimated other) {

    }

    @Override
    public void onDespawn() {

    }

    @Override
    public void onDestruction() {

    }

    @Override
    public IAnimated self() {
        return null;
    }
}
