package view;

import javax.swing.JButton;
import javax.swing.ImageIcon;
import java.awt.Font;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Dimension;

public class CellButton extends JButton {
	private int row;
	private int col;
	private char symbol;
	
	public CellButton(int row, int col) {
		this.row = row;
		this.col = col;
		this.symbol = ' ';
		
		setFont(new Font("Arial", Font.BOLD, 48));
		setFocusPainted(false);
		setText(" ");
		setEnabled(true);
		setBackground(Color.WHITE);
		setBorderPainted(true);
		setContentAreaFilled(true);
		setOpaque(true);
		setBorder(javax.swing.BorderFactory.createLineBorder(new Color(200, 200, 200), 1));
		setMinimumSize(new Dimension(50, 50));
		setPreferredSize(new Dimension(100, 100));
	}
	
	public void setSymbol(char symbol) {
		this.symbol = symbol;
		
		if (symbol == ' ') {
			clear();
			return;
		}
		
		int iconSize = Math.min(getWidth(), getHeight()) - 20;
		if (iconSize <= 0) {
			iconSize = 80;
		}
		
		ImageIcon icon = null;
		if (symbol == 'X') {
			icon = IconLoader.getXIcon(iconSize);
			if (icon == null) {
				setText("X");
				setForeground(java.awt.Color.RED);
			} else {
				setIcon(icon);
				setText("");
			}
		} else if (symbol == 'O') {
			icon = IconLoader.getOIcon(iconSize);
			if (icon == null) {
				setText("O");
				setForeground(java.awt.Color.BLUE);
			} else {
				setIcon(icon);
				setText("");
			}
		} else {
			setIcon(null);
			setText(" ");
		}
		
		setEnabled(false);
	}
	
	public char getSymbol() {
		return symbol;
	}
	
	public boolean isEmpty() {
		return symbol == ' ';
	}
	
	public void clear() {
		char oldSymbol = this.symbol;
		this.symbol = ' ';
		
		setIcon(null);
		setText(" ");
		setForeground(java.awt.Color.BLACK);
		setEnabled(true);
		
		revalidate();
		repaint();
		
		System.out.println("CellButton.clear() called - [" + row + "," + col + "] from '" + oldSymbol + "' to ' '");
	}
	
	public int getRow() {
		return row;
	}
	
	public int getCol() {
		return col;
	}
	
	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		
		if (getModel().isPressed() && isEnabled()) {
			Graphics2D g2d = (Graphics2D) g;
			g2d.setColor(new Color(220, 220, 220));
			g2d.fillRect(0, 0, getWidth(), getHeight());
		}
	}
	
}
