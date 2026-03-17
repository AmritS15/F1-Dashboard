package com.f1app.ui;

import com.f1app.model.Driver;
import com.f1app.service.F1DataService;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

/**
 * Interactive Drivers' Championship panel with search, filter, sort, and click-to-view details.
 */
public class DriverStandingsPanel extends JPanel {
    private static final Color HEADER_BG = new Color(220, 38, 38);
    private static final Color HEADER_FG = Color.WHITE;
    private static final Color ROW_ALT = new Color(248, 248, 248);
    private static final Color P1_BG = new Color(255, 215, 0, 40);
    private static final Color P2_BG = new Color(192, 192, 192, 40);
    private static final Color P3_BG = new Color(205, 127, 50, 40);

    private final F1DataService dataService;
    private final DefaultTableModel model;
    private final JTable table;
    private final List<Driver> allDrivers;

    public DriverStandingsPanel(F1DataService dataService) {
        this.dataService = dataService;
        this.allDrivers = dataService.getDriverStandings();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Drivers' Championship Standings 2024");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(HEADER_BG);
        add(titleLabel, BorderLayout.NORTH);

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JLabel searchLabel = new JLabel("Search:");
        JTextField searchField = new JTextField(15);
        searchField.setToolTipText("Search by driver or team name");
        JLabel filterLabel = new JLabel("Team:");
        JComboBox<String> teamFilter = new JComboBox<>();
        teamFilter.addItem("All Teams");
        for (String team : dataService.getTeamNames()) teamFilter.addItem(team);
        teamFilter.addActionListener(e -> applyFilters(searchField.getText(), (String) teamFilter.getSelectedItem()));
        toolbar.add(searchLabel);
        toolbar.add(searchField);
        toolbar.add(filterLabel);
        toolbar.add(teamFilter);
        add(toolbar, BorderLayout.NORTH);

        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { applyFilters(searchField.getText(), (String) teamFilter.getSelectedItem()); }
            public void removeUpdate(DocumentEvent e) { applyFilters(searchField.getText(), (String) teamFilter.getSelectedItem()); }
            public void changedUpdate(DocumentEvent e) { applyFilters(searchField.getText(), (String) teamFilter.getSelectedItem()); }
        });

        String[] columns = {"Pos", "Driver", "Team", "Points", "Wins"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        refreshTable(allDrivers);

        table = new JTable(model);
        table.setRowHeight(32);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getTableHeader().setBackground(HEADER_BG);
        table.getTableHeader().setForeground(HEADER_FG);
        table.getTableHeader().setPreferredSize(new Dimension(0, 36));
        table.setSelectionBackground(new Color(220, 38, 38, 80));
        table.setSelectionForeground(Color.BLACK);
        table.setShowGrid(false);

        table.getColumnModel().getColumn(0).setPreferredWidth(50);
        table.getColumnModel().getColumn(1).setPreferredWidth(180);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(80);
        table.getColumnModel().getColumn(4).setPreferredWidth(60);

        table.getTableHeader().setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    Color bg = row == 0 ? P1_BG : row == 1 ? P2_BG : row == 2 ? P3_BG : row % 2 == 0 ? Color.WHITE : ROW_ALT;
                    c.setBackground(bg);
                }
                setHorizontalAlignment(col == 0 || col == 3 || col == 4 ? CENTER : LEFT);
                return c;
            }
        });

        table.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                if (e.getClickCount() == 2) {
                    int row = table.rowAtPoint(e.getPoint());
                    if (row >= 0) {
                        String name = (String) table.getValueAt(row, 1);
                        Driver d = dataService.getDriverByName(name);
                        if (d != null) {
                            new DriverDetailDialog((Frame) SwingUtilities.getWindowAncestor(DriverStandingsPanel.this), d, dataService).setVisible(true);
                        }
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        add(scrollPane, BorderLayout.CENTER);

        JLabel hint = new JLabel("Double-click a driver for full profile");
        hint.setForeground(Color.GRAY);
        hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        add(hint, BorderLayout.SOUTH);
    }

    private void refreshTable(List<Driver> drivers) {
        model.setRowCount(0);
        for (Driver d : drivers) {
            model.addRow(new Object[]{d.getPosition(), d.getName(), d.getTeam(), d.getPoints(), d.getWins()});
        }
    }

    private void applyFilters(String search, String team) {
        String q = search.trim().toLowerCase();
        boolean filterTeam = team != null && !team.equals("All Teams");
        List<Driver> filtered = new ArrayList<>();
        for (Driver d : allDrivers) {
            boolean matchSearch = q.isEmpty() || d.getName().toLowerCase().contains(q) || d.getTeam().toLowerCase().contains(q);
            boolean matchTeam = !filterTeam || d.getTeam().equals(team);
            if (matchSearch && matchTeam) filtered.add(d);
        }
        refreshTable(filtered);
    }
}
