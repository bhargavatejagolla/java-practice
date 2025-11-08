import javax.swing.*;
import javax.swing.Timer;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import java.util.List;

public class ProfessionalMemoryGame extends JFrame {
    private static final int WIDTH = 1200;
    private static final int HEIGHT = 900;

    private GamePanel gamePanel;
    private ControlPanel controlPanel;
    private Level currentLevel = Level.EASY;
    private int score = 0;
    private int moves = 0;
    private Timer gameTimer;
    private int timeElapsed = 0;
    private int matchesFound = 0;

    public ProfessionalMemoryGame() {
        initializeGame();
        setupUI();
    }

    private void initializeGame() {
        setTitle("🎮 Professional Memory Game - Ultimate Match Challenge!");
        setSize(WIDTH, HEIGHT);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(true);

        // Set professional look and feel
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void setupUI() {
        setLayout(new BorderLayout());

        // Create header with gradient
        JPanel headerPanel = createHeaderPanel();
        add(headerPanel, BorderLayout.NORTH);

        // Create game panel
        gamePanel = new GamePanel();
        add(gamePanel, BorderLayout.CENTER);

        // Create control panel
        controlPanel = new ControlPanel();
        add(controlPanel, BorderLayout.SOUTH);

        startNewGame();
    }

    private JPanel createHeaderPanel() {
        JPanel headerPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2d = (Graphics2D) g;
                GradientPaint gradient = new GradientPaint(
                        0, 0, new Color(70, 130, 180),
                        getWidth(), 0, new Color(25, 25, 112));
                g2d.setPaint(gradient);
                g2d.fillRect(0, 0, getWidth(), getHeight());
            }
        };

        headerPanel.setLayout(new BorderLayout());
        headerPanel.setPreferredSize(new Dimension(WIDTH, 80));

        JLabel titleLabel = new JLabel("🎮 MEMORY MATCH MASTER", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));

        headerPanel.add(titleLabel, BorderLayout.CENTER);

        return headerPanel;
    }

    private void startNewGame() {
        score = 0;
        moves = 0;
        timeElapsed = 0;
        matchesFound = 0;
        updateStats();
        gamePanel.initializeCards();
        startTimer();
    }

    private void startTimer() {
        if (gameTimer != null) {
            gameTimer.stop();
        }
        gameTimer = new Timer(1000, e -> {
            timeElapsed++;
            controlPanel.updateTime(timeElapsed);
        });
        gameTimer.start();
    }

    private void updateStats() {
        controlPanel.updateStats(score, moves, matchesFound, currentLevel.getPairs());
    }

    private class GamePanel extends JPanel {
        private List<MemoryCard> cards;
        private MemoryCard firstCard = null;
        private MemoryCard secondCard = null;
        private boolean canFlip = true;

        public GamePanel() {
            setBackground(new Color(245, 245, 255));
            setBorder(BorderFactory.createEmptyBorder(25, 25, 25, 25));
        }

        public void initializeCards() {
            removeAll();
            cards = new ArrayList<>();
            matchesFound = 0;

            int totalPairs = currentLevel.getPairs();
            List<Integer> values = new ArrayList<>();

            // Create pairs
            for (int i = 0; i < totalPairs; i++) {
                values.add(i);
                values.add(i);
            }

            Collections.shuffle(values);

            // Calculate grid layout
            int cols = currentLevel.getCols();
            int rows = currentLevel.getRows();
            setLayout(new GridLayout(rows, cols, 10, 10));

            // Create cards
            for (int value : values) {
                MemoryCard card = new MemoryCard(value);
                card.addActionListener(new CardClickListener());
                cards.add(card);
                add(card);
            }

            revalidate();
            repaint();
        }

        private class CardClickListener implements ActionListener {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!canFlip)
                    return;

                MemoryCard clickedCard = (MemoryCard) e.getSource();
                if (clickedCard.isMatched() || clickedCard.isFlipped())
                    return;

                clickedCard.flip();
                moves++;
                updateStats();

                if (firstCard == null) {
                    firstCard = clickedCard;
                } else {
                    secondCard = clickedCard;
                    canFlip = false;

                    Timer timer = new Timer(600, evt -> {
                        checkForMatch();
                        canFlip = true;
                    });
                    timer.setRepeats(false);
                    timer.start();
                }
            }

            private void checkForMatch() {
                if (firstCard != null && secondCard != null) {
                    if (firstCard.getValue() == secondCard.getValue()) {
                        firstCard.setMatched(true);
                        secondCard.setMatched(true);
                        matchesFound++;
                        score += calculateMatchScore();
                        animateMatchSuccess();
                        checkGameCompletion();
                    } else {
                        firstCard.flip();
                        secondCard.flip();
                        score = Math.max(0, score - 1); // Small penalty for wrong match
                        animateMatchFailure();
                    }
                    firstCard = null;
                    secondCard = null;
                    updateStats();
                }
            }

            private int calculateMatchScore() {
                int baseScore = 15;
                int timeBonus = Math.max(0, 10 - (timeElapsed / 20));
                int levelBonus = currentLevel.ordinal() * 8;
                int streakBonus = (matchesFound % 5 == 0) ? 25 : 0; // Bonus every 5 matches
                return baseScore + timeBonus + levelBonus + streakBonus;
            }

            private void animateMatchSuccess() {
                Timer animationTimer = new Timer(50, new ActionListener() {
                    int pulseCount = 0;

                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (pulseCount < 3) {
                            firstCard.setBorder(BorderFactory.createLineBorder(Color.GREEN, 4));
                            secondCard.setBorder(BorderFactory.createLineBorder(Color.GREEN, 4));
                        } else {
                            firstCard.setMatchedBorder();
                            secondCard.setMatchedBorder();
                            ((Timer) e.getSource()).stop();
                        }
                        pulseCount++;
                    }
                });
                animationTimer.start();
            }

            private void animateMatchFailure() {
                Timer animationTimer = new Timer(50, new ActionListener() {
                    int pulseCount = 0;

                    @Override
                    public void actionPerformed(ActionEvent e) {
                        if (pulseCount < 2) {
                            firstCard.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
                            secondCard.setBorder(BorderFactory.createLineBorder(Color.RED, 3));
                        } else {
                            firstCard.resetBorder();
                            secondCard.resetBorder();
                            ((Timer) e.getSource()).stop();
                        }
                        pulseCount++;
                    }
                });
                animationTimer.start();
            }

            private void checkGameCompletion() {
                if (matchesFound == currentLevel.getPairs()) {
                    gameTimer.stop();
                    int finalScore = calculateFinalScore();
                    showGameCompleteDialog(finalScore);
                }
            }

            private int calculateFinalScore() {
                int timeBonus = Math.max(0, (currentLevel.getTimeTarget() - timeElapsed) * 3);
                int moveBonus = Math.max(0, (currentLevel.getPerfectMoves() - moves) * 2);
                int levelBonus = currentLevel.ordinal() * 100;
                int perfectBonus = (moves == currentLevel.getPairs() * 2) ? 200 : 0;
                return score + timeBonus + moveBonus + levelBonus + perfectBonus;
            }
        }
    }

    private class MemoryCard extends JButton {
        private int value;
        private boolean flipped = false;
        private boolean matched = false;
        private final Color CARD_BACK_COLOR = new Color(70, 130, 180);
        private final Color CARD_FRONT_COLOR = new Color(255, 255, 255);

        public MemoryCard(int value) {
            this.value = value;
            setPreferredSize(new Dimension(110, 130));
            setFont(new Font("Segoe UI Emoji", Font.BOLD, 28));
            setFocusPainted(false);
            resetBorder();
            updateAppearance();

            // Add hover effect
            addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    if (!flipped && !matched) {
                        setBackground(CARD_BACK_COLOR.brighter());
                    }
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    if (!flipped && !matched) {
                        setBackground(CARD_BACK_COLOR);
                    }
                }
            });
        }

        public void flip() {
            flipped = !flipped;
            updateAppearance();
        }

        public void setMatched(boolean matched) {
            this.matched = matched;
            updateAppearance();
        }

        public void setMatchedBorder() {
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(34, 139, 34), 3),
                    BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        }

        public void resetBorder() {
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createLineBorder(new Color(50, 50, 50), 2),
                    BorderFactory.createRaisedBevelBorder()));
        }

        private void updateAppearance() {
            if (matched) {
                setBackground(new Color(152, 251, 152));
                setText(getCardEmoji());
                setEnabled(false);
                setMatchedBorder();
            } else if (flipped) {
                setBackground(CARD_FRONT_COLOR);
                setText(getCardEmoji());
                setForeground(getCardColor());
                setBorder(BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(getCardColor(), 3),
                        BorderFactory.createEmptyBorder(10, 10, 10, 10)));
            } else {
                setBackground(CARD_BACK_COLOR);
                setText("?");
                setForeground(Color.WHITE);
                resetBorder();
            }
        }

        private String getCardEmoji() {
            // Expanded emoji categories
            String[][] emojiCategories = {
                    // Animals
                    { "🐶", "🐱", "🐭", "🐹", "🐰", "🦊", "🐻", "🐼", "🐨", "🐯", "🦁", "🐮", "🐷", "🐸", "🐵", "🐔" },
                    // Food & Drinks
                    { "🍎", "🍌", "🍒", "🍇", "🍓", "🍉", "🍑", "🍍", "🥭", "🍈", "🍋", "🍊", "🍐", "🥝", "🍅", "🥥" },
                    // Sports
                    { "⚽", "🏀", "🏈", "⚾", "🎾", "🏐", "🏓", "🎯", "🥊", "🏸", "🏒", "🥍", "🏏", "🎱", "🛹", "⛸️" },
                    // Vehicles
                    { "🚗", "🚕", "🚙", "🚌", "🚎", "🏎️", "🚓", "🚑", "🚒", "🚐", "🚚", "🚛", "🚜", "🏍️", "🚲",
                            "✈️" },
                    // Nature
                    { "🌹", "🌺", "🌻", "🌼", "🌷", "🌸", "💐", "🌾", "🍁", "🍂", "🍃", "🌵", "🎄", "🌴", "🌳", "🌲" },
                    // Objects
                    { "📱", "💻", "⌚", "📷", "🎥", "📺", "🔦", "💡", "🔑", "🎈", "🎁", "🎀", "🕶️", "👑", "💎", "🔔" },
                    // Weather
                    { "☀️", "🌤️", "⛅", "🌥️", "☁️", "🌦️", "🌧️", "⛈️", "🌩️", "❄️", "🌨️", "💨", "🌈", "☂️", "🌊",
                            "🔥" },
                    // Holidays
                    { "🎃", "🎄", "🎅", "🤶", "🎁", "🔔", "🎉", "🎊", "🎈", "❤️", "💝", "🌟", "✨", "🎇", "🎆", "🧨" }
            };

            int category = value % emojiCategories.length;
            int index = value % emojiCategories[category].length;
            return emojiCategories[category][index];
        }

        private Color getCardColor() {
            Color[] colors = {
                    new Color(220, 20, 60), // Crimson
                    new Color(30, 144, 255), // Dodger Blue
                    new Color(46, 139, 87), // Sea Green
                    new Color(255, 140, 0), // Dark Orange
                    new Color(148, 0, 211), // Dark Violet
                    new Color(255, 215, 0), // Gold
                    new Color(165, 42, 42), // Brown
                    new Color(0, 191, 255), // Deep Sky Blue
                    new Color(255, 69, 0), // Red Orange
                    new Color(50, 205, 50), // Lime Green
                    new Color(138, 43, 226), // Blue Violet
                    new Color(255, 105, 180) // Hot Pink
            };
            return colors[value % colors.length];
        }

        public int getValue() {
            return value;
        }

        public boolean isFlipped() {
            return flipped;
        }

        public boolean isMatched() {
            return matched;
        }
    }

    private class ControlPanel extends JPanel {
        private JLabel scoreLabel;
        private JLabel movesLabel;
        private JLabel timeLabel;
        private JLabel progressLabel;
        private JComboBox<Level> levelComboBox;
        private JButton newGameButton;
        private JButton pauseButton;
        private JProgressBar progressBar;
        private boolean isPaused = false;

        public ControlPanel() {
            setBackground(new Color(240, 248, 255));
            setBorder(BorderFactory.createCompoundBorder(
                    BorderFactory.createMatteBorder(2, 0, 0, 0, new Color(200, 200, 220)),
                    BorderFactory.createEmptyBorder(20, 30, 20, 30)));
            setLayout(new BorderLayout(20, 0));

            initializeComponents();
        }

        private void initializeComponents() {
            // Left panel - Stats
            JPanel statsPanel = new JPanel(new GridLayout(2, 2, 15, 10));
            statsPanel.setBackground(new Color(240, 248, 255));
            statsPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));

            scoreLabel = createStatLabel("🏆 SCORE: 0", new Color(25, 25, 112));
            movesLabel = createStatLabel("↻ MOVES: 0", new Color(60, 179, 113));
            timeLabel = createStatLabel("⏱️ TIME: 0s", new Color(178, 34, 34));
            progressLabel = createStatLabel("📊 PROGRESS: 0/0", new Color(75, 0, 130));

            statsPanel.add(scoreLabel);
            statsPanel.add(movesLabel);
            statsPanel.add(timeLabel);
            statsPanel.add(progressLabel);

            // Center panel - Progress bar
            JPanel progressPanel = new JPanel(new BorderLayout(10, 0));
            progressPanel.setBackground(new Color(240, 248, 255));

            progressBar = new JProgressBar(0, 100);
            progressBar.setValue(0);
            progressBar.setStringPainted(true);
            progressBar.setFont(new Font("Arial", Font.BOLD, 12));
            progressBar.setForeground(new Color(70, 130, 180));
            progressBar.setBackground(new Color(220, 220, 220));
            progressBar.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));

            progressPanel.add(new JLabel("Progress:"), BorderLayout.WEST);
            progressPanel.add(progressBar, BorderLayout.CENTER);

            // Right panel - Controls
            JPanel controlsPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 0));
            controlsPanel.setBackground(new Color(240, 248, 255));

            controlsPanel.add(new JLabel("🎯 LEVEL:"));
            levelComboBox = new JComboBox<>(Level.values());
            levelComboBox.setSelectedItem(currentLevel);
            levelComboBox.setFont(new Font("Arial", Font.BOLD, 12));
            levelComboBox.setBackground(Color.WHITE);
            levelComboBox.addActionListener(e -> {
                currentLevel = (Level) levelComboBox.getSelectedItem();
                startNewGame();
            });
            controlsPanel.add(levelComboBox);

            newGameButton = createStyledButton("🔄 NEW GAME", new Color(100, 149, 237), 140);
            newGameButton.addActionListener(e -> startNewGame());
            controlsPanel.add(newGameButton);

            pauseButton = createStyledButton("⏸️ PAUSE", new Color(255, 140, 0), 120);
            pauseButton.addActionListener(e -> togglePause());
            controlsPanel.add(pauseButton);

            // Add all panels to main control panel
            add(statsPanel, BorderLayout.WEST);
            add(progressPanel, BorderLayout.CENTER);
            add(controlsPanel, BorderLayout.EAST);
        }

        private JLabel createStatLabel(String text, Color color) {
            JLabel label = new JLabel(text);
            label.setFont(new Font("Arial", Font.BOLD, 14));
            label.setForeground(color);
            label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            return label;
        }

        private JButton createStyledButton(String text, Color bgColor, int width) {
            JButton button = new JButton(text) {
                @Override
                protected void paintComponent(Graphics g) {
                    Graphics2D g2 = (Graphics2D) g.create();
                    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                    g2.setColor(bgColor);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 15, 15);
                    g2.dispose();
                    super.paintComponent(g);
                }
            };

            button.setPreferredSize(new Dimension(width, 40));
            button.setForeground(Color.WHITE);
            button.setFont(new Font("Arial", Font.BOLD, 12));
            button.setFocusPainted(false);
            button.setBorder(BorderFactory.createEmptyBorder());
            button.setContentAreaFilled(false);
            button.setOpaque(false);

            // Hover effect
            button.addMouseListener(new MouseAdapter() {
                @Override
                public void mouseEntered(MouseEvent e) {
                    button.setCursor(new Cursor(Cursor.HAND_CURSOR));
                }

                @Override
                public void mouseExited(MouseEvent e) {
                    button.setCursor(new Cursor(Cursor.DEFAULT_CURSOR));
                }
            });

            return button;
        }

        public void updateStats(int score, int moves, int matches, int totalPairs) {
            scoreLabel.setText("🏆 SCORE: " + score);
            movesLabel.setText("↻ MOVES: " + moves);
            progressLabel.setText(String.format("📊 PROGRESS: %d/%d", matches, totalPairs));

            int progress = (int) ((double) matches / totalPairs * 100);
            progressBar.setValue(progress);
            progressBar.setString(progress + "% Complete");
        }

        public void updateTime(int seconds) {
            int minutes = seconds / 60;
            int remainingSeconds = seconds % 60;
            timeLabel.setText(String.format("⏱️ TIME: %02d:%02d", minutes, remainingSeconds));
        }

        private void togglePause() {
            isPaused = !isPaused;
            if (isPaused) {
                gameTimer.stop();
                pauseButton.setText("▶️ RESUME");
                gamePanel.setEnabled(false);
                for (Component comp : gamePanel.getComponents()) {
                    comp.setEnabled(false);
                }
            } else {
                gameTimer.start();
                pauseButton.setText("⏸️ PAUSE");
                gamePanel.setEnabled(true);
                for (Component comp : gamePanel.getComponents()) {
                    comp.setEnabled(true);
                }
            }
        }
    }

    private void showGameCompleteDialog(int finalScore) {
        String performance = getPerformanceRating(finalScore);
        String emoji = getPerformanceEmoji(finalScore);

        String message = String.format(
                "<html><center>" +
                        "<div style='background: linear-gradient(135deg, #667eea 0%%, #764ba2 100%%); padding: 30px; border-radius: 15px; color: white; width: 400px;'>"
                        +
                        "<h1 style='font-size: 28px; margin: 0 0 15px 0;'>%s LEVEL COMPLETE! %s</h1>" +
                        "<div style='background: rgba(255,255,255,0.2); padding: 20px; border-radius: 10px; margin: 15px 0;'>"
                        +
                        "<p style='font-size: 24px; margin: 10px;'><b>FINAL SCORE: %d</b></p>" +
                        "<p style='font-size: 16px; margin: 5px;'>⏱️ Time: %d seconds</p>" +
                        "<p style='font-size: 16px; margin: 5px;'>↻ Moves: %d</p>" +
                        "<p style='font-size: 16px; margin: 5px;'>🎯 Level: %s</p>" +
                        "<p style='font-size: 20px; margin: 10px;'><b>%s</b></p>" +
                        "</div>" +
                        "</div>" +
                        "</center></html>",
                emoji, emoji, finalScore, timeElapsed, moves, currentLevel, performance);

        Object[] options = { "🎮 Play Again", "📊 Change Level", "🚪 Exit Game" };
        int choice = JOptionPane.showOptionDialog(this, message, "🎉 CONGRATULATIONS!",
                JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
                null, options, options[0]);

        if (choice == 0) {
            startNewGame();
        } else if (choice == 2) {
            System.exit(0);
        }
    }

    private String getPerformanceRating(int score) {
        if (score >= 800)
            return "🏆 LEGENDARY PERFORMANCE! 🏆";
        if (score >= 600)
            return "🌟🌟🌟 EXCELLENT! 🌟🌟🌟";
        if (score >= 400)
            return "🌟🌟 GREAT JOB! 🌟🌟";
        if (score >= 200)
            return "🌟 GOOD WORK! 🌟";
        return "😊 WELL DONE!";
    }

    private String getPerformanceEmoji(int score) {
        if (score >= 800)
            return "🏆";
        if (score >= 600)
            return "🌟🌟🌟";
        if (score >= 400)
            return "🌟🌟";
        if (score >= 200)
            return "🌟";
        return "🎯";
    }

    private enum Level {
        EASY("Easy", 8, 4, 4, 25, 120),
        MEDIUM("Medium", 12, 4, 6, 35, 180),
        HARD("Hard", 16, 4, 8, 45, 240),
        EXPERT("Expert", 20, 5, 8, 55, 300),
        MASTER("Master", 24, 6, 8, 65, 360);

        private final String name;
        private final int pairs;
        private final int rows;
        private final int cols;
        private final int perfectMoves;
        private final int timeTarget;

        Level(String name, int pairs, int rows, int cols, int perfectMoves, int timeTarget) {
            this.name = name;
            this.pairs = pairs;
            this.rows = rows;
            this.cols = cols;
            this.perfectMoves = perfectMoves;
            this.timeTarget = timeTarget;
        }

        public int getPairs() {
            return pairs;
        }

        public int getRows() {
            return rows;
        }

        public int getCols() {
            return cols;
        }

        public int getPerfectMoves() {
            return perfectMoves;
        }

        public int getTimeTarget() {
            return timeTarget;
        }

        @Override
        public String toString() {
            return name + " (" + pairs + " pairs)";
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new ProfessionalMemoryGame().setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                        "Error starting game: " + e.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}