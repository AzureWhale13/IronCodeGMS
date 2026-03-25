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

public class PlansPanel extends JPanel {

    private DefaultTableModel tableModel;
    private JTable table;
    private JLabel formTitleLbl;
    private int editingRow = -1;

    private JTextField fName, fDuration, fPrice, fBenefits, fMaxMembers;
    private JComboBox<String> fType, fStatus;

    public PlansPanel() {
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
        hdr.setBackground(Theme.BG_CARD);
        hdr.setAlignmentX(LEFT_ALIGNMENT);
        hdr.setMaximumSize(new Dimension(Integer.MAX_VALUE, 30));
        JPanel bar = new JPanel(); bar.setBackground(Theme.ORANGE); bar.setPreferredSize(new Dimension(4, 22));
        formTitleLbl = new JLabel("  Add Plan");
        formTitleLbl.setFont(Theme.FONT_LG); formTitleLbl.setForeground(Theme.TEXT_PRI);
        hdr.add(bar); hdr.add(formTitleLbl);
        card.add(hdr); card.add(Box.createVerticalStrut(20));

        fName       = Theme.field("e.g. Monthly Premium");
        fDuration   = Theme.field("e.g. 30 days");
        fPrice      = Theme.field("e.g. ₱1,500");
        fBenefits   = Theme.field("e.g. Full gym access");
        fMaxMembers = Theme.field("e.g. 100");
        fType       = Theme.combo("Regular", "Premium", "Student", "Senior");
        fStatus     = Theme.combo("Active", "Inactive", "Archived");

        card.add(Theme.formRow("Plan Name", fName));          card.add(gap());
        card.add(twoCol("Duration", fDuration, "Price", fPrice)); card.add(gap());
        card.add(Theme.formRow("Benefits", fBenefits));        card.add(gap());
        card.add(twoCol("Type", fType, "Max Members", fMaxMembers)); card.add(gap());
        card.add(Theme.formRow("Status", fStatus));            card.add(Box.createVerticalStrut(16));

        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        btnRow.setBackground(Theme.BG_CARD); btnRow.setAlignmentX(LEFT_ALIGNMENT);
        btnRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 46));
        JButton save = Theme.primaryBtn("Save Plan");
        JButton clear = Theme.ghostBtn("Clear");
        save.addActionListener(e -> savePlan());
        clear.addActionListener(e -> clearForm());
        btnRow.add(save); btnRow.add(clear);
        card.add(btnRow);
        return card;
    }

    private JPanel buildTableCard() {
        JPanel card = Theme.cardWithTitle("Membership Plans");

        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 8, 8));
        toolbar.setBackground(Theme.BG_PANEL);
        toolbar.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER));
        JButton delBtn = Theme.dangerBtn("Delete Selected");
        delBtn.addActionListener(e -> deleteSelected());
        toolbar.add(delBtn);
        
        Component north = card.getComponent(0);
        JPanel top = new JPanel(new BorderLayout());
        top.setBackground(Theme.BG_PANEL);
        top.add((Component) north, BorderLayout.NORTH);
        top.add(toolbar, BorderLayout.SOUTH);
        

        String[] cols = {"ID", "Plan Name", "Duration", "Price", "Benefits", "Type", "Max Members", "Status"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        Theme.styleTable(table);
        table.setDefaultRenderer(Object.class, altRowRenderer());
        table.getColumnModel().getColumn(5).setCellRenderer(Theme.accentRenderer());
        table.getColumnModel().getColumn(7).setCellRenderer(Theme.statusRenderer("Active","Inactive","Archived"));
        table.getColumnModel().getColumn(0).setMaxWidth(50);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row >= 0) loadRow(row);
            }
        });
        card.add(Theme.scroll(table), BorderLayout.CENTER);

        // Summary bar
        JPanel summary = buildSummaryBar();
        card.add(summary, BorderLayout.SOUTH);
        tableModel.addTableModelListener(e -> refreshSummary(summary));
        return card;
    }

    private JPanel buildSummaryBar() {
        JPanel bar = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 7));
        bar.setBackground(Theme.BG_PANEL);
        bar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER));
        refreshSummary(bar);
        return bar;
    }

    private void refreshSummary(JPanel bar) {
        bar.removeAll();
        int active = 0;
        for (int i = 0; i < tableModel.getRowCount(); i++)
            if ("Active".equals(tableModel.getValueAt(i, 7))) active++;
        addStat(bar, String.valueOf(tableModel.getRowCount()), "Total Plans");
        addStat(bar, String.valueOf(active), "Active");
        bar.revalidate(); bar.repaint();
    }

    private void addStat(JPanel bar, String val, String lbl) {
        JPanel s = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        s.setBackground(Theme.BG_PANEL);
        JLabel v = new JLabel(val); v.setFont(Theme.FONT_SEMI); v.setForeground(Theme.ORANGE);
        JLabel l = new JLabel(lbl); l.setFont(Theme.FONT_SM); l.setForeground(Theme.TEXT_HINT);
        s.add(v); s.add(l);
        bar.add(s);
    }

    private void savePlan() {
        String name = fName.getText().trim();
        if (name.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Plan name is required.", "Validation", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Object[] row = {
            editingRow >= 0 ? tableModel.getValueAt(editingRow, 0) : tableModel.getRowCount() + 1,
            name, fDuration.getText(), fPrice.getText(),
            fBenefits.getText(), fType.getSelectedItem(),
            fMaxMembers.getText(), fStatus.getSelectedItem()
        };
        if (editingRow >= 0) {
            for (int c = 0; c < row.length; c++) tableModel.setValueAt(row[c], editingRow, c);
            editingRow = -1; formTitleLbl.setText("  Add Plan");
        } else tableModel.addRow(row);
        clearForm();
    }

    private void deleteSelected() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        if (JOptionPane.showConfirmDialog(this,
            "Delete plan \"" + tableModel.getValueAt(row, 1) + "\"?",
            "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
            tableModel.removeRow(row);
            if (editingRow == row) { clearForm(); editingRow = -1; }
        }
    }

    private void loadRow(int row) {
        editingRow = row;
        formTitleLbl.setText("  Edit Plan");
        fName.setText((String) tableModel.getValueAt(row, 1));
        fDuration.setText((String) tableModel.getValueAt(row, 2));
        fPrice.setText((String) tableModel.getValueAt(row, 3));
        fBenefits.setText((String) tableModel.getValueAt(row, 4));
        fType.setSelectedItem(tableModel.getValueAt(row, 5));
        fMaxMembers.setText((String) tableModel.getValueAt(row, 6));
        fStatus.setSelectedItem(tableModel.getValueAt(row, 7));
    }

    private void clearForm() {
        fName.setText(""); fDuration.setText(""); fPrice.setText("");
        fBenefits.setText(""); fMaxMembers.setText("");
        fType.setSelectedIndex(0); fStatus.setSelectedIndex(0);
        editingRow = -1; formTitleLbl.setText("  Add Plan");
    }

    private void loadSampleData() {
        Object[][] data = {
            {"1","Monthly Regular","30 days","₱1,500","Full gym access","Regular","100","Active"},
            {"2","Monthly Premium","30 days","₱2,200","Gym + locker + towel","Premium","50","Active"},
            {"3","Quarterly","90 days","₱4,000","Full access + 1 PT session","Regular","80","Active"},
            {"4","Annual","365 days","₱14,000","Full access + personal trainer","Premium","30","Active"},
            {"5","Student Monthly","30 days","₱900","Basic gym access (school ID required)","Student","40","Active"},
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
