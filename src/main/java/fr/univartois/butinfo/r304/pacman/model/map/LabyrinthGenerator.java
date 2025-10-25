package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

import java.util.Random;

public class LabyrinthGenerator {

    public enum LabyrinthType {
        SIMPLE,
        MOYEN,
        COMPLEXE,
        SPIRALE,
        ALEATOIRE
    }
    private final SpriteStore SPRITE_STORE = new SpriteStore();
    private final Sprite pathSprite = SPRITE_STORE.getSprite("path");
    private final Sprite wallSprite = SPRITE_STORE.getSprite("wall");
    private final Wall wall = new Wall(wallSprite);
    private final int width;
    private final int height;
    private final GameMap map;

    public LabyrinthGenerator(int width, int height,GameMap map) {
        this.width = width;
        this.height = height;
        this.map = map;
    }

    /**
     * Génère un labyrinthe sous forme d'une matrice d'entiers.
     * 1 = mur
     * 0 = chemin
     */
    public int[][] generateLabyrinth(LabyrinthType type) {
        switch (type) {
            case SIMPLE:
                generateSimple();
                return null;
            case MOYEN:
                generateMedium();
                return null;
            case COMPLEXE:
                return generateComplex();
            case SPIRALE:
                return generateSpiral();
            case ALEATOIRE:
                return generateRandom();
            default:
                throw new IllegalArgumentException("Type de labyrinthe inconnu");
        }
    }

    private int[][] generateComplex() {
        int h = map.getHeight();
        int w = map.getWidth();

        for (int i = 1; i < h - 1; i++) {
            for (int j = 1; j < w - 1; j++) {
                if ((i + j) % 2 == 0 && (i % 3 == 0 || j % 4 == 0)) {
                    map.setAt(i, j, new Cell(wall)); // murs plus denses
                } else if ((i * j) % 5 == 0) {
                    map.setAt(i, j, new Cell(wall));
                } else {
                    map.setAt(i, j, new Cell(pathSprite));
                }
            }
        }
        return null;
    }

    private void generateSimple() {
        int h = map.getHeight();
        int w = map.getWidth();

        for (int i = 1 ; i< h - 1 ; i+=3){
            for (int j = 1; j < w - 1; j+=3){
                if ((i + j) % 2 == 0) {
                    map.setAt(i, j, new Cell(wall)); // mur
                } else {
                    map.setAt(i, j, new Cell(pathSprite));
                }
            }
        }

    }

    private void generateMedium() {
        int h = map.getHeight();
        int w = map.getWidth();

        for (int i = 1; i < h - 1; i += 2) {
            for (int j = 1; j < w - 1; j += 2) {
                if ((i + j) % 3 == 0) {
                    map.setAt(i, j, new Cell(wall)); // mur un peu plus fréquent
                } else {
                    map.setAt(i, j, new Cell(pathSprite));
                }
            }
        }
    }

    private int[][] generateSpiral() {
        int[][] grid = new int[height][width];
        int top = 0, bottom = height - 1, left = 0, right = width - 1;
        while (top <= bottom && left <= right) {
            for (int j = left; j <= right; j++) grid[top][j] = 1;
            top++;
            for (int i = top; i <= bottom; i++) grid[i][right] = 1;
            right--;
            for (int j = right; j >= left; j--) grid[bottom][j] = 1;
            bottom--;
            for (int i = bottom; i >= top; i--) grid[i][left] = 1;
            left++;
        }
        return grid;
    }

    private int[][] generateRandom() {
        int[][] grid = new int[height][width];
        Random rand = new Random();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = rand.nextInt(2); // 0 ou 1
            }
        }
        return grid;
    }
}

