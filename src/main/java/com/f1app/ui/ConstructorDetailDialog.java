package com.f1app.ui;

import com.f1app.model.Constructor;
import com.f1app.service.F1DataService;

import javax.swing.*;
import java.awt.*;

/** Dialog showing detailed constructor/team information. */
public class ConstructorDetailDialog extends JDialog {
    private static final Color F1_RED = new Color(220, 38, 38);

    public ConstructorDetailDialog(Frame parent, Constructor constructor, F1DataService dataService) {
        super(parent, constructor.getName() + " - Team Profile", true);
        setLayout(new BorderLayout(15, 15));
        setSize(400, 380);
        setLocationRelativeTo(parent);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JPanel statsPanel = new JPanel(new GridLayout(0, 2, 10, 8));
        statsPanel.setBorder(BorderFactory.createTitledBorder("2024 Statistics"));

        statsPanel.add(new JLabel("Position:"));
        statsPanel.add(new JLabel(String.valueOf(constructor.getPosition())));
        statsPanel.add(new JLabel("Points:"));
        statsPanel.add(new JLabel(String.valueOf(constructor.getPoints())));
        statsPanel.add(new JLabel("Wins:"));
        statsPanel.add(new JLabel(String.valueOf(constructor.getWins())));
        statsPanel.add(new JLabel("Driver 1:"));
        statsPanel.add(new JLabel(constructor.getDriver1()));
        statsPanel.add(new JLabel("Driver 2:"));
        statsPanel.add(new JLabel(constructor.getDriver2()));

        panel.add(statsPanel, BorderLayout.CENTER);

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
