package model;

import enums.Difficulty;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class AIPPlayer {
	private Difficulty difficulty;
	private char aiSymbol;
	private char playerSymbol;
	private Random random;
	
	public AIPPlayer(Difficulty difficulty, char aiSymbol) {
		this.difficulty = difficulty;
		this.aiSymbol = aiSymbol;
		this.playerSymbol = (aiSymbol == 'X') ? 'O' : 'X';
		this.random = new Random();
	}

	public int[] getBestMove(Board board) {
		switch (difficulty) {
			case EASY:
				return getRandomMove(board);
			case MEDIUM:
				return getMediumMove(board);
			case HARD:
				return getHardMove(board);
			default:
				return getRandomMove(board);
		}
	}

	private int[] getRandomMove(Board board) {
		List<int[]> emptyCells = new ArrayList<>();
		int size = board.getSize();

		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				if (board.isValidMove(row, col)) {
					emptyCells.add(new int[]{row, col});
				}
			}
		}

		if (emptyCells.isEmpty()) {
			return null;
		}
		
		return emptyCells.get(random.nextInt(emptyCells.size()));
	}

	private int[] getMediumMove(Board board) {
		int[] winningMove = findWinningMove(board, aiSymbol);
		if (winningMove != null) {
			return winningMove;
		}

		int[] blockingMove = findWinningMove(board, playerSymbol);
		if (blockingMove != null) {
			return blockingMove;
		}
		
		int[] blockingThreat = findThreateningMove(board, playerSymbol);
		if (blockingThreat != null) {
			return blockingThreat;
		}

		return getBestMoveWithMinimax(board, 4);
	}

	private int[] getHardMove(Board board) {
		return getBestMoveWithMinimax(board, Integer.MAX_VALUE);
	}

	private int[] getBestMoveWithMinimax(Board board, int maxDepth) {
		int bestScore = Integer.MIN_VALUE;
		int[] bestMove = null;
		int size = board.getSize();

		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				if (board.isValidMove(row, col)) {
					Board boardCopy = createBoardCopy(board);
					boardCopy.makeMove(row, col, aiSymbol);
					
					int score = minimax(boardCopy, 0, false, maxDepth);
					
					if (score > bestScore) {
						bestScore = score;
						bestMove = new int[]{row, col};
					}
				}
			}
		}
		
		return (bestMove != null) ? bestMove : getRandomMove(board);
	}

	private int minimax(Board board, int depth, boolean isMaximizing, int maxDepth) {
		char winner = board.checkWinner();

		if (winner == aiSymbol) {
			return 100 - depth;
		} else if (winner == playerSymbol) {
			return depth - 100;
		} else if (board.isFull()) {
			return 0;
		}

		if (depth >= maxDepth) {
			return evaluatePosition(board);
		}
		
		int size = board.getSize();
		
		if (isMaximizing) {
			int maxScore = Integer.MIN_VALUE;
			for (int row = 0; row < size; row++) {
				for (int col = 0; col < size; col++) {
					if (board.isValidMove(row, col)) {
						Board boardCopy = createBoardCopy(board);
						boardCopy.makeMove(row, col, aiSymbol);
						int score = minimax(boardCopy, depth + 1, false, maxDepth);
						maxScore = Math.max(maxScore, score);
					}
				}
			}
			return maxScore;
		} else {
			int minScore = Integer.MAX_VALUE;
			for (int row = 0; row < size; row++) {
				for (int col = 0; col < size; col++) {
					if (board.isValidMove(row, col)) {
						Board boardCopy = createBoardCopy(board);
						boardCopy.makeMove(row, col, playerSymbol);
						int score = minimax(boardCopy, depth + 1, true, maxDepth);
						minScore = Math.min(minScore, score);
					}
				}
			}
			return minScore;
		}
	}

	private int evaluatePosition(Board board) {
		char winner = board.checkWinner();

		if (winner == aiSymbol) {
			return 1000;
		} else if (winner == playerSymbol) {
			return -1000;
		}

		int aiThreats = countThreats(board, aiSymbol);
		int playerThreats = countThreats(board, playerSymbol);
		
		int aiPotential = countPotentialWinningLines(board, aiSymbol);
		int playerPotential = countPotentialWinningLines(board, playerSymbol);
		
		return (aiThreats * 50 + aiPotential * 10) - (playerThreats * 50 + playerPotential * 10);
	}
	
	private int countThreats(Board board, char symbol) {
		int count = 0;
		int size = board.getSize();
		int required = getRequiredInRow(size);
		
		for (int row = 0; row < size; row++) {
			for (int col = 0; col <= size - required; col++) {
				if (countConsecutive(board, row, col, 0, 1, symbol) == required - 1) {
					if (board.isValidMove(row, col) || board.isValidMove(row, col + required - 1)) {
						count++;
					}
				}
			}
		}
		
		for (int row = 0; row <= size - required; row++) {
			for (int col = 0; col < size; col++) {
				if (countConsecutive(board, row, col, 1, 0, symbol) == required - 1) {
					if (board.isValidMove(row, col) || board.isValidMove(row + required - 1, col)) {
						count++;
					}
				}
			}
		}
		
		for (int row = 0; row <= size - required; row++) {
			for (int col = 0; col <= size - required; col++) {
				if (countConsecutive(board, row, col, 1, 1, symbol) == required - 1) {
					if (board.isValidMove(row, col) || board.isValidMove(row + required - 1, col + required - 1)) {
						count++;
					}
				}
			}
		}
		
		for (int row = 0; row <= size - required; row++) {
			for (int col = required - 1; col < size; col++) {
				if (countConsecutive(board, row, col, 1, -1, symbol) == required - 1) {
					if (board.isValidMove(row, col) || board.isValidMove(row + required - 1, col - required + 1)) {
						count++;
					}
				}
			}
		}
		
		return count;
	}
	
	private int countConsecutive(Board board, int startRow, int startCol, int rowStep, int colStep, char symbol) {
		int count = 0;
		int size = board.getSize();
		int required = getRequiredInRow(size);
		
		for (int i = 0; i < required; i++) {
			int row = startRow + i * rowStep;
			int col = startCol + i * colStep;
			
			if (row < 0 || row >= size || col < 0 || col >= size) {
				break;
			}
			
			char cell = board.getCell(row, col);
			if (cell == symbol) {
				count++;
			} else if (cell != ' ') {
				return 0;
			}
		}
		
		return count;
	}
	
	private int getRequiredInRow(int size) {
		if (size == 3) {
			return 3;
		} else if (size == 5) {
			return 4;
		} else if (size == 7) {
			return 5;
		}
		return size;
	}
	
	private int[] findThreateningMove(Board board, char symbol) {
		int size = board.getSize();
		
		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				if (board.isValidMove(row, col)) {
					Board boardCopy = createBoardCopy(board);
					boardCopy.makeMove(row, col, symbol);
					
					if (countThreats(boardCopy, symbol) >= 2) {
						return new int[]{row, col};
					}
				}
			}
		}
		
		return null;
	}

	private int countPotentialWinningLines(Board board, char symbol) {
		int count = 0;
		int size = board.getSize();
		int required = getRequiredInRow(size);
		
		for (int row = 0; row < size; row++) {
			for (int col = 0; col <= size - required; col++) {
				int consecutive = countConsecutive(board, row, col, 0, 1, symbol);
				if (consecutive > 0) {
					count += consecutive;
				}
			}
		}
		
		for (int row = 0; row <= size - required; row++) {
			for (int col = 0; col < size; col++) {
				int consecutive = countConsecutive(board, row, col, 1, 0, symbol);
				if (consecutive > 0) {
					count += consecutive;
				}
			}
		}
		
		for (int row = 0; row <= size - required; row++) {
			for (int col = 0; col <= size - required; col++) {
				int consecutive = countConsecutive(board, row, col, 1, 1, symbol);
				if (consecutive > 0) {
					count += consecutive;
				}
			}
		}
		
		for (int row = 0; row <= size - required; row++) {
			for (int col = required - 1; col < size; col++) {
				int consecutive = countConsecutive(board, row, col, 1, -1, symbol);
				if (consecutive > 0) {
					count += consecutive;
				}
			}
		}
		
		return count;
	}

	private int[] findWinningMove(Board board, char symbol) {
		int size = board.getSize();

		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				if (board.isValidMove(row, col)) {
					Board boardCopy = createBoardCopy(board);
					boardCopy.makeMove(row, col, symbol);
					
					if (boardCopy.checkWinner() == symbol) {
						return new int[]{row, col};
					}
				}
			}
		}
		
		return null;
	}

	private Board createBoardCopy(Board original) {
		int size = original.getSize();
		Board copy = new Board(size);
		char[][] originalCells = original.getBoardCopy();

		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				if (originalCells[row][col] != ' ') {
					copy.makeMove(row, col, originalCells[row][col]);
				}
			}
		}
		
		return copy;
	}
}
