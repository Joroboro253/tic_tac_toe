package view;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.BoxLayout;
import javax.swing.Box;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.Component;

public class StartScreen extends JPanel {
	private JButton startButton;
	private JButton exitButton;
	private JLabel titleLabel;
	
	public StartScreen() {
		setLayout(new BorderLayout());
		initializeComponents();
		setupLayout();
	}
	
	private void initializeComponents() {
		titleLabel = new JLabel("Крестики-Нолики", JLabel.CENTER);
		titleLabel.setFont(new Font("Arial", Font.BOLD, 42));
		titleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		startButton = new JButton("Start Game");
		startButton.setFont(new Font("Arial", Font.BOLD, 20));
		startButton.setPreferredSize(new Dimension(250, 60));
		startButton.setMaximumSize(new Dimension(250, 60));
		startButton.setMinimumSize(new Dimension(250, 60));
		startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		
		exitButton = new JButton("Exit");
		exitButton.setFont(new Font("Arial", Font.PLAIN, 18));
		exitButton.setPreferredSize(new Dimension(250, 60));
		exitButton.setMaximumSize(new Dimension(250, 60));
		exitButton.setMinimumSize(new Dimension(250, 60));
		exitButton.setAlignmentX(Component.CENTER_ALIGNMENT);
	}
	
	private void setupLayout() {
		JPanel titlePanel = new JPanel();
		titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));
		titlePanel.add(Box.createVerticalGlue());
		titlePanel.add(titleLabel);
		titlePanel.add(Box.createVerticalGlue());
		add(titlePanel, BorderLayout.CENTER);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
		buttonPanel.add(Box.createVerticalStrut(20));
		buttonPanel.add(startButton);
		buttonPanel.add(Box.createVerticalStrut(15));
		buttonPanel.add(exitButton);
		buttonPanel.add(Box.createVerticalStrut(80));
		
		add(buttonPanel, BorderLayout.SOUTH);
	}
	
	public JButton getStartButton() {
		return startButton;
	}
	
	public JButton getExitButton() {
		return exitButton;
	}
}
