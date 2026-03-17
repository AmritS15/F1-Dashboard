package com.f1app.ui;

import com.f1app.model.Race;
import com.f1app.service.F1DataService;

import javax.swing.*;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Interactive race calendar with filter by winner and sortable columns.
 */
public class RaceCalendarPanel extends JPanel {
    private static final Color HEADER_BG = new Color(220, 38, 38);
    private static final Color HEADER_FG = Color.WHITE;
    private static final Color ROW_ALT = new Color(248, 248, 248);

    private final F1DataService dataService;
    private final DefaultTableModel model;
    private final List<Race> allRaces;

    public RaceCalendarPanel(F1DataService dataService) {
        this.dataService = dataService;
        this.allRaces = dataService.getRaceCalendar();
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JLabel titleLabel = new JLabel("2024 Race Calendar & Results");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 18));
        titleLabel.setForeground(HEADER_BG);
        add(titleLabel, BorderLayout.NORTH);

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        JLabel filterLabel = new JLabel("Filter by winner:");
        JComboBox<String> winnerFilter = new JComboBox<>();
        winnerFilter.addItem("All Winners");
        Set<String> winners = allRaces.stream().map(Race::getWinner).distinct().sorted().collect(Collectors.toCollection(LinkedHashSet::new));
        for (String w : winners) winnerFilter.addItem(w);
        winnerFilter.addActionListener(e -> applyFilter((String) winnerFilter.getSelectedItem()));
        toolbar.add(filterLabel);
        toolbar.add(winnerFilter);
        add(toolbar, BorderLayout.NORTH);

        String[] columns = {"Rd", "Grand Prix", "Location", "Date", "Winner"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) { return false; }
        };
        refreshTable(allRaces);

        JTable table = new JTable(model);
        table.setAutoCreateRowSorter(true);
        table.setRowHeight(30);
        table.setFont(new Font("SansSerif", Font.PLAIN, 13));
        table.getTableHeader().setFont(new Font("SansSerif", Font.BOLD, 13));
        table.getTableHeader().setBackground(HEADER_BG);
        table.getTableHeader().setForeground(HEADER_FG);
        table.getTableHeader().setPreferredSize(new Dimension(0, 36));
        table.setSelectionBackground(new Color(220, 38, 38, 80));
        table.setSelectionForeground(Color.BLACK);
        table.setShowGrid(false);

        table.getColumnModel().getColumn(0).setPreferredWidth(40);
        table.getColumnModel().getColumn(1).setPreferredWidth(180);
        table.getColumnModel().getColumn(2).setPreferredWidth(150);
        table.getColumnModel().getColumn(3).setPreferredWidth(70);
        table.getColumnModel().getColumn(4).setPreferredWidth(150);

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            @Override
            public Component getTableCellRendererComponent(JTable t, Object value,
                    boolean isSelected, boolean hasFocus, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, value, isSelected, hasFocus, row, col);
                if (!isSelected) {
                    c.setBackground(row % 2 == 0 ? Color.WHITE : ROW_ALT);
                }
                setHorizontalAlignment(col == 0 || col == 3 ? CENTER : LEFT);
                return c;
            }
        });

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createLineBorder(new Color(200, 200, 200)));
        add(scrollPane, BorderLayout.CENTER);
    }

    private void refreshTable(List<Race> races) {
        model.setRowCount(0);
        for (Race r : races) {
            model.addRow(new Object[]{r.getRound(), r.getGrandPrix(), r.getLocation(), r.getDate(), r.getWinner()});
        }
    }

    private void applyFilter(String winner) {
        if (winner == null || winner.equals("All Winners")) {
            refreshTable(allRaces);
        } else {
            List<Race> filtered = allRaces.stream().filter(r -> r.getWinner().equals(winner)).collect(Collectors.toList());
            refreshTable(filtered);
        }
    }
}
