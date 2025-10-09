package fr.univartois.butinfo.r304.pacman.model.map;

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

    public int[][] generateLabyrinth(LabyrinthType type) {
        switch (type) {
            case SIMPLE:
                return generateSimpleLabyrinth();
            case COMPLEXE:
                return generateComplexLabyrinth();
            case SPIRALE:
                return generateSpiralLabyrinth();
            case ALEATOIRE:
                return generateRandomLabyrinth();
            default:
                throw new IllegalArgumentException("Type de labyrinthe inconnu");
        }
    }

    private int[][] generateSimpleLabyrinth() {
        int[][] grid = new int[height][width];
        // Exemple : murs sur les bords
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

    private int[][] generateComplexLabyrinth() {
        int[][] grid = new int[height][width];
        // Exemple : motif en damier
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                if ((i + j) % 2 == 0) {
                    grid[i][j] = 1;
                }
            }
        }
        return grid;
    }

    private int[][] generateSpiralLabyrinth() {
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

    private int[][] generateRandomLabyrinth() {
        int[][] grid = new int[height][width];
        java.util.Random rand = new java.util.Random();
        for (int i = 0; i < height; i++) {
            for (int j = 0; j < width; j++) {
                grid[i][j] = rand.nextInt(2); // 0 ou 1
            }
        }
        return grid;
    }
}
