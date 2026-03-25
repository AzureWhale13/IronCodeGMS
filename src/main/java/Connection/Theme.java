/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Connection;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.plaf.basic.*;
import java.awt.*;
import java.awt.event.*;

public class Theme {

    // ── Palette ────────────────────────────────────────────────────────────
    public static final Color BG_DEEP    = new Color(18, 20, 24);
    public static final Color BG_PANEL   = new Color(26, 29, 35);
    public static final Color BG_CARD    = new Color(32, 36, 44);
    public static final Color BG_INPUT   = new Color(22, 25, 31);
    public static final Color BG_ROW_ALT = new Color(29, 33, 40);

    public static final Color ORANGE     = new Color(255, 107, 30);
    public static final Color ORANGE_DIM = new Color(255, 107, 30, 40);
    public static final Color ORANGE_MID = new Color(255, 107, 30, 120);

    public static final Color SLATE      = new Color(94, 107, 128);
    public static final Color BORDER     = new Color(255, 255, 255, 20);
    public static final Color BORDER_ACC = new Color(255, 107, 30, 80);

    public static final Color TEXT_PRI   = new Color(228, 232, 240);
    public static final Color TEXT_SEC   = new Color(148, 158, 178);
    public static final Color TEXT_HINT  = new Color(90, 100, 118);

    public static final Color GREEN      = new Color(52, 211, 153);
    public static final Color RED        = new Color(248, 81, 73);
    public static final Color YELLOW     = new Color(251, 191, 36);
    public static final Color BLUE       = new Color(96, 165, 250);

    // ── Fonts ──────────────────────────────────────────────────────────────
    public static final Font FONT_TINY   = new Font("Segoe UI", Font.PLAIN, 11);
    public static final Font FONT_SM     = new Font("Segoe UI", Font.PLAIN, 12);
    public static final Font FONT_MD     = new Font("Segoe UI", Font.PLAIN, 13);
    public static final Font FONT_SEMI   = new Font("Segoe UI", Font.BOLD, 13);
    public static final Font FONT_LG     = new Font("Segoe UI", Font.BOLD, 15);
    public static final Font FONT_XL     = new Font("Segoe UI", Font.BOLD, 22);
    public static final Font FONT_STAT   = new Font("Segoe UI", Font.BOLD, 28);

    // ── Global UI Defaults ─────────────────────────────────────────────────
    public static void applyGlobal() {
        UIManager.put("Panel.background", BG_PANEL);
        UIManager.put("Label.foreground", TEXT_PRI);
        UIManager.put("Label.font", FONT_MD);
        UIManager.put("OptionPane.background", BG_CARD);
        UIManager.put("OptionPane.messageForeground", TEXT_PRI);
        UIManager.put("Button.focus", new Color(0,0,0,0));
        UIManager.put("Table.background", BG_CARD);
        UIManager.put("Table.foreground", TEXT_PRI);
        UIManager.put("Table.font", FONT_MD);
        UIManager.put("Table.gridColor", BORDER);
        UIManager.put("Table.selectionBackground", ORANGE_DIM);
        UIManager.put("Table.selectionForeground", TEXT_PRI);
        UIManager.put("TableHeader.background", BG_PANEL);
        UIManager.put("TableHeader.foreground", TEXT_SEC);
        UIManager.put("TableHeader.font", new Font("Segoe UI", Font.BOLD, 11));
        UIManager.put("ScrollPane.background", BG_CARD);
        UIManager.put("ScrollBar.width", 7);
    }

    // ── Styled Text Field ──────────────────────────────────────────────────
    public static JTextField field(String placeholder) {
        JTextField f = new JTextField();
        f.setFont(FONT_MD);
        f.setForeground(TEXT_PRI);
        f.setBackground(BG_INPUT);
        f.setCaretColor(ORANGE);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            BorderFactory.createEmptyBorder(7, 11, 7, 11)));
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        return f;
    }

    // ── Styled Combo Box ───────────────────────────────────────────────────
    public static JComboBox<String> combo(String... items) {
        JComboBox<String> cb = new JComboBox<>(items);
        cb.setBackground(BG_INPUT);
        cb.setForeground(TEXT_PRI);
        cb.setFont(FONT_MD);
        cb.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cb.setBorder(BorderFactory.createLineBorder(BORDER, 1, true));
        cb.setRenderer(new DefaultListCellRenderer() {
            public Component getListCellRendererComponent(JList<?> list, Object value,
                    int idx, boolean sel, boolean focus) {
                JLabel l = (JLabel) super.getListCellRendererComponent(list, value, idx, sel, focus);
                l.setBackground(sel ? ORANGE : BG_INPUT);
                l.setForeground(sel ? Color.WHITE : TEXT_PRI);
                l.setBorder(new EmptyBorder(5, 11, 5, 11));
                return l;
            }
        });
        return cb;
    }

    // ── Orange Primary Button ──────────────────────────────────────────────
    public static JButton primaryBtn(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                Color c = getModel().isPressed() ? ORANGE.darker()
                        : getModel().isRollover() ? new Color(255, 130, 60) : ORANGE;
                g2.setColor(c);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_SEMI);
        btn.setForeground(Color.WHITE);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setOpaque(false);
        btn.setBorder(new EmptyBorder(9, 20, 9, 20));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ── Ghost/Secondary Button ─────────────────────────────────────────────
    public static JButton ghostBtn(String text) {
        JButton btn = new JButton(text) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (getModel().isRollover()) {
                    g2.setColor(BG_INPUT);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(FONT_MD);
        btn.setForeground(TEXT_SEC);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1, true),
            new EmptyBorder(7, 16, 7, 16)));
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // ── Danger Ghost Button ────────────────────────────────────────────────
    public static JButton dangerBtn(String text) {
        JButton btn = ghostBtn(text);
        btn.setForeground(RED);
        return btn;
    }

    // ── Card Panel ─────────────────────────────────────────────────────────
    public static JPanel card() {
        JPanel p = new JPanel();
        p.setBackground(BG_CARD);
        p.setBorder(BorderFactory.createLineBorder(BORDER, 1, true));
        return p;
    }

    // ── Card with Header Title ─────────────────────────────────────────────
    public static JPanel cardWithTitle(String title) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(BG_CARD);
        card.setBorder(BorderFactory.createLineBorder(BORDER, 1, true));

        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 16, 11));
        header.setBackground(BG_PANEL);
        header.setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));

        // Orange accent bar on left
        JPanel accent = new JPanel();
        accent.setBackground(ORANGE);
        accent.setPreferredSize(new Dimension(3, 18));

        JLabel lbl = new JLabel(title);
        lbl.setFont(FONT_LG);
        lbl.setForeground(TEXT_PRI);
        header.add(accent);
        header.add(lbl);
        card.add(header, BorderLayout.NORTH);
        return card;
    }

    // ── Section Label ──────────────────────────────────────────────────────
    public static JLabel sectionLabel(String text) {
        JLabel l = new JLabel(text.toUpperCase());
        l.setFont(new Font("Segoe UI", Font.BOLD, 10));
        l.setForeground(ORANGE);
        l.setBorder(new EmptyBorder(0, 0, 4, 0));
        return l;
    }

    // ── Form Row (label + field stacked) ──────────────────────────────────
    public static JPanel formRow(String labelText, JComponent field) {
        JPanel row = new JPanel();
        row.setBackground(BG_CARD);
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setAlignmentX(Component.LEFT_ALIGNMENT);
        row.setMaximumSize(new Dimension(Integer.MAX_VALUE, 62));

        JLabel lbl = new JLabel(labelText);
        lbl.setFont(FONT_SM);
        lbl.setForeground(TEXT_SEC);
        lbl.setAlignmentX(Component.LEFT_ALIGNMENT);

        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));

        row.add(lbl);
        row.add(Box.createVerticalStrut(4));
        row.add(field);
        return row;
    }

    // ── Styled Scroll Pane ─────────────────────────────────────────────────
    public static JScrollPane scroll(JTable table) {
        JScrollPane sp = new JScrollPane(table);
        sp.setBorder(null);
        sp.setBackground(BG_CARD);
        sp.getViewport().setBackground(BG_CARD);
        sp.getVerticalScrollBar().setBackground(BG_PANEL);
        sp.getVerticalScrollBar().setUI(new BasicScrollBarUI() {
            protected void configureScrollBarColors() {
                thumbColor = SLATE;
                trackColor = BG_PANEL;
            }
            protected JButton createDecreaseButton(int o) { return zeroBtn(); }
            protected JButton createIncreaseButton(int o) { return zeroBtn(); }
            JButton zeroBtn() {
                JButton b = new JButton();
                b.setPreferredSize(new Dimension(0, 0));
                return b;
            }
        });
        return sp;
    }

    // ── Style Table ────────────────────────────────────────────────────────
    public static void styleTable(javax.swing.JTable t) {
        t.setBackground(BG_CARD);
        t.setForeground(TEXT_PRI);
        t.setFont(FONT_MD);
        t.setRowHeight(42);
        t.setShowVerticalLines(false);
        t.setGridColor(BORDER);
        t.setSelectionBackground(ORANGE_DIM);
        t.setSelectionForeground(TEXT_PRI);
        t.setIntercellSpacing(new Dimension(0, 0));
        t.setBorder(null);
        t.getTableHeader().setBackground(BG_PANEL);
        t.getTableHeader().setForeground(TEXT_SEC);
        t.getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 11));
        t.getTableHeader().setBorder(BorderFactory.createMatteBorder(0, 0, 1, 0, BORDER));
        ((javax.swing.table.DefaultTableCellRenderer) t.getTableHeader().getDefaultRenderer())
            .setHorizontalAlignment(JLabel.LEFT);
    }

    // ── Status Badge Renderer ──────────────────────────────────────────────
    public static javax.swing.table.TableCellRenderer statusRenderer(
            String green, String red, String yellow) {
        return new javax.swing.table.DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable tbl, Object v,
                    boolean sel, boolean foc, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(tbl, v, sel, foc, r, c);
                String s = v == null ? "" : v.toString();
                Color bg = BG_CARD, fg = TEXT_SEC;
                if (s.equals(green))  { bg = new Color(52, 211, 153, 30);  fg = GREEN; }
                else if (s.equals(red))    { bg = new Color(248, 81, 73, 30);   fg = RED; }
                else if (s.equals(yellow)) { bg = new Color(251, 191, 36, 30);  fg = YELLOW; }
                l.setBackground(sel ? ORANGE_DIM : bg);
                l.setForeground(fg);
                l.setOpaque(true);
                l.setBorder(new EmptyBorder(0, 14, 0, 14));
                return l;
            }
        };
    }

    // ── Orange Accent Renderer (for plan column etc.) ──────────────────────
    public static javax.swing.table.TableCellRenderer accentRenderer() {
        return new javax.swing.table.DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable tbl, Object v,
                    boolean sel, boolean foc, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(tbl, v, sel, foc, r, c);
                l.setBackground(sel ? ORANGE_DIM : new Color(255, 107, 30, 22));
                l.setForeground(ORANGE);
                l.setOpaque(true);
                l.setBorder(new EmptyBorder(0, 14, 0, 14));
                return l;
            }
        };
    }

    // ── Avatar Circle ──────────────────────────────────────────────────────
    public static JPanel avatar(String initials, Color color) {
        JPanel av = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(color);
                g2.fillOval(0, 0, getWidth(), getHeight());
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Segoe UI", Font.BOLD, 11));
                FontMetrics fm = g2.getFontMetrics();
                int x = (getWidth() - fm.stringWidth(initials)) / 2;
                int y = (getHeight() + fm.getAscent() - fm.getDescent()) / 2;
                g2.drawString(initials, x, y);
                g2.dispose();
            }
        };
        av.setPreferredSize(new Dimension(32, 32));
        av.setOpaque(false);
        return av;
    }
}
