/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Connection;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.table.*;
import java.awt.*;
import java.awt.event.*;

public class PaymentsPanel extends JPanel {

    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel formTitleLbl;
    private int editingRow = -1;

    private JTextField fMember, fAmount, fDate, fReference;
    private JComboBox<String> fPlan, fMethod, fStatus;

    public PaymentsPanel() {
        setLayout(new BorderLayout(16, 0));
        setBackground(Theme.BG_DEEP);
        setBorder(new EmptyBorder(24, 24, 24, 24));
        add(buildFormCard(), BorderLayout.WEST);
        add(buildTableCard(), BorderLayout.CENTER);
        loadSampleData();
    }

    private JPanel buildFormCard() {
        JPanel card = new JPanel();
        card.setBackground(Theme.BG_CARD);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(290, 0));
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1, true),
            new EmptyBorder(20, 20, 20, 20)));

        JPanel hdr = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        hdr.setBackground(Theme.BG_CARD); hdr.setAlignmentX(LEFT_ALIGNMENT);
        hdr.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        JPanel bar = new JPanel(); bar.setBackground(Theme.ORANGE); bar.setPreferredSize(new Dimension(4, 22));
        formTitleLbl = new JLabel("  Record Payment");
        formTitleLbl.setFont(Theme.FONT_LG); formTitleLbl.setForeground(Theme.TEXT_PRI);
        hdr.add(bar); hdr.add(formTitleLbl);
        card.add(hdr); card.add(Box.createVerticalStrut(20));

        fMember    = Theme.field("Member name or ID");
        fAmount    = Theme.field("e.g. ₱1,500");
        fDate      = Theme.field("YYYY-MM-DD");
        fReference = Theme.field("e.g. REF-20240001");
        fPlan      = Theme.combo("Monthly", "Quarterly", "Annual", "Walk-in");
        fMethod    = Theme.combo("Cash", "GCash", "Maya", "Bank Transfer", "Card");
        fStatus    = Theme.combo("Paid", "Pending", "Overdue", "Refunded");

        card.add(Theme.formRow("Member", fMember));            card.add(gap());
        card.add(twoCol("Amount", fAmount, "Date", fDate));    card.add(gap());
        card.add(Theme.formRow("Plan", fPlan));                card.add(gap());
        card.add(twoCol("Method", fMethod, "Status", fStatus)); card.add(gap());
        card.add(Theme.formRow("Reference No.", fReference));  card.add(Box.createVerticalStrut(16));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.setBackground(Theme.BG_CARD); btnRow.setAlignmentX(LEFT_ALIGNMENT);
        btnRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        JButton save  = Theme.primaryBtn("Record Payment");
        JButton clear = Theme.ghostBtn("Clear");
        save.addActionListener(e -> savePayment());
        clear.addActionListener(e -> clearForm());
        btnRow.add(save); btnRow.add(clear);
        card.add(btnRow);
        return card;
    }

    private JPanel buildTableCard() {
        JPanel card = Theme.cardWithTitle("Payment Records");

        // Filter toolbar
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        toolbar.setBackground(Theme.BG_PANEL);
        toolbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER));

        JComboBox<String> filterStatus = Theme.combo("All", "Paid", "Pending", "Overdue", "Refunded");
        filterStatus.setPreferredSize(new Dimension(120, 30));
        filterStatus.addActionListener(e -> filterByStatus((String) filterStatus.getSelectedItem()));

        JComboBox<String> filterMethod = Theme.combo("All Methods", "Cash", "GCash", "Maya", "Bank Transfer", "Card");
        filterMethod.setPreferredSize(new Dimension(130, 30));
        filterMethod.addActionListener(e -> filterByMethod((String) filterMethod.getSelectedItem()));

        JButton delBtn = Theme.dangerBtn("Delete Selected");
        delBtn.addActionListener(e -> deleteSelected());

        toolbar.add(new JLabel("Status:") {{ setForeground(Theme.TEXT_SEC); setFont(Theme.FONT_SM); }});
        toolbar.add(filterStatus);
        toolbar.add(new JLabel("Method:") {{ setForeground(Theme.TEXT_SEC); setFont(Theme.FONT_SM); }});
        toolbar.add(filterMethod);
        toolbar.add(Box.createHorizontalStrut(4));
        toolbar.add(delBtn);

        Component north = card.getComponent(0);
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Theme.BG_PANEL);
        top.add((Component) north, BorderLayout.NORTH);
        top.add(toolbar, BorderLayout.SOUTH);
        

        String[] cols = {"ID", "Member", "Amount", "Date", "Plan", "Method", "Reference", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        Theme.styleTable(table);
        table.setDefaultRenderer(Object.class, altRowRenderer());
        table.getColumnModel().getColumn(4).setCellRenderer(Theme.accentRenderer());
        table.getColumnModel().getColumn(7).setCellRenderer(Theme.statusRenderer("Paid","Overdue","Pending"));
        table.getColumnModel().getColumn(0).setMaxWidth(50);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) loadRow(row);
            }
        });
        card.add(Theme.scroll(table), BorderLayout.CENTER);

        // Revenue summary bar
        JPanel summaryBar = buildSummaryBar();
        card.add(summaryBar, BorderLayout.SOUTH);
        tableModel.addTableModelListener(e -> refreshSummary(summaryBar));
        return card;
    }

    private JPanel buildSummaryBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 24, 7));
        bar.setBackground(Theme.BG_PANEL);
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER));
        refreshSummary(bar);
        return bar;
    }

    private void refreshSummary(JPanel bar) {
        bar.removeAll();
        int paid = 0, pending = 0, overdue = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++) {
            String s = (String) tableModel.getValueAt(i, 7);
            if ("Paid".equals(s))    paid++;
            if ("Pending".equals(s)) pending++;
            if ("Overdue".equals(s)) overdue++;
        }
        addStat(bar, String.valueOf(paid),    "Paid",    Theme.GREEN);
        addStat(bar, String.valueOf(pending), "Pending", Theme.YELLOW);
        addStat(bar, String.valueOf(overdue), "Overdue", Theme.RED);
        bar.revalidate(); bar.repaint();
    }

    private void addStat(JPanel bar, String val, String lbl, Color color) {
        JPanel s = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        s.setBackground(Theme.BG_PANEL);
        JLabel v = new JLabel(val); v.setFont(Theme.FONT_SEMI); v.setForeground(color);
        JLabel l = new JLabel(lbl); l.setFont(Theme.FONT_SM);   l.setForeground(Theme.TEXT_HINT);
        s.add(v); s.add(l); bar.add(s);
    }

    private void savePayment() {
        String member = fMember.getText().trim();
        if (member.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Member is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Object[] row = {
            editingRow >= 0 ? tableModel.getValueAt(editingRow, 0) : tableModel.getRowCount() + 1,
            member, fAmount.getText(), fDate.getText(),
            fPlan.getSelectedItem(), fMethod.getSelectedItem(),
            fReference.getText(), fStatus.getSelectedItem()
        };
        if (editingRow >= 0) {
            for (int c = 0; c < row.length; c++) tableModel.setValueAt(row[c], editingRow, c);
            editingRow = -1; formTitleLbl.setText("  Record Payment");
        } else tableModel.addRow(row);
        clearForm();
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        if (JOptionPane.showConfirmDialog(this,
            "Delete this payment record?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            tableModel.removeRow(row);
            if (editingRow == row) { clearForm(); editingRow = -1; }
        }
    }

    private void loadRow(int row) {
        editingRow = row;
        formTitleLbl.setText("  Edit Payment");
        fMember.setText((String) tableModel.getValueAt(row, 1));
        fAmount.setText((String) tableModel.getValueAt(row, 2));
        fDate.setText((String) tableModel.getValueAt(row, 3));
        fPlan.setSelectedItem(tableModel.getValueAt(row, 4));
        fMethod.setSelectedItem(tableModel.getValueAt(row, 5));
        fReference.setText((String) tableModel.getValueAt(row, 6));
        fStatus.setSelectedItem(tableModel.getValueAt(row, 7));
    }

    private void filterByStatus(String s) {
        tableModel.setRowCount(0); loadSampleData();
        if (s == null || s.equals("All")) return;
        for (int i = tableModel.getRowCount() - 1; i >= 0; i--)
            if (!tableModel.getValueAt(i, 7).equals(s)) tableModel.removeRow(i);
    }

    private void filterByMethod(String m) {
        tableModel.setRowCount(0); loadSampleData();
        if (m == null || m.equals("All Methods")) return;
        for (int i = tableModel.getRowCount() - 1; i >= 0; i--)
            if (!tableModel.getValueAt(i, 5).equals(m)) tableModel.removeRow(i);
    }

    private void clearForm() {
        fMember.setText(""); fAmount.setText(""); fDate.setText(""); fReference.setText("");
        fPlan.setSelectedIndex(0); fMethod.setSelectedIndex(0); fStatus.setSelectedIndex(0);
        editingRow = -1; formTitleLbl.setText("  Record Payment");
    }

    private void loadSampleData() {
        if (tableModel.getRowCount() > 0) return;
        Object[][] data = {
            {"1","Ivan Reyes",    "₱1,500","2026-03-18","Monthly",  "Cash",          "REF-001","Paid"},
            {"2","Maria Santos",  "₱4,000","2026-03-10","Quarterly","GCash",          "REF-002","Paid"},
            {"3","Juan dela Cruz","₱1,500","2026-02-28","Monthly",  "Cash",          "REF-003","Overdue"},
            {"4","Ana Lim",       "₱14,000","2026-01-15","Annual",  "Bank Transfer", "REF-004","Paid"},
            {"5","Marco Buenaventura","₱1,500","2026-03-01","Monthly","Maya",        "REF-005","Pending"},
        };
        for (Object[] r : data) tableModel.addRow(r);
    }

    private DefaultTableCellRenderer altRowRenderer() {
        return new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                l.setForeground(Theme.TEXT_PRI); l.setOpaque(true);
                l.setBorder(new EmptyBorder(0, 14, 0, 14));
                l.setBackground(sel ? Theme.ORANGE_DIM : r % 2 == 0 ? Theme.BG_CARD : Theme.BG_ROW_ALT);
                return l;
            }
        };
    }

    private JPanel twoCol(String l1, JComponent f1, String l2, JComponent f2) {
        JPanel p = new JPanel(new GridLayout(1, 2, 10, 0));
        p.setBackground(Theme.BG_CARD); p.setAlignmentX(LEFT_ALIGNMENT);
        p.setMaximumSize(new Dimension(Integer.MAX_VALUE, 62));
        p.add(Theme.formRow(l1, f1)); p.add(Theme.formRow(l2, f2));
        return p;
    }

    private Component gap() { return Box.createVerticalStrut(10); }
}
