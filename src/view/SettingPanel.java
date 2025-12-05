package view;

import javax.swing.JPanel;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.ButtonGroup;
import javax.swing.JRadioButton;
import javax.swing.BoxLayout;
import javax.swing.Box;
import java.awt.BorderLayout;
import java.awt.Font;
import java.awt.Dimension;
import java.awt.Component;
import enums.GameMode;
import enums.Difficulty;

public class SettingPanel extends JPanel {
	private JRadioButton pvpButton;
	private JRadioButton pveButton;
	private JRadioButton easyButton;
	private JRadioButton mediumButton;
	private JRadioButton hardButton;
	private JButton backButton;
	private JButton startGameButton;
	private ButtonGroup gameModeGroup;
	private ButtonGroup difficultyGroup;
	
	public SettingPanel() {
		setLayout(new BorderLayout());
		initializeComponents();
		setupLayout();
	}
	
	private void initializeComponents() {
		gameModeGroup = new ButtonGroup();
		difficultyGroup = new ButtonGroup();
		
		pvpButton = new JRadioButton("1 vs 1 (Player vs Player)");
		pveButton = new JRadioButton("1 vs Bot (Player vs AI)");
		pvpButton.setFont(new Font("Arial", Font.PLAIN, 18));
		pveButton.setFont(new Font("Arial", Font.PLAIN, 18));
		
		gameModeGroup.add(pvpButton);
		gameModeGroup.add(pveButton);
		pvpButton.setSelected(true);
		
		easyButton = new JRadioButton("Easy (3x3)");
		mediumButton = new JRadioButton("Medium (5x5)");
		hardButton = new JRadioButton("Hard (7x7)");
		easyButton.setFont(new Font("Arial", Font.PLAIN, 18));
		mediumButton.setFont(new Font("Arial", Font.PLAIN, 18));
		hardButton.setFont(new Font("Arial", Font.PLAIN, 18));
		
		difficultyGroup.add(easyButton);
		difficultyGroup.add(mediumButton);
		difficultyGroup.add(hardButton);
		easyButton.setSelected(true);
		
		backButton = new JButton("Back");
		startGameButton = new JButton("Start Game");
		backButton.setFont(new Font("Arial", Font.PLAIN, 18));
		startGameButton.setFont(new Font("Arial", Font.BOLD, 20));
		backButton.setPreferredSize(new Dimension(180, 50));
		backButton.setMaximumSize(new Dimension(180, 50));
		backButton.setMinimumSize(new Dimension(180, 50));
		startGameButton.setPreferredSize(new Dimension(180, 50));
		startGameButton.setMaximumSize(new Dimension(180, 50));
		startGameButton.setMinimumSize(new Dimension(180, 50));
		backButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		startGameButton.setAlignmentX(Component.CENTER_ALIGNMENT);
	}
	
	private void setupLayout() {
		JPanel gameModePanel = new JPanel();
		gameModePanel.setLayout(new BoxLayout(gameModePanel, BoxLayout.Y_AXIS));
		JLabel modeLabel = new JLabel("Select Game Mode:");
		modeLabel.setFont(new Font("Arial", Font.BOLD, 22));
		modeLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		gameModePanel.add(modeLabel);
		gameModePanel.add(Box.createVerticalStrut(10));
		pvpButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		pveButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		gameModePanel.add(pvpButton);
		gameModePanel.add(Box.createVerticalStrut(8));
		gameModePanel.add(pveButton);
		
		JPanel difficultyPanel = new JPanel();
		difficultyPanel.setLayout(new BoxLayout(difficultyPanel, BoxLayout.Y_AXIS));
		JLabel difficultyLabel = new JLabel("Select Difficulty:");
		difficultyLabel.setFont(new Font("Arial", Font.BOLD, 22));
		difficultyLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
		difficultyPanel.add(difficultyLabel);
		difficultyPanel.add(Box.createVerticalStrut(10));
		easyButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		mediumButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		hardButton.setAlignmentX(Component.CENTER_ALIGNMENT);
		difficultyPanel.add(easyButton);
		difficultyPanel.add(Box.createVerticalStrut(8));
		difficultyPanel.add(mediumButton);
		difficultyPanel.add(Box.createVerticalStrut(8));
		difficultyPanel.add(hardButton);
		
		JPanel centerPanel = new JPanel();
		centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
		centerPanel.add(Box.createVerticalGlue());
		gameModePanel.setAlignmentX(Component.CENTER_ALIGNMENT);
		difficultyPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
		centerPanel.add(gameModePanel);
		centerPanel.add(Box.createVerticalStrut(30));
		centerPanel.add(difficultyPanel);
		centerPanel.add(Box.createVerticalGlue());
		
		add(centerPanel, BorderLayout.CENTER);
		
		JPanel buttonPanel = new JPanel();
		buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
		
		JPanel buttonsRow = new JPanel();
		buttonsRow.setLayout(new BoxLayout(buttonsRow, BoxLayout.X_AXIS));
		buttonsRow.add(Box.createHorizontalGlue());
		buttonsRow.add(backButton);
		buttonsRow.add(Box.createHorizontalStrut(20));
		buttonsRow.add(startGameButton);
		buttonsRow.add(Box.createHorizontalGlue());
		
		buttonPanel.add(buttonsRow);
		buttonPanel.add(Box.createVerticalStrut(50));
		
		add(buttonPanel, BorderLayout.SOUTH);
	}
	
	public GameMode getSelectedGameMode() {
		if (pvpButton.isSelected()) {
			return GameMode.PVP;
		} else if (pveButton.isSelected()) {
			return GameMode.PVE;
		}
		return GameMode.PVP;
	}
	
	public Difficulty getSelectedDifficulty() {
		if (easyButton.isSelected()) {
			return Difficulty.EASY;
		} else if (mediumButton.isSelected()) {
			return Difficulty.MEDIUM;
		} else if (hardButton.isSelected()) {
			return Difficulty.HARD;
		}
		return Difficulty.EASY;
	}
	
	public JButton getBackButton() {
		return backButton;
	}
	
	public JButton getStartGameButton() {
		return startGameButton;
	}
}
