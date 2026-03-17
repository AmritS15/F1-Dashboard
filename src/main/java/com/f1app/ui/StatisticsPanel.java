package com.f1app.ui;

import com.f1app.model.Driver;
import com.f1app.service.F1DataService;

import javax.swing.*;
import java.awt.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Statistics visualization panel with bar charts for points and wins distribution.
 */
public class StatisticsPanel extends JPanel {
    private static final Color F1_RED = new Color(220, 38, 38);
    private static final Color BAR_COLOR = new Color(220, 38, 38);
    private static final Color BAR_ALT = new Color(180, 30, 30);
    private static final Color GRID_COLOR = new Color(230, 230, 230);

    private final F1DataService dataService;

    public StatisticsPanel(F1DataService dataService) {
        this.dataService = dataService;
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Championship Statistics");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(F1_RED);
        add(titleLabel, BorderLayout.NORTH);

        JTabbedPane charts = new JTabbedPane();
        charts.addTab("Points (Top 10)", new PointsChartPanel());
        charts.addTab("Wins Distribution", new WinsChartPanel());
        add(charts, BorderLayout.CENTER);
    }

    private class PointsChartPanel extends JPanel {
        private static final int BAR_HEIGHT = 24;
        private static final int MAX_BAR_WIDTH = 350;

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            List<Driver> drivers = dataService.getDriverStandings();
            int count = Math.min(10, drivers.size());
            if (count == 0) return;

            int maxPoints = drivers.stream().mapToInt(Driver::getPoints).max().orElse(1);
            int y = 40;
            int labelWidth = 140;

            for (int i = 0; i < count; i++) {
                Driver d = drivers.get(i);
                int pts = d.getPoints();
                int barWidth = maxPoints > 0 ? (pts * MAX_BAR_WIDTH / maxPoints) : 0;

                g2.setColor(Color.DARK_GRAY);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
                g2.drawString(d.getName(), 5, y + BAR_HEIGHT / 2 + 4);

                g2.setColor(GRID_COLOR);
                g2.fillRect(labelWidth, y, MAX_BAR_WIDTH, BAR_HEIGHT);

                g2.setColor(i % 2 == 0 ? BAR_COLOR : BAR_ALT);
                g2.fillRect(labelWidth, y, barWidth, BAR_HEIGHT);

                g2.setColor(Color.BLACK);
                g2.drawString(String.valueOf(pts), labelWidth + MAX_BAR_WIDTH + 8, y + BAR_HEIGHT / 2 + 4);

                y += BAR_HEIGHT + 6;
            }
        }

        @Override
        public Dimension getPreferredSize() {
            int count = Math.min(10, dataService.getDriverStandings().size());
            return new Dimension(500, 40 + count * (BAR_HEIGHT + 6));
        }
    }

    private class WinsChartPanel extends JPanel {
        private static final int BAR_HEIGHT = 28;
        private static final int MAX_BAR_WIDTH = 300;

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g;
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            List<Driver> withWins = dataService.getDriverStandings().stream()
                    .filter(d -> d.getWins() > 0).collect(Collectors.toList());
            if (withWins.isEmpty()) {
                g2.setColor(Color.GRAY);
                g2.drawString("No win data to display", 20, 50);
                return;
            }

            int maxWins = withWins.stream().mapToInt(Driver::getWins).max().orElse(1);
            int y = 40;
            int labelWidth = 150;

            for (Driver d : withWins) {
                int wins = d.getWins();
                int barWidth = maxWins > 0 ? (wins * MAX_BAR_WIDTH / maxWins) : 0;

                g2.setColor(Color.DARK_GRAY);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
                g2.drawString(d.getName(), 5, y + BAR_HEIGHT / 2 + 4);

                g2.setColor(GRID_COLOR);
                g2.fillRect(labelWidth, y, MAX_BAR_WIDTH, BAR_HEIGHT);

                g2.setColor(BAR_COLOR);
                g2.fillRect(labelWidth, y, barWidth, BAR_HEIGHT);

                g2.setColor(Color.BLACK);
                g2.drawString(wins + " win(s)", labelWidth + MAX_BAR_WIDTH + 8, y + BAR_HEIGHT / 2 + 4);

                y += BAR_HEIGHT + 8;
            }
        }

        @Override
        public Dimension getPreferredSize() {
            long count = dataService.getDriverStandings().stream().filter(d -> d.getWins() > 0).count();
            return new Dimension(480, 40 + (int) count * (BAR_HEIGHT + 8));
        }
    }
}
