package com.f1app.ui;

import com.f1app.model.Driver;
import com.f1app.model.Race;
import com.f1app.service.F1DataService;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/** Dialog showing detailed driver statistics and race wins. */
public class DriverDetailDialog extends JDialog {
    private static final Color F1_RED = new Color(220, 38, 38);

    public DriverDetailDialog(Frame parent, Driver driver, F1DataService dataService) {
        super(parent, driver.getName() + " - Driver Profile", true);
        setLayout(new BorderLayout(15, 15));
        setSize(450, 500);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel statsPanel = new JPanel(new GridLayout(0, 2, 10, 8));
        statsPanel.setBorder(BorderFactory.createTitledBorder("2024 Statistics"));

        statsPanel.add(new JLabel("Position:"));
        statsPanel.add(new JLabel(String.valueOf(driver.getPosition())));
        statsPanel.add(new JLabel("Team:"));
        statsPanel.add(new JLabel(driver.getTeam()));
        statsPanel.add(new JLabel("Points:"));
        statsPanel.add(new JLabel(String.valueOf(driver.getPoints())));
        statsPanel.add(new JLabel("Wins:"));
        statsPanel.add(new JLabel(String.valueOf(driver.getWins())));
        statsPanel.add(new JLabel("Podiums:"));
        statsPanel.add(new JLabel(String.valueOf(driver.getPodiums())));
        statsPanel.add(new JLabel("Pole Positions:"));
        statsPanel.add(new JLabel(String.valueOf(driver.getPoles())));
        statsPanel.add(new JLabel("Fastest Laps:"));
        statsPanel.add(new JLabel(String.valueOf(driver.getFastestLaps())));
        if (!driver.getNationality().isEmpty()) {
            statsPanel.add(new JLabel("Nationality:"));
            statsPanel.add(new JLabel(driver.getNationality()));
        }

        panel.add(statsPanel, BorderLayout.NORTH);

        List<Race> wins = dataService.getRacesWonBy(driver.getName());
        if (!wins.isEmpty()) {
            JPanel winsPanel = new JPanel(new BorderLayout(5, 5));
            winsPanel.setBorder(BorderFactory.createTitledBorder("Race Wins (" + wins.size() + ")"));
            String[] cols = {"Round", "Grand Prix", "Location"};
            Object[][] data = new Object[wins.size()][3];
            for (int i = 0; i < wins.size(); i++) {
                Race r = wins.get(i);
                data[i][0] = r.getRound();
                data[i][1] = r.getGrandPrix();
                data[i][2] = r.getLocation();
            }
            JTable table = new JTable(data, cols);
            table.setEnabled(false);
            table.setRowHeight(24);
            winsPanel.add(new JScrollPane(table), BorderLayout.CENTER);
            panel.add(winsPanel, BorderLayout.CENTER);
        } else {
            panel.add(new JLabel("No race wins in 2024", SwingConstants.CENTER), BorderLayout.CENTER);
        }

        JButton closeBtn = new JButton("Close");
        closeBtn.setBackground(F1_RED);
        closeBtn.setForeground(Color.WHITE);
        closeBtn.setFocusPainted(false);
        closeBtn.addActionListener(e -> dispose());
        JPanel btnPanel = new JPanel();
        btnPanel.add(closeBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
    }
}
