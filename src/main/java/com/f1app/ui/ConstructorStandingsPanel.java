package com.f1app.ui;

import com.f1app.model.Constructor;
import com.f1app.service.F1DataService;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import javax.swing.table.*;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

/**
 * Interactive Constructors' Championship panel with search, sort, and click-to-view details.
 */
public class ConstructorStandingsPanel extends JPanel {
    private static final Color HEADER_BG = new Color(220, 38, 38);
    private static final Color HEADER_FG = Color.WHITE;
    private static final Color ROW_ALT = new Color(248, 248, 248);
    private static final Color P1_BG = new Color(255, 215, 0, 40);
    private static final Color P2_BG = new Color(192, 192, 192, 40);
    private static final Color P3_BG = new Color(205, 127, 50, 40);

    private final F1DataService dataService;
    private final DefaultTableModel model;
    private final JTable table;
    private final List<Constructor> allConstructors;

    public ConstructorStandingsPanel(F1DataService dataService) {
        this.dataService = dataService;
        this.allConstructors = dataService.getConstructorStandings();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("Constructors' Championship Standings 2024");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(HEADER_BG);
        add(titleLabel, BorderLayout.NORTH);

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JLabel searchLabel = new JLabel("Search:");
        JTextField searchField = new JTextField(15);
        searchField.getDocument().addDocumentListener(new DocumentListener() {
            public void insertUpdate(DocumentEvent e) { applyFilter(searchField.getText()); }
            public void removeUpdate(DocumentEvent e) { applyFilter(searchField.getText()); }
            public void changedUpdate(DocumentEvent e) { applyFilter(searchField.getText()); }
        });
        toolbar.add(searchLabel);
        toolbar.add(searchField);
        add(toolbar, BorderLayout.NORTH);

        String[] columns = {"Pos", "Team", "Points", "Wins"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        refreshTable(allConstructors);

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
        table.getColumnModel().getColumn(1).setPreferredWidth(200);
        table.getColumnModel().getColumn(2).setPreferredWidth(100);
        table.getColumnModel().getColumn(3).setPreferredWidth(80);

        table.getTableHeader().setReorderingAllowed(false);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value, boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    Color bg = row == 0 ? P1_BG : row == 1 ? P2_BG : row == 2 ? P3_BG : row % 2 == 0 ? Color.WHITE : ROW_ALT;
                    c.setBackground(bg);
                }
                setHorizontalAlignment(col == 0 || col == 2 || col == 3 ? CENTER : LEFT);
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
                        Constructor c = dataService.getConstructorByName(name);
                        if (c != null) {
                            new ConstructorDetailDialog((Frame) SwingUtilities.getWindowAncestor(ConstructorStandingsPanel.this), c, dataService).setVisible(true);
                        }
                    }
                }
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        add(scrollPane, BorderLayout.CENTER);

        JLabel hint = new JLabel("Double-click a team for full profile");
        hint.setForeground(Color.GRAY);
        hint.setFont(new Font("SansSerif", Font.ITALIC, 11));
        add(hint, BorderLayout.SOUTH);
    }

    private void refreshTable(List<Constructor> list) {
        model.setRowCount(0);
        for (Constructor c : list) {
            model.addRow(new Object[]{c.getPosition(), c.getName(), c.getPoints(), c.getWins()});
        }
    }

    private void applyFilter(String search) {
        String q = search.trim().toLowerCase();
        if (q.isEmpty()) {
            refreshTable(allConstructors);
        } else {
            List<Constructor> filtered = new ArrayList<>();
            for (Constructor c : allConstructors) {
                if (c.getName().toLowerCase().contains(q)) filtered.add(c);
            }
            refreshTable(filtered);
        }
    }
}
