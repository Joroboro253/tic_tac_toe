package view;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.BasicStroke;
import java.awt.Dimension;
import controller.GameController;
import model.Board;

public class GamePanel extends JPanel {
	private GameController controller;
	private CellButton[][] buttons;
	private int boardSize;
	private JLabel statusLabel;
	private JLabel scoreLabel;
	private JButton backButton;
	private JButton restartButton;
	private BoardPanel currentBoardPanel;
	private Runnable onBackCallback;
	
	public GamePanel(GameController controller) {
		System.out.println("=== GamePanel constructor ===");
		System.out.println("Controller parameter is null: " + (controller == null));
		this.controller = controller;
		this.buttons = null;
		this.currentBoardPanel = null;
		setLayout(new BorderLayout());
		setOpaque(true);
		setBackground(Color.WHITE);
		
		JPanel statusPanel = new JPanel(new BorderLayout());
		statusPanel.setOpaque(true);
		statusPanel.setBackground(Color.WHITE);
		statusPanel.setPreferredSize(new java.awt.Dimension(600, 80));
		
		statusLabel = new JLabel("Current Player: X", JLabel.CENTER);
		statusLabel.setFont(new Font("Arial", Font.BOLD, 18));
		statusLabel.setOpaque(true);
		statusLabel.setBackground(Color.WHITE);
		
		scoreLabel = new JLabel("Score - X: 0 | O: 0", JLabel.CENTER);
		scoreLabel.setFont(new Font("Arial", Font.PLAIN, 14));
		scoreLabel.setOpaque(true);
		scoreLabel.setBackground(Color.WHITE);
		
		statusPanel.add(statusLabel, BorderLayout.CENTER);
		statusPanel.add(scoreLabel, BorderLayout.SOUTH);
		
		backButton = new JButton("Back to Menu");
		backButton.setFont(new Font("Arial", Font.PLAIN, 16));
		backButton.setPreferredSize(new Dimension(150, 40));
		backButton.setMaximumSize(new Dimension(150, 40));
		backButton.setMinimumSize(new Dimension(150, 40));
		backButton.addActionListener(e -> {
			if (onBackCallback != null) {
				onBackCallback.run();
			}
		});
		
		restartButton = new JButton("Restart");
		restartButton.setFont(new Font("Arial", Font.PLAIN, 16));
		restartButton.setPreferredSize(new Dimension(150, 40));
		restartButton.setMaximumSize(new Dimension(150, 40));
		restartButton.setMinimumSize(new Dimension(150, 40));
		restartButton.addActionListener(e -> {
			System.out.println("=== Restart button clicked ===");
			System.out.println("this.controller is null: " + (this.controller == null));
			System.out.println("Event source: " + e.getSource().getClass().getSimpleName());
			if (this.controller != null) {
				System.out.println("Calling controller.restartGame()...");
				this.controller.restartGame();
			} else {
				System.out.println("ERROR: Controller is null! Cannot restart game.");
			}
		});
		System.out.println("Restart button created and listener added");
		
		JPanel bottomPanel = new JPanel();
		bottomPanel.setLayout(new java.awt.FlowLayout(java.awt.FlowLayout.CENTER, 10, 10));
		bottomPanel.setOpaque(true);
		bottomPanel.setBackground(Color.WHITE);
		bottomPanel.add(restartButton);
		bottomPanel.add(backButton);
		
		System.out.println("Restart button added to bottomPanel");
		System.out.println("Restart button enabled: " + restartButton.isEnabled());
		System.out.println("Restart button visible: " + restartButton.isVisible());
		
		add(statusPanel, BorderLayout.NORTH);
		add(bottomPanel, BorderLayout.SOUTH);
		
		System.out.println("GamePanel initialization completed");
	}
	
	public void setController(GameController controller) {
		System.out.println("=== GamePanel.setController called ===");
		System.out.println("Controller is null: " + (controller == null));
		this.controller = controller;
		System.out.println("Controller set. this.controller is null: " + (this.controller == null));
	}
	
	public void setOnBackCallback(Runnable callback) {
		this.onBackCallback = callback;
	}
	
	public JButton getBackButton() {
		return backButton;
	}
	
	public void initializeBoard(int size) {
		System.out.println("=== initializeBoard called with size: " + size + " ===");
		this.boardSize = size;
		
		if (currentBoardPanel != null) {
			System.out.println("Removing old board panel");
			remove(currentBoardPanel);
		}
		
		BoardPanel boardPanel = new BoardPanel(size);
		boardPanel.setLayout(new GridLayout(size, size, 0, 0));
		boardPanel.setBackground(new Color(240, 240, 240));
		boardPanel.setPreferredSize(new java.awt.Dimension(550, 550));
		boardPanel.setMinimumSize(new java.awt.Dimension(300, 300));
		boardPanel.setOpaque(true);
		buttons = new CellButton[size][size];
		
		System.out.println("Creating " + (size * size) + " buttons");
		for (int row = 0; row < size; row++) {
			for (int col = 0; col < size; col++) {
				CellButton button = new CellButton(row, col);
				buttons[row][col] = button;
				
				final int finalRow = row;
				final int finalCol = col;
				button.addActionListener(e -> handleCellClick(finalRow, finalCol));
				
				boardPanel.add(button);
			}
		}
		
		currentBoardPanel = boardPanel;
		System.out.println("Adding boardPanel to CENTER. Parent: " + (getParent() != null ? getParent().getClass().getSimpleName() : "null"));
		add(boardPanel, BorderLayout.CENTER);
		System.out.println("Component count after add: " + getComponentCount());
		System.out.println("BoardPanel visible: " + boardPanel.isVisible());
		System.out.println("BoardPanel size: " + boardPanel.getSize());
		
		revalidate();
		repaint();
		
		SwingUtilities.invokeLater(() -> {
			System.out.println("=== In EDT: Revalidating ===");
			System.out.println("Component count: " + getComponentCount());
			System.out.println("BoardPanel size in EDT: " + boardPanel.getSize());
			revalidate();
			repaint();
			if (getParent() != null) {
				getParent().revalidate();
				getParent().repaint();
			}
		});
	}
	
	public void updateBoard(Board board) {
		System.out.println("=== updateBoard called ===");
		if (buttons == null || board == null) {
			System.out.println("ERROR: buttons=" + (buttons == null) + ", board=" + (board == null));
			return;
		}
		
		int updatedCount = 0;
		for (int row = 0; row < boardSize; row++) {
			for (int col = 0; col < boardSize; col++) {
				char cellValue = board.getCell(row, col);
				CellButton button = buttons[row][col];
				char buttonSymbol = button.getSymbol();
				
				if (cellValue == ' ') {
					if (buttonSymbol != ' ') {
						System.out.println("Updating [" + row + "," + col + "] from '" + buttonSymbol + "' to ' '");
						button.clear();
						updatedCount++;
					}
				} else {
					if (buttonSymbol != cellValue) {
						System.out.println("Updating [" + row + "," + col + "] from '" + buttonSymbol + "' to '" + cellValue + "'");
						button.setSymbol(cellValue);
						updatedCount++;
					}
				}
			}
		}
		System.out.println("Total buttons updated: " + updatedCount);
		System.out.println("updateBoard completed");
	}
	
	private void handleCellClick(int row, int col) {
		if (controller != null && buttons[row][col].isEmpty()) {
			controller.makePlayerMove(row, col);
		}
	}
	
	public void showWinner(char winner) {
		setButtonsEnabled(false);
		
		String message = "Player " + winner + " wins!";
		JOptionPane.showMessageDialog(this, message, "Game Over", JOptionPane.INFORMATION_MESSAGE);
		
		if (controller != null) {
			controller.resetCurrentGame();
		}
	}
	
	public void showDraw() {
		setButtonsEnabled(false);
		
		JOptionPane.showMessageDialog(this, "It's a draw!", "Game Over", JOptionPane.INFORMATION_MESSAGE);
		
		if (controller != null) {
			controller.resetCurrentGame();
		}
	}
	
	public void updateCurrentPlayer(char currentPlayer) {
		if (statusLabel != null) {
			statusLabel.setText("Current Player: " + currentPlayer);
		}
	}
	
	public void updateScore(int playerXScore, int playerOScore) {
		if (scoreLabel != null) {
			scoreLabel.setText("Score - X: " + playerXScore + " | O: " + playerOScore);
		}
	}
	
	public void clearBoard() {
		System.out.println("=== clearBoard called ===");
		System.out.println("buttons is null: " + (buttons == null));
		System.out.println("boardSize: " + boardSize);
		
		if (buttons != null && boardSize > 0) {
			int clearedCount = 0;
			for (int row = 0; row < boardSize; row++) {
				for (int col = 0; col < boardSize; col++) {
					CellButton button = buttons[row][col];
					if (button != null) {
						char symbolBefore = button.getSymbol();
						button.clear();
						char symbolAfter = button.getSymbol();
						button.setEnabled(true);
						
						button.revalidate();
						button.repaint();
						
						if (symbolBefore != ' ') {
							clearedCount++;
							System.out.println("Cleared button [" + row + "," + col + "] from '" + symbolBefore + "' to '" + symbolAfter + "'");
						}
					}
				}
			}
			System.out.println("Total buttons cleared: " + clearedCount);
		}
		
		if (currentBoardPanel != null) {
			currentBoardPanel.revalidate();
			currentBoardPanel.repaint();
		}
		
		revalidate();
		repaint();
		
		if (getParent() != null) {
			getParent().revalidate();
			getParent().repaint();
		}
		
		System.out.println("clearBoard completed");
	}
	
	private void setButtonsEnabled(boolean enabled) {
		if (buttons != null) {
			for (int row = 0; row < boardSize; row++) {
				for (int col = 0; col < boardSize; col++) {
					buttons[row][col].setEnabled(enabled && buttons[row][col].isEmpty());
				}
			}
		}
	}
	
	private static class BoardPanel extends JPanel {
		private int boardSize;
		
		public BoardPanel(int boardSize) {
			this.boardSize = boardSize;
			setOpaque(true);
			setBackground(new Color(240, 240, 240));
			setVisible(true);
		}
		
		@Override
		protected void paintComponent(Graphics g) {
			super.paintComponent(g);
			
			int width = getWidth();
			int height = getHeight();
			
			if (width <= 0 || height <= 0) {
				return;
			}
			
			Graphics2D g2d = (Graphics2D) g.create();
			g2d.setStroke(new BasicStroke(3.0f));
			g2d.setColor(new Color(100, 100, 100));
			
			for (int i = 1; i < boardSize; i++) {
				int x = (width * i) / boardSize;
				int y = (height * i) / boardSize;
				
				g2d.drawLine(x, 0, x, height);
				g2d.drawLine(0, y, width, y);
			}
			
			g2d.dispose();
		}
	}
}
