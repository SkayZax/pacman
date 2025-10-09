package fr.univartois.butinfo.r304.pacman.model.map;

import java.util.Random;

public class LabyrinthGenerator {

    public enum LabyrinthType {
        SIMPLE,
        COMPLEXE,
        SPIRALE,
        ALEATOIRE
    }

    private final int width;
    private final int height;

    public LabyrinthGenerator(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Génère un labyrinthe sous forme d'une matrice d'entiers.
     * 1 = mur
     * 0 = chemin
     */
    public int[][] generateLabyrinth(LabyrinthType type) {
        switch (type) {
            case SIMPLE:
                return generateSimple();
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

    private int[][] generateSimple() {
        int[][] grid = new int[height][width];
        // Murs autour
        for (int i = 0; i < height; i++) {
            grid[i][0] = 1;
            grid[i][width - 1] = 1;
        }
        for (int j = 0; j < width; j++) {
            grid[0][j] = 1;
            grid[height - 1][j] = 1;
        }
        return grid;
    }

    private int[][] generateComplex() {
        int[][] grid = new int[height][width];
        // Motif en damier
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if ((i + j) % 2 == 0) grid[i][j] = 1;
            }
        }
        return grid;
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
