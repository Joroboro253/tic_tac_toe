package model;

public class Board {
	private int size;
	private char[][] cells;

	public Board(int size) {
		this.size = size;
        this.cells = new char[size][size];
	}

	public int getSize() {
        return size;
	}

	public char getCell(int row, int col) {
        if (row > size || col > size ||  row < 0 || col < 0) {
            throw new IllegalArgumentException();
        }
		return cells[row][col];
	}

	public boolean makeMove(int row, int col, char symbol) {
        if (!isValidMove(row, col)) {
            return false;
        }
        cells[row][col] = symbol;
        return true;
	}

	public boolean isValidMove(int row, int col) {
        if (row < 0 || row >= size || col < 0 || col >= size) {
            return false;
        }
        return cells[row][col] == ' ';
	}

	public char checkWinner() {
		int requiredInRow = getRequiredInRow();
		
		for (int row = 0; row < size; row++) {
			for (int col = 0; col <= size - requiredInRow; col++) {
				char winner = checkConsecutive(row, col, 0, 1, requiredInRow);
				if (winner != ' ') {
					return winner;
				}
			}
		}
		
		for (int row = 0; row <= size - requiredInRow; row++) {
			for (int col = 0; col < size; col++) {
				char winner = checkConsecutive(row, col, 1, 0, requiredInRow);
				if (winner != ' ') {
					return winner;
				}
			}
		}
		
		for (int row = 0; row <= size - requiredInRow; row++) {
			for (int col = 0; col <= size - requiredInRow; col++) {
				char winner = checkConsecutive(row, col, 1, 1, requiredInRow);
				if (winner != ' ') {
					return winner;
				}
			}
		}
		
		for (int row = 0; row <= size - requiredInRow; row++) {
			for (int col = requiredInRow - 1; col < size; col++) {
				char winner = checkConsecutive(row, col, 1, -1, requiredInRow);
				if (winner != ' ') {
					return winner;
				}
			}
		}
		
		return ' ';
	}
	
	private int getRequiredInRow() {
		if (size == 3) {
			return 3;
		} else if (size == 5) {
			return 4;
		} else if (size == 7) {
			return 5;
		}
		return size;
	}
	
	private char checkConsecutive(int startRow, int startCol, int rowStep, int colStep, int required) {
		char first = cells[startRow][startCol];
		if (first == ' ') {
			return ' ';
		}
		
		for (int i = 1; i < required; i++) {
			int row = startRow + i * rowStep;
			int col = startCol + i * colStep;
			
			if (cells[row][col] != first) {
				return ' ';
			}
		}
		
		return first;
	}

	public boolean isFull() {
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (cells[i][j] == ' ') {
                    return false;
            }
            }

        }
		return true;
	}
	
	public void clear() {
        for(int row = 0; row < size; row++) {
            for(int col = 0; col < size; col++) {
                cells[row][col] = ' ';
            }
        }
	}

	public char[][] getBoardCopy() {
        char[][] copy = new char[size][size];
        for(int row = 0; row < size; row++) {
            for(int col = 0; col < size; col++) {
                copy[row][col] = cells[row][col];
            }
        }
		return copy;
	}
}
