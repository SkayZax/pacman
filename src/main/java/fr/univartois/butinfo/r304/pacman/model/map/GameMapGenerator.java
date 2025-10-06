package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class GameMapGenerator {
    private final int width;
    private final int height;
    private final SpriteStore SPRITE_STORE = new SpriteStore();
    private final Sprite wallSprite = SPRITE_STORE.getSprite("wall");
    private final Wall wall = new Wall(wallSprite);

    public GameMapGenerator(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public GameMap generateMap() {
        // Création de la carte
        GameMap carte = new GameMap(this.height, this.width);

        // Coté gauche
        for (int i=0; i<this.height; i++) {
            carte.setAt(i, 0, new Cell(wall));
        }

        // Coté gauche
        for (int i=0; i<this.height; i++) {
            carte.setAt(i, this.width-1, new Cell(wall));
        }

        // Renvoie de la carte
        return carte;
    }
}
