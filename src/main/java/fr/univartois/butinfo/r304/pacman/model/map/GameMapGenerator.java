package fr.univartois.butinfo.r304.pacman.model.map;

public class GameMapGenerator {
    private final int width;
    private final int height;

    public GameMapGenerator(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public GameMap generateMap() {
        // Création de la carte
        GameMap carte = new GameMap(this.height, this.width);

        // Initialisation de la carte avec les cellules vides
        for (int i=0; i<this.height; i++) {
            for (int j=0; j<this.width; j++) {
                carte.setAt(i, j, new Cell(i, j));
            }
        }

        // Renvoie de la carte
        return carte;
    }
}
