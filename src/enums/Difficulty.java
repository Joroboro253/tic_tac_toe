package enums;

public enum Difficulty {
    EASY("Easy", 3),
    MEDIUM("Medium", 5),
    HARD("Hard", 7);

    private final String displayName;
    private final int boardSize;

    Difficulty(String displayName, int boardSize) {
        this.displayName = displayName;
        this.boardSize = boardSize;
    }

    public String getDisplayName() {
        return displayName;
    }

    public int getBoardSize() {
        return boardSize;
    }
}
