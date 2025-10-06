package fr.univartois.butinfo.r304.pacman.model.animated;

public enum GhostColor {

    RED("ghosts/red/1"),
    PINK("ghosts/pink/1"),
    BLUE("ghosts/blue/1"),
    ORANGE("ghosts/orange/1");
    private final String colorName;

    private GhostColor(String colorName) {
        this.colorName = colorName;
    }

    public String getColorName() {
        return colorName;
    }



}
