package enums;

public enum GameMode {
    PVP("Player vs Player"),
    PVE("Player vs Bot");

    private final String displayName;

    GameMode(String displayName) {
        this.displayName = displayName;
    }

    public String getDisplayName() {return displayName;}
}
