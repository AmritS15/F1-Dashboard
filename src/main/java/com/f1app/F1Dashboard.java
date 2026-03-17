package com.f1app;

import com.f1app.service.F1DataService;
import com.f1app.ui.*;

import javax.swing.*;
import java.awt.*;

/**
 * Main application class for the Formula One Championship Dashboard.
 * Interactive GUI with standings, simulator, and statistics.
 * Supports switching between 2024 and 2025 seasons.
 */
public class F1Dashboard {
    private static final int WINDOW_WIDTH = 800;
    private static final int WINDOW_HEIGHT = 600;
    private static final Color F1_RED = new Color(220, 38, 38);

    public static void main(String[] args) {
        setSystemLookAndFeel();

        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("F1 Championship Dashboard");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(WINDOW_WIDTH, WINDOW_HEIGHT);
            frame.setMinimumSize(new Dimension(700, 500));
            frame.setLocationRelativeTo(null);

            JTabbedPane tabbedPane = new JTabbedPane();
            tabbedPane.setFont(new Font("SansSerif", Font.PLAIN, 14));
            tabbedPane.setForeground(F1_RED);
            tabbedPane.setBackground(Color.WHITE);

            JComboBox<Integer> seasonCombo = new JComboBox<>(new Integer[]{2024, 2025});
            seasonCombo.setSelectedItem(2024);
            seasonCombo.setFont(new Font("SansSerif", Font.BOLD, 12));

            Runnable refreshAll = () -> {
                int season = (Integer) seasonCombo.getSelectedItem();
                F1DataService dataService = new F1DataService(season);
                frame.setTitle("F1 Championship Dashboard - " + season + " Season");

                tabbedPane.removeAll();
                tabbedPane.addTab("Welcome", new WelcomePanel(season));
                tabbedPane.addTab("Drivers", new DriverStandingsPanel(dataService));
                tabbedPane.addTab("Constructors", new ConstructorStandingsPanel(dataService));
                tabbedPane.addTab("Race Calendar", new RaceCalendarPanel(dataService));
                tabbedPane.addTab("Simulator", new ChampionshipSimulatorPanel(dataService));
                tabbedPane.addTab("Statistics", new StatisticsPanel(dataService));
            };

            seasonCombo.addActionListener(e -> refreshAll.run());

            JMenuBar menuBar = new JMenuBar();
            JPanel seasonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 5, 0));
            seasonPanel.add(new JLabel("Season:"));
            seasonPanel.add(seasonCombo);
            menuBar.add(seasonPanel);
            JMenu toolsMenu = new JMenu("Tools");
            JMenuItem compareItem = new JMenuItem("Compare Drivers");
            compareItem.addActionListener(e -> {
                int season = (Integer) seasonCombo.getSelectedItem();
                new DriverCompareDialog(frame, new F1DataService(season)).setVisible(true);
            });
            toolsMenu.add(compareItem);
            menuBar.add(toolsMenu);
            frame.setJMenuBar(menuBar);

            refreshAll.run();
            frame.add(tabbedPane);
            frame.setVisible(true);
        });
    }

    private static void setSystemLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Fall back to default look and feel
        }
    }
}
