package enums;

public enum Player {
    X('X'),
    O('O');

    private final char symbol;

    Player(char symbol) {
        this.symbol = symbol;
    }

    public char getSymbol() {
        return symbol;
    }

    public Player getOpponent() {
        return this == X ? O : X;
    }
}
