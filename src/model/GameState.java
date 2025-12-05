package model;

import enums.Difficulty;
import enums.GameMode;

public class GameState {
    private GameMode gameMode;
    private Difficulty difficulty;
	private char currentPlayer;
	private boolean gameOver;
	private char winner;
	private int playerXScore;
	private int playerOScore;

    public GameState() {
        this.playerOScore = 0;
        this.playerXScore = 0;
        this.winner = ' ';
        this.gameOver = false;
        this.currentPlayer = 'X';
    }

	public GameMode getGameMode() {
		return gameMode;
	}

	public void setGameMode(GameMode gameMode) {
		this.gameMode = gameMode;
	}

	public Difficulty getDifficulty() {
		return difficulty;
	}

	public void setDifficulty(Difficulty difficulty) {
		this.difficulty = difficulty;
	}


    public int getBoardSize() {
        if (difficulty == null) {
            return 3;
        }
        return difficulty.getBoardSize();
    }

	public char getCurrentPlayer() {
		return currentPlayer;
	}

	public void switchPlayer() {
		currentPlayer = (currentPlayer == 'X') ? 'O' : 'X';
	}

	public boolean isGameOver() {
		return gameOver;
	}

	public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
	}

	public char getWinner() {
		return winner;
	}

	public void setWinner(char winner) {
		this.winner = winner;

        if (winner == 'X') {
            playerXScore++;
        } else if (winner == 'O') {
            playerOScore++;
        }
	}

	public int getPlayerXScore() {
		return playerXScore;
	}

	public int getPlayerOScore() {
		return playerOScore;
	}

	public void reset() {
        this.currentPlayer = 'X';
        this.gameOver = false;
        this.winner = ' ';
	}

	public void resetScore() {
		this.playerOScore = 0;
        this.playerXScore = 0;
	}
}
