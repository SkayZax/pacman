package fr.univartois.butinfo.r304.pacman.model.map;

public class GameMapGenerator {
    private final int width;
    private final int height;

    public GameMapGenerator(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public GameMap generateMap() {
        return new GameMap(this.height, this.width);
    }
}
