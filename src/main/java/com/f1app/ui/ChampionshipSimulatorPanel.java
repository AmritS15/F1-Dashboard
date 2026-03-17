package com.f1app.ui;

import com.f1app.model.Driver;
import com.f1app.service.F1DataService;

import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.text.ParseException;
import java.util.*;
import java.util.List;

/**
 * Championship Simulator - Deducts points from the last N races, then simulates
 * those races with weighted random results using the F1 points system.
 */
public class ChampionshipSimulatorPanel extends JPanel {
    private static final Color F1_RED = new Color(220, 38, 38);
    private static final Color HEADER_BG = new Color(220, 38, 38);

    private final F1DataService dataService;
    private final JTable resultTable;
    private final DefaultTableModel model;
    private final JLabel simLabel;
    private static final int[] POINTS_FOR_POSITION = {25, 18, 15, 12, 10, 8, 6, 4, 2, 1};

    public ChampionshipSimulatorPanel(F1DataService dataService) {
        this.dataService = dataService;
        setLayout(new BorderLayout(15, 15));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JPanel titlePanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        JLabel titleLabel = new JLabel("Championship Simulator");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(F1_RED);
        titlePanel.add(titleLabel);
        JLabel seasonLabel = new JLabel(" (" + dataService.getSeason() + " season)");
        seasonLabel.setFont(new Font("SansSerif", Font.PLAIN, 14));
        seasonLabel.setForeground(Color.GRAY);
        titlePanel.add(seasonLabel);
        add(titlePanel, BorderLayout.NORTH);

        int maxRaces = dataService.getRacesWithFullResults();
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        JLabel racesLabel = new JLabel("Races to re-simulate (1-" + maxRaces + "):");
        JSpinner racesSpinner = new JSpinner(new SpinnerNumberModel(5, 1, maxRaces, 1));

        JPanel simulateBtn = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(F1_RED);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g.setColor(Color.WHITE);
                g.setFont(getFont().deriveFont(Font.BOLD));
                FontMetrics fm = g.getFontMetrics();
                String text = "Run Simulation";
                int x = (getWidth() - fm.stringWidth(text)) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 2;
                g.drawString(text, x, y);
            }
        };
        simulateBtn.setPreferredSize(new Dimension(120, 28));
        simulateBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        simulateBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                try {
                    racesSpinner.commitEdit();
                } catch (ParseException ignored) { }
                int numRaces = ((Number) racesSpinner.getValue()).intValue();
                runSimulation(Math.max(1, Math.min(numRaces, maxRaces)));
            }
        });

        controlPanel.add(racesLabel);
        controlPanel.add(racesSpinner);
        controlPanel.add(simulateBtn);

        simLabel = new JLabel("Deducts real points from the last N races, then simulates those races with random results (F1 points: 25-18-15-12-10-8-6-4-2-1).");
        simLabel.setForeground(Color.GRAY);

        JPanel topPanel = new JPanel(new BorderLayout(5, 5));
        topPanel.add(controlPanel, BorderLayout.NORTH);
        topPanel.add(simLabel, BorderLayout.CENTER);
        add(topPanel, BorderLayout.NORTH);

        String[] columns = {"Pos", "Driver", "Team", "Deducted", "After Deduct", "Simulated", "Total"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };

        resultTable = new JTable(model);
        resultTable.setRowHeight(30);
        resultTable.getTableHeader().setBackground(HEADER_BG);
        resultTable.getTableHeader().setForeground(Color.WHITE);
        resultTable.setSelectionBackground(new Color(220, 38, 38, 80));
        add(new JScrollPane(resultTable), BorderLayout.CENTER);
    }

    private void runSimulation(int numRaces) {
        List<Driver> drivers = dataService.getDriverStandings();

        Map<String, Integer> pointsAfterDeduct = new HashMap<>();
        Map<String, Integer> deductedMap = new HashMap<>();
        for (Driver d : drivers) {
            int totalFromRaces = dataService.getTotalPointsFromRaceResults(d.getName());
            int deducted = dataService.getPointsEarnedInLastRaces(d.getName(), numRaces);
            pointsAfterDeduct.put(d.getName(), Math.max(0, totalFromRaces - deducted));
            deductedMap.put(d.getName(), deducted);
        }

        // Sanity check: with 24 races, deductions should equal totals (after deduct = 0)
        if (numRaces == 24 && !drivers.isEmpty()) {
            int firstDriverTotal = dataService.getTotalPointsFromRaceResults(drivers.get(0).getName());
            int firstDriverDeducted = deductedMap.get(drivers.get(0).getName());
            if (firstDriverTotal > 0 && firstDriverDeducted == 0) {
                model.setRowCount(0);
                simLabel.setText("ERROR: Race results not loaded. Rebuild with: mvn clean package");
                return;
            }
        }

        Map<String, Integer> simulatedPoints = new HashMap<>();
        for (Driver d : drivers) simulatedPoints.put(d.getName(), 0);

        int maxPts = pointsAfterDeduct.values().stream().mapToInt(Integer::intValue).max().orElse(1);
        for (int r = 0; r < numRaces; r++) {
            List<Driver> weighted = new ArrayList<>();
            for (Driver d : drivers) {
                int base = pointsAfterDeduct.getOrDefault(d.getName(), 0);
                int weight = Math.max(5, 15 + (base * 25 / Math.max(1, maxPts)));
                for (int w = 0; w < weight; w++) weighted.add(d);
            }
            Collections.shuffle(weighted);
            Set<String> used = new HashSet<>();
            int pos = 0;
            for (Driver d : weighted) {
                if (used.add(d.getName()) && pos < 10) {
                    simulatedPoints.merge(d.getName(), POINTS_FOR_POSITION[pos], Integer::sum);
                    pos++;
                }
            }
        }

        List<DriverResult> results = new ArrayList<>();
        for (Driver d : drivers) {
            int deducted = deductedMap.getOrDefault(d.getName(), 0);
            int afterDeduct = pointsAfterDeduct.get(d.getName());
            int sim = simulatedPoints.get(d.getName());
            results.add(new DriverResult(d, deducted, afterDeduct, sim));
        }
        results.sort((a, b) -> Integer.compare(b.total, a.total));

        model.setRowCount(0);
        int pos = 1;
        for (DriverResult dr : results) {
            model.addRow(new Object[]{
                    pos++, dr.driver.getName(), dr.driver.getTeam(),
                    dr.deducted, dr.afterDeduct, dr.simulated, dr.total
            });
        }

        String winner = results.isEmpty() ? "?" : results.get(0).driver.getName();
        int fromRound = 24 - numRaces + 1;
        simLabel.setText("Deducted points from races " + fromRound + "–24 (last " + numRaces + " races), re-simulated them. Projected champion: " + winner);
    }

    private static class DriverResult {
        final Driver driver;
        final int deducted;
        final int afterDeduct;
        final int simulated;
        final int total;

        DriverResult(Driver d, int deducted, int afterDeduct, int sim) {
            this.driver = d;
            this.deducted = deducted;
            this.afterDeduct = afterDeduct;
            this.simulated = sim;
            this.total = afterDeduct + sim;
        }
    }
}
