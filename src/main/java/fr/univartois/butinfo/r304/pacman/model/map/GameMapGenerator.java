package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class GameMapGenerator {
    private final int width;
    private final int height;
    private final SpriteStore spriteStore = new SpriteStore();
    private final Sprite wallSprite = spriteStore.getSprite("wall");
    private final Wall wall = new Wall(wallSprite);

    public GameMapGenerator(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public GameMap generateMap() {
        // Création de la carte
        GameMap carte = new GameMap(this.height, this.width);

        // Initialisation de la carte avec les cellules vides
        //for (int i=0; i<this.height; i++) {
        //    for (int j=0; j<this.width; j++) {
        //        carte.setAt(i, j, new Cell(i, j));
        //    }
        //}

        // Coté gauche
        for (int i=0; i<this.height; i++) {
            carte.setAt(i, 0, new Cell(wall));
        }

        // Coté droit
        for (int i=0; i<this.width; i++) {
            carte.setAt(i, width-1, new Cell(wall));
        }

        // Renvoie de la carte
        return carte;
    }
}
