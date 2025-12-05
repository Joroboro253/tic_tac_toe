package view;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.CardLayout;
import controller.GameController;
import enums.GameMode;
import enums.Difficulty;

public class MainFrame extends JFrame {
	private CardLayout cardLayout;
	private JPanel mainPanel;
	private StartScreen startScreen;
	private SettingPanel settingPanel;
	private GamePanel gamePanel;
	private GameController gameController;
	
	private static final String START_SCREEN = "START";
	private static final String SETTING_SCREEN = "SETTING";
	private static final String GAME_SCREEN = "GAME";
	
	public MainFrame() {
		configureFrame();
		initializeComponents();
		setupEventHandlers();
	}
	
	private void configureFrame() {
		setTitle("Крестики-Нолики");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setSize(600, 700);
		setLocationRelativeTo(null);
		setResizable(false);
	}
	
	private void initializeComponents() {
		createMainPanel();
		createScreens();
		createGameController();
		setupGamePanelCallbacks();
		addScreensToMainPanel();
		showInitialScreen();
	}
	
	private void createMainPanel() {
		cardLayout = new CardLayout();
		mainPanel = new JPanel(cardLayout);
		add(mainPanel);
	}
	
	private void createScreens() {
		startScreen = new StartScreen();
		settingPanel = new SettingPanel();
		gamePanel = new GamePanel(null);
	}
	
	private void createGameController() {
		gameController = new GameController(gamePanel);
		gamePanel.setController(gameController);
	}
	
	private void setupGamePanelCallbacks() {
		gamePanel.setOnBackCallback(() -> {
			cardLayout.show(mainPanel, START_SCREEN);
		});
	}
	
	private void addScreensToMainPanel() {
		mainPanel.add(startScreen, START_SCREEN);
		mainPanel.add(settingPanel, SETTING_SCREEN);
		mainPanel.add(gamePanel, GAME_SCREEN);
	}
	
	private void showInitialScreen() {
		cardLayout.show(mainPanel, START_SCREEN);
	}
	
	private void setupEventHandlers() {
		setupStartScreenHandlers();
		setupSettingPanelHandlers();
	}
	
	private void setupStartScreenHandlers() {
		startScreen.getStartButton().addActionListener(e -> {
			cardLayout.show(mainPanel, SETTING_SCREEN);
		});
		
		startScreen.getExitButton().addActionListener(e -> {
			System.exit(0);
		});
	}
	
	private void setupSettingPanelHandlers() {
		settingPanel.getBackButton().addActionListener(e -> {
			cardLayout.show(mainPanel, START_SCREEN);
		});
		
		settingPanel.getStartGameButton().addActionListener(e -> {
			GameMode gameMode = settingPanel.getSelectedGameMode();
			Difficulty difficulty = settingPanel.getSelectedDifficulty();
			startNewGame(gameMode, difficulty);
		});
	}
	
	private void startNewGame(GameMode gameMode, Difficulty difficulty) {
		gameController.startNewGame(gameMode, difficulty);
		cardLayout.show(mainPanel, GAME_SCREEN);
		mainPanel.revalidate();
		mainPanel.repaint();
	}
	
	public void showStartScreen() {
		cardLayout.show(mainPanel, START_SCREEN);
	}
	
	public void showSettingScreen() {
		cardLayout.show(mainPanel, SETTING_SCREEN);
	}
	
	public void showGameScreen() {
		cardLayout.show(mainPanel, GAME_SCREEN);
	}
	
}
