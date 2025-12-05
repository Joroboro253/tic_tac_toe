package controller;

import model.Board;
import model.GameState;
import model.AIPPlayer;
import view.GamePanel;
import enums.GameMode;
import enums.Difficulty;
import javax.swing.SwingUtilities;

public class GameController {
	private Board board;
	private GameState gameState;
	private AIPPlayer aiPlayer;
	private GamePanel gamePanel;

	public GameController(GamePanel gamePanel) {
		this.gamePanel = gamePanel;
		this.gameState = new GameState();
		this.board = null;
		this.aiPlayer = null;
	}

	public void startNewGame(GameMode gameMode, Difficulty difficulty) {
		System.out.println("=== GameController.startNewGame ===");
		System.out.println("GameMode: " + gameMode);
		System.out.println("Difficulty: " + difficulty);
		gameState.setGameMode(gameMode);
		gameState.setDifficulty(difficulty);

		int boardSize = gameState.getBoardSize();
		System.out.println("Board size: " + boardSize);
		board = new Board(boardSize);
		board.clear();

		if (gameMode == GameMode.PVE) {
			aiPlayer = new AIPPlayer(difficulty, 'O');
		} else {
			aiPlayer = null;
		}

		gameState.reset();

		if (gamePanel != null) {
			System.out.println("GamePanel is not null, calling initializeBoard");
			gamePanel.initializeBoard(boardSize);
			gamePanel.updateCurrentPlayer(gameState.getCurrentPlayer());
			gamePanel.updateScore(gameState.getPlayerXScore(), gameState.getPlayerOScore());
		} else {
			System.out.println("ERROR: GamePanel is NULL!");
		}
	}

	public void makePlayerMove(int row, int col) {
		if (gameState.isGameOver() || board == null) {
			return;
		}

		if (!board.isValidMove(row, col)) {
			return;
		}
		char currentPlayer = gameState.getCurrentPlayer();
		if (!board.makeMove(row, col, currentPlayer)) {
			return;
		}

		if (gamePanel != null) {
			gamePanel.updateBoard(board);
		}

		checkGameEnd();

		if (gameState.isGameOver()) {
			showGameResult();
			return;
		}

		if (gameState.getGameMode() == GameMode.PVE && aiPlayer != null) {
			gameState.switchPlayer();
			if (gamePanel != null) {
				gamePanel.updateCurrentPlayer(gameState.getCurrentPlayer());
			}

			try {
				Thread.sleep(300);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
			
			makeAIMove();
		} else {
			gameState.switchPlayer();
			if (gamePanel != null) {
				gamePanel.updateCurrentPlayer(gameState.getCurrentPlayer());
			}
		}
	}

	private void makeAIMove() {
		if (gameState.isGameOver() || board == null || aiPlayer == null) {
			return;
		}

		int[] bestMove = aiPlayer.getBestMove(board);
		
		if (bestMove == null || bestMove.length < 2) {
			return;
		}
		
		int row = bestMove[0];
		int col = bestMove[1];
		
		char aiSymbol = 'O';
		if (board.makeMove(row, col, aiSymbol)) {
			if (gamePanel != null) {
				gamePanel.updateBoard(board);
			}
			
			checkGameEnd();
			
			if (gameState.isGameOver()) {
				showGameResult();
			} else {
				gameState.switchPlayer();
				if (gamePanel != null) {
					gamePanel.updateCurrentPlayer(gameState.getCurrentPlayer());
				}
			}
		}
	}
	
	private void checkGameEnd() {
		if (board == null) {
			return;
		}
		
		char winner = board.checkWinner();
		
		if (winner != ' ') {
			gameState.setWinner(winner);
			gameState.setGameOver(true);
			
			if (gamePanel != null) {
				gamePanel.updateScore(gameState.getPlayerXScore(), gameState.getPlayerOScore());
			}
		} else if (board.isFull()) {
			gameState.setGameOver(true);
		}
	}
	
	private void showGameResult() {
		if (gamePanel == null) {
			return;
		}
		
		char winner = gameState.getWinner();
		if (winner != ' ') {
			gamePanel.showWinner(winner);
		} else {
			gamePanel.showDraw();
		}
	}
	
	public Board getBoard() {
		return board;
	}
	
	public GameState getGameState() {
		return gameState;
	}
	
	public void resetScore() {
		gameState.resetScore();
		if (gamePanel != null) {
			gamePanel.updateScore(gameState.getPlayerXScore(), gameState.getPlayerOScore());
		}
	}
	
	public void resetCurrentGame() {
		if (board == null) {
			return;
		}
		
		board.clear();
		gameState.reset();
		
		if (gamePanel != null) {
			gamePanel.clearBoard();
			gamePanel.updateCurrentPlayer(gameState.getCurrentPlayer());
		}
	}
	
	public void restartGame() {
		System.out.println("=== restartGame called ===");
		if (board == null) {
			System.out.println("ERROR: board is null!");
			return;
		}
		
		System.out.println("Clearing board...");
		board.clear();
		System.out.println("Resetting game state...");
		gameState.reset();
		
		if (gamePanel != null) {
			SwingUtilities.invokeLater(() -> {
				System.out.println("=== In EDT: clearing board ===");
				gamePanel.clearBoard();
				gamePanel.updateCurrentPlayer(gameState.getCurrentPlayer());
				gamePanel.updateBoard(board);
				
				gamePanel.revalidate();
				gamePanel.repaint();
				
				if (gamePanel.getParent() != null) {
					gamePanel.getParent().revalidate();
					gamePanel.getParent().repaint();
				}
				
				System.out.println("Board cleared and updated in EDT");
			});
		} else {
			System.out.println("ERROR: gamePanel is null!");
		}
		System.out.println("restartGame completed");
	}
}
