package com.f1app.ui;

import com.f1app.model.Driver;
import com.f1app.service.F1DataService;

import javax.swing.*;
import java.awt.*;

/** Dialog to compare two drivers side by side. */
public class DriverCompareDialog extends JDialog {
    private static final Color F1_RED = new Color(220, 38, 38);

    public DriverCompareDialog(Frame parent, F1DataService dataService) {
        super(parent, "Compare Drivers", true);
        setLayout(new BorderLayout(15, 15));
        setSize(550, 420);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel selectPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        JComboBox<String> driver1Combo = new JComboBox<>();
        JComboBox<String> driver2Combo = new JComboBox<>();
        for (Driver d : dataService.getDriverStandings()) {
            driver1Combo.addItem(d.getName());
            driver2Combo.addItem(d.getName());
        }
        driver2Combo.setSelectedIndex(1);

        JPanel comparePanel = new JPanel(new GridLayout(0, 3, 15, 8));
        comparePanel.setBorder(BorderFactory.createTitledBorder("Head-to-Head Comparison"));

        Runnable doCompare = () -> {
            String n1 = (String) driver1Combo.getSelectedItem();
            String n2 = (String) driver2Combo.getSelectedItem();
            if (n1 == null || n2 == null || n1.equals(n2)) return;
            Driver d1 = dataService.getDriverByName(n1);
            Driver d2 = dataService.getDriverByName(n2);
            if (d1 == null || d2 == null) return;

            comparePanel.removeAll();
            comparePanel.setLayout(new GridLayout(0, 3, 15, 8));
            comparePanel.add(new JLabel(""));
            comparePanel.add(new JLabel(n1, SwingConstants.CENTER));
            comparePanel.add(new JLabel(n2, SwingConstants.CENTER));

            addRow(comparePanel, "Position", d1.getPosition(), d2.getPosition());
            addRow(comparePanel, "Team", d1.getTeam(), d2.getTeam());
            addRow(comparePanel, "Points", d1.getPoints(), d2.getPoints());
            addRow(comparePanel, "Wins", d1.getWins(), d2.getWins());
            addRow(comparePanel, "Podiums", d1.getPodiums(), d2.getPodiums());
            addRow(comparePanel, "Pole Positions", d1.getPoles(), d2.getPoles());
            addRow(comparePanel, "Fastest Laps", d1.getFastestLaps(), d2.getFastestLaps());
            if (!d1.getNationality().isEmpty() || !d2.getNationality().isEmpty()) {
                addRow(comparePanel, "Nationality", d1.getNationality(), d2.getNationality());
            }

            comparePanel.revalidate();
            comparePanel.repaint();
        };

        JPanel compareBtn = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                g.setColor(F1_RED);
                g.fillRoundRect(0, 0, getWidth(), getHeight(), 6, 6);
                g.setColor(Color.WHITE);
                g.setFont(getFont().deriveFont(Font.BOLD));
                FontMetrics fm = g.getFontMetrics();
                String text = "Compare";
                int x = (getWidth() - fm.stringWidth(text)) / 2;
                int y = (getHeight() + fm.getAscent()) / 2 - 2;
                g.drawString(text, x, y);
            }
        };
        compareBtn.setPreferredSize(new Dimension(100, 28));
        compareBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        compareBtn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                doCompare.run();
            }
        });

        driver1Combo.addActionListener(e -> doCompare.run());
        driver2Combo.addActionListener(e -> doCompare.run());

        selectPanel.add(new JLabel("Driver 1:"));
        selectPanel.add(driver1Combo);
        selectPanel.add(new JLabel("Driver 2:"));
        selectPanel.add(driver2Combo);
        selectPanel.add(compareBtn);
        panel.add(selectPanel, BorderLayout.NORTH);
        panel.add(comparePanel, BorderLayout.CENTER);

        JButton closeBtn = new JButton("Close");
        closeBtn.addActionListener(e -> dispose());
        JPanel btnPanel = new JPanel();
        btnPanel.add(closeBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
        doCompare.run();
    }

    private void addRow(JPanel p, String label, Object v1, Object v2) {
        p.add(new JLabel(label + ":"));
        p.add(new JLabel(String.valueOf(v1), SwingConstants.CENTER));
        p.add(new JLabel(String.valueOf(v2), SwingConstants.CENTER));
    }
}
