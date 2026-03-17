package com.f1app.ui;

import javax.swing.*;
import java.awt.*;

/**
 * Welcome/About panel for the F1 Dashboard application.
 */
public class WelcomePanel extends JPanel {
    private static final Color F1_RED = new Color(220, 38, 38);
    private static final Color DARK_GRAY = new Color(40, 40, 40);

    public WelcomePanel() {
        this(2024);
    }

    public WelcomePanel(int season) {
        setLayout(new BorderLayout(20, 20));
        setBorder(BorderFactory.createEmptyBorder(40, 40, 40, 40));
        setBackground(Color.WHITE);

        JPanel centerPanel = new JPanel(new GridBagLayout());
        centerPanel.setBackground(Color.WHITE);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.insets = new Insets(5, 0, 5, 0);

        JLabel titleLabel = new JLabel("Formula 1 Championship Dashboard");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 28));
        titleLabel.setForeground(F1_RED);
        gbc.gridy = 0;
        centerPanel.add(titleLabel, gbc);

        JLabel subtitleLabel = new JLabel(season + " Season Statistics");
        subtitleLabel.setFont(new Font("SansSerif", Font.PLAIN, 16));
        subtitleLabel.setForeground(DARK_GRAY);
        gbc.gridy = 1;
        centerPanel.add(subtitleLabel, gbc);

        gbc.gridy = 2;
        centerPanel.add(Box.createVerticalStrut(30), gbc);

        JTextArea infoArea = new JTextArea(
                "Welcome to the F1 Championship Dashboard!\n\n" +
                "• Drivers - Search, filter by team, double-click for full profile\n" +
                "• Constructors - Search teams, double-click for team details\n" +
                "• Race Calendar - Filter by winner, sort by any column\n" +
                "• Simulator - Predict championship outcome with simulated races\n" +
                "• Statistics - Bar charts for points and wins\n\n" +
                "Use the tabs above. Menu: Tools → Compare Drivers for head-to-head."
        );
        infoArea.setEditable(false);
        infoArea.setFont(new Font("SansSerif", Font.PLAIN, 14));
        infoArea.setForeground(DARK_GRAY);
        infoArea.setBackground(Color.WHITE);
        infoArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        infoArea.setLineWrap(true);
        infoArea.setWrapStyleWord(true);
        gbc.gridy = 3;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.weightx = 1;
        centerPanel.add(infoArea, gbc);

        add(centerPanel, BorderLayout.CENTER);
    }
}
