package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;

public class GameMapGenerator {
    private final int width;
    private final int height;
    private final SpriteStore SPRITE_STORE = new SpriteStore();
    private final Sprite wallSprite = SPRITE_STORE.getSprite("wall");
    private final Wall wall = new Wall(wallSprite);
    private final Sprite pathSprite = SPRITE_STORE.getSprite("path");

    //  Lien avec labyrinthGneenrator ajouté


    public GameMapGenerator(int width, int height) {
        this.width = width;
        this.height = height;
         // lien créé ici
    }

    public GameMap generateMap() {
        // Création de la carte
        GameMap carte = new GameMap(this.height, this.width);
        LabyrinthGenerator labyrinthGenerator = new LabyrinthGenerator(this.height,this.width,carte);


        //  Application du labyrinthe sur la carte

        // Génération des contours 'wall'
        for (int i=0; i<this.width; i++) {
            carte.setAt(0, i, new Cell(wall));
        }
        for (int i=0; i<this.width; i++) {
            carte.setAt(this.height-1, i, new Cell(wall));
        }
        for (int i=0; i<this.height; i++) {
            carte.setAt(i, 0, new Cell(wall));
        }
        for (int i=0; i<this.height; i++) {
            carte.setAt(i, width-1, new Cell(wall));
        }

        // Génération de l'intérieur 'path'
        for (int i=1; i<this.height-1; i++) {
            for (int j=1; j<this.width-1; j++) {
                carte.setAt(i, j, new Cell(pathSprite));
            }
        }

        labyrinthGenerator.generateLabyrinth(LabyrinthGenerator.LabyrinthType.SIMPLE);

        // Renvoie de la carte
        return carte;
    }
}
