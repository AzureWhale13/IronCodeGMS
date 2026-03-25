/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Connection;

/**
 *
 * @author jerik
 */
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class MainDashboard extends JFrame {

    private CardLayout cardLayout;
    private JPanel contentPanel;
    private JLabel pageTitleLabel;

    public MainDashboard() {
        setTitle("IronCore GMS — Gym Management System");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1280, 800);
        setMinimumSize(new Dimension(1060, 660));
        setLocationRelativeTo(null);
        getContentPane().setBackground(Theme.BG_DEEP);
        setLayout(new BorderLayout());

        Theme.applyGlobal();

        add(buildSidebar(), BorderLayout.WEST);
        add(buildMainArea(), BorderLayout.CENTER);

        setVisible(true);
    }

    // ── Sidebar ───────────────────────────────────────────────────────────────
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel(new BorderLayout());
        sidebar.setBackground(Theme.BG_PANEL);
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBorder(BorderFactory.createMatteBorder(0, 0, 0, 1, Theme.BORDER));

        // Logo
        JPanel logo = new JPanel();
        logo.setBackground(Theme.BG_PANEL);
        logo.setLayout(new BoxLayout(logo, BoxLayout.Y_AXIS));
        logo.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
            new EmptyBorder(22, 20, 18, 20)));

        // Orange bar + title in one row
        JPanel logoRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 0, 0));
        logoRow.setBackground(Theme.BG_PANEL);
        logoRow.setAlignmentX(LEFT_ALIGNMENT);
        JPanel logoBar = new JPanel();
        logoBar.setBackground(Theme.ORANGE);
        logoBar.setPreferredSize(new Dimension(4, 24));
        JLabel logoName = new JLabel("  IronCore GMS");
        logoName.setFont(new Font("Segoe UI", Font.BOLD, 17));
        logoName.setForeground(Theme.TEXT_PRI);
        logoRow.add(logoBar); logoRow.add(logoName);

        JLabel logoSub = new JLabel("Gym Management System");
        logoSub.setFont(Theme.FONT_SM);
        logoSub.setForeground(Theme.TEXT_HINT);
        logoSub.setAlignmentX(LEFT_ALIGNMENT);
        logoSub.setBorder(new EmptyBorder(4, 4, 0, 0));

        logo.add(logoRow);
        logo.add(logoSub);
        sidebar.add(logo, BorderLayout.NORTH);

        // Nav
        JPanel nav = new JPanel();
        nav.setBackground(Theme.BG_PANEL);
        nav.setLayout(new BoxLayout(nav, BoxLayout.Y_AXIS));
        nav.setBorder(new EmptyBorder(14, 10, 14, 10));

        // Section header
        JLabel mainLabel = Theme.sectionLabel("Main Menu");
        mainLabel.setAlignmentX(LEFT_ALIGNMENT);
        mainLabel.setBorder(new EmptyBorder(4, 10, 8, 0));
        nav.add(mainLabel);

        String[][] items = {
            {"⬡", "Dashboard"},
            {"◈", "Members"},
            {"◉", "Trainers"},
            {"◇", "Plans"},
            {"▣", "Payments"},
            {"◎", "Attendance"},
        };

        ButtonGroup group = new ButtonGroup();
        JToggleButton[] navBtns = new JToggleButton[items.length];

        for (int i = 0; i < items.length; i++) {
            navBtns[i] = createNavBtn(items[i][0], items[i][1]);
            final String page = items[i][1];
            final JToggleButton btn = navBtns[i];
            btn.addActionListener(e -> {
                cardLayout.show(contentPanel, page);
                pageTitleLabel.setText(page);
            });
            group.add(navBtns[i]);
            nav.add(navBtns[i]);
            nav.add(Box.createVerticalStrut(2));
        }
        navBtns[0].setSelected(true);

        JScrollPane navScroll = new JScrollPane(nav);
        navScroll.setBorder(null);
        navScroll.setBackground(Theme.BG_PANEL);
        navScroll.getViewport().setBackground(Theme.BG_PANEL);
        navScroll.getVerticalScrollBar().setPreferredSize(new Dimension(0, 0));
        sidebar.add(navScroll, BorderLayout.CENTER);

        // Footer
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 10));
        footer.setBackground(Theme.BG_PANEL);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, Theme.BORDER));
        footer.add(Theme.avatar("AD", Theme.ORANGE));
        JPanel uInfo = new JPanel();
        uInfo.setBackground(Theme.BG_PANEL);
        uInfo.setLayout(new BoxLayout(uInfo, BoxLayout.Y_AXIS));
        JLabel uName = new JLabel("Administrator");
        uName.setFont(Theme.FONT_SEMI); uName.setForeground(Theme.TEXT_PRI);
        JLabel uRole = new JLabel("System Admin");
        uRole.setFont(Theme.FONT_SM); uRole.setForeground(Theme.TEXT_HINT);
        uInfo.add(uName); uInfo.add(uRole);
        footer.add(uInfo);
        sidebar.add(footer, BorderLayout.SOUTH);

        return sidebar;
    }

    private JToggleButton createNavBtn(String icon, String label) {
        JToggleButton btn = new JToggleButton(icon + "   " + label) {
            @Override protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                if (isSelected()) {
                    g2.setColor(Theme.ORANGE_DIM);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                    // Left accent bar
                    g2.setColor(Theme.ORANGE);
                    g2.fillRoundRect(0, 6, 3, getHeight() - 12, 3, 3);
                } else if (getModel().isRollover()) {
                    g2.setColor(Theme.BG_INPUT);
                    g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                }
                g2.dispose();
                super.paintComponent(g);
            }
        };
        btn.setFont(Theme.FONT_MD);
        btn.setForeground(Theme.TEXT_SEC);
        btn.setBackground(new Color(0, 0, 0, 0));
        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new EmptyBorder(10, 14, 10, 14));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addChangeListener(e -> btn.setForeground(btn.isSelected() ? Theme.ORANGE : Theme.TEXT_SEC));
        return btn;
    }

    // ── Main Area ─────────────────────────────────────────────────────────────
    private JPanel buildMainArea() {
        JPanel main = new JPanel(new BorderLayout());
        main.setBackground(Theme.BG_DEEP);

        // Topbar
        JPanel topbar = new JPanel(new BorderLayout());
        topbar.setBackground(Theme.BG_PANEL);
        topbar.setPreferredSize(new Dimension(0, 58));
        topbar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0, 0, 1, 0, Theme.BORDER),
            new EmptyBorder(0, 24, 0, 24)));

        pageTitleLabel = new JLabel("Dashboard");
        pageTitleLabel.setFont(Theme.FONT_XL);
        pageTitleLabel.setForeground(Theme.TEXT_PRI);

        JPanel rightTools = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 0));
        rightTools.setBackground(Theme.BG_PANEL);

        // Search bar
        JTextField searchField = new JTextField("Search...");
        searchField.setPreferredSize(new Dimension(210, 34));
        searchField.setFont(Theme.FONT_MD);
        searchField.setForeground(Theme.TEXT_HINT);
        searchField.setBackground(Theme.BG_INPUT);
        searchField.setCaretColor(Theme.ORANGE);
        searchField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1, true),
            BorderFactory.createEmptyBorder(6, 12, 6, 12)));
        searchField.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                if (searchField.getText().equals("Search...")) { searchField.setText(""); searchField.setForeground(Theme.TEXT_PRI); }
            }
            public void focusLost(FocusEvent e) {
                if (searchField.getText().isEmpty()) { searchField.setText("Search..."); searchField.setForeground(Theme.TEXT_HINT); }
            }
        });

        // Date label
        JLabel dateLbl = new JLabel(java.time.LocalDate.now().format(
            java.time.format.DateTimeFormatter.ofPattern("MMM dd, yyyy")));
        dateLbl.setFont(Theme.FONT_SM); dateLbl.setForeground(Theme.TEXT_HINT);

        rightTools.add(dateLbl);
        rightTools.add(searchField);
        topbar.add(pageTitleLabel, BorderLayout.WEST);
        topbar.add(rightTools, BorderLayout.EAST);
        main.add(topbar, BorderLayout.NORTH);

        // Card panels
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
        contentPanel.setBackground(Theme.BG_DEEP);
        contentPanel.add(buildDashboardPanel(), "Dashboard");
        contentPanel.add(new MembersPanel(),    "Members");
        contentPanel.add(new TrainersPanel(),   "Trainers");
        contentPanel.add(new PlansPanel(),      "Plans");
        contentPanel.add(new PaymentsPanel(),   "Payments");
        contentPanel.add(new AttendancePanel(), "Attendance");
        main.add(contentPanel, BorderLayout.CENTER);

        return main;
    }

    // ── Dashboard Panel ───────────────────────────────────────────────────────
    private JPanel buildDashboardPanel() {
        JPanel outer = new JPanel();
        outer.setBackground(Theme.BG_DEEP);
        outer.setLayout(new BoxLayout(outer, BoxLayout.Y_AXIS));
        outer.setBorder(new EmptyBorder(24, 24, 24, 24));

        // ── Stat cards ────────────────────────────────────────────────────
        JPanel statsRow = new JPanel(new GridLayout(1, 4, 14, 0));
        statsRow.setBackground(Theme.BG_DEEP);
        statsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 112));
        statsRow.add(statCard("Total Members",  "248", "+12% this month",     Theme.ORANGE));
        statsRow.add(statCard("Active Today",   "67",  "+8 vs yesterday",     Theme.GREEN));
        statsRow.add(statCard("Revenue (Mar)",  "₱84,200", "-3% vs last month", Theme.RED));
        statsRow.add(statCard("Expiring Soon",  "11",  "Within 7 days",       Theme.YELLOW));
        outer.add(statsRow);
        outer.add(Box.createVerticalStrut(18));

        // ── Charts row ────────────────────────────────────────────────────
        JPanel chartsRow = new JPanel(new GridLayout(1, 2, 14, 0));
        chartsRow.setBackground(Theme.BG_DEEP);
        chartsRow.setMaximumSize(new Dimension(Integer.MAX_VALUE, 210));

        // Attendance bar chart
        JPanel attCard = Theme.cardWithTitle("Attendance This Week");
        attCard.add(new BarChart(
            new int[]{60, 80, 70, 90, 65, 75, 45},
            new String[]{"Mon","Tue","Wed","Thu","Fri","Sat","Sun"}
        ), BorderLayout.CENTER);
        chartsRow.add(attCard);

        // Plan distribution
        JPanel planCard = Theme.cardWithTitle("Plan Distribution");
        JPanel planBody = new JPanel();
        planBody.setBackground(Theme.BG_CARD);
        planBody.setLayout(new BoxLayout(planBody, BoxLayout.Y_AXIS));
        planBody.setBorder(new EmptyBorder(14, 18, 14, 18));
        planBody.add(progressRow("Monthly",   "142",  57, Theme.ORANGE));
        planBody.add(Box.createVerticalStrut(12));
        planBody.add(progressRow("Quarterly", "68",   27, Theme.BLUE));
        planBody.add(Box.createVerticalStrut(12));
        planBody.add(progressRow("Annual",    "38",   15, Theme.GREEN));
        planCard.add(planBody, BorderLayout.CENTER);
        chartsRow.add(planCard);

        outer.add(chartsRow);
        outer.add(Box.createVerticalStrut(18));

        // ── Recent members table ──────────────────────────────────────────
        JPanel tableCard = Theme.cardWithTitle("Recent Members");
        String[] cols = {"ID","Name","Plan","Contact","Join Date","Status"};
        Object[][] data = {
            {"#1","Ivan Reyes",    "Monthly",   "09171234567","2026-03-18","Active"},
            {"#2","Maria Santos",  "Quarterly", "09281234567","2026-03-10","Active"},
            {"#3","Juan dela Cruz","Monthly",   "09391234567","2026-02-28","Inactive"},
            {"#4","Ana Lim",       "Annual",    "09451234567","2026-01-15","Active"},
            {"#5","Marco Buenaventura","Monthly","09561234567","2026-02-01","Pending"},
        };
        javax.swing.table.DefaultTableModel dm = new javax.swing.table.DefaultTableModel(data, cols) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(dm);
        Theme.styleTable(table);
        table.setDefaultRenderer(Object.class, new javax.swing.table.DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int r, int c) {
                JLabel l = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, r, c);
                l.setForeground(Theme.TEXT_PRI); l.setOpaque(true);
                l.setBorder(new EmptyBorder(0, 14, 0, 14));
                l.setBackground(sel ? Theme.ORANGE_DIM : r % 2 == 0 ? Theme.BG_CARD : Theme.BG_ROW_ALT);
                return l;
            }
        });
        table.getColumnModel().getColumn(2).setCellRenderer(Theme.accentRenderer());
        table.getColumnModel().getColumn(5).setCellRenderer(Theme.statusRenderer("Active","Inactive","Pending"));
        tableCard.add(Theme.scroll(table), BorderLayout.CENTER);
        outer.add(tableCard);

        JScrollPane scroll = new JScrollPane(outer);
        scroll.setBorder(null); scroll.setBackground(Theme.BG_DEEP);
        scroll.getViewport().setBackground(Theme.BG_DEEP);
        scroll.getVerticalScrollBar().setPreferredSize(new Dimension(0, 0));

        JPanel wrap = new JPanel(new BorderLayout());
        wrap.setBackground(Theme.BG_DEEP);
        wrap.add(scroll);
        return wrap;
    }

    // ── Stat card ─────────────────────────────────────────────────────────────
    private JPanel statCard(String label, String value, String change, Color accent) {
        JPanel card = new JPanel() {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setColor(accent);
                g2.fillRect(0, 0, getWidth(), 3);
                g2.dispose();
            }
        };
        card.setBackground(Theme.BG_CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(Theme.BORDER, 1, true),
            new EmptyBorder(16, 18, 14, 18)));
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));

        JLabel lbl = new JLabel(label); lbl.setFont(Theme.FONT_SM); lbl.setForeground(Theme.TEXT_SEC);
        JLabel val = new JLabel(value); val.setFont(Theme.FONT_STAT); val.setForeground(Theme.TEXT_PRI);
        JLabel chg = new JLabel(change); chg.setFont(Theme.FONT_SM); chg.setForeground(accent);

        card.add(lbl);
        card.add(Box.createVerticalStrut(6));
        card.add(val);
        card.add(Box.createVerticalStrut(4));
        card.add(chg);
        return card;
    }

    // ── Progress row ──────────────────────────────────────────────────────────
    private JPanel progressRow(String label, String count, int pct, Color color) {
        JPanel row = new JPanel();
        row.setBackground(Theme.BG_CARD);
        row.setLayout(new BoxLayout(row, BoxLayout.Y_AXIS));
        row.setAlignmentX(LEFT_ALIGNMENT);

        JPanel info = new JPanel(new BorderLayout());
        info.setBackground(Theme.BG_CARD);
        JLabel lbl = new JLabel(label); lbl.setFont(Theme.FONT_SM); lbl.setForeground(Theme.TEXT_SEC);
        JLabel cnt = new JLabel(count + " members"); cnt.setFont(Theme.FONT_SM); cnt.setForeground(Theme.TEXT_PRI);
        info.add(lbl, BorderLayout.WEST); info.add(cnt, BorderLayout.EAST);
        row.add(info);
        row.add(Box.createVerticalStrut(5));

        JPanel track = new JPanel(null) {
            @Override protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Theme.BG_INPUT);
                g2.fillRoundRect(0, 0, getWidth(), 8, 4, 4);
                g2.setColor(color);
                g2.fillRoundRect(0, 0, (int)(getWidth() * pct / 100.0), 8, 4, 4);
                g2.dispose();
            }
        };
        track.setBackground(Theme.BG_CARD);
        track.setMaximumSize(new Dimension(Integer.MAX_VALUE, 8));
        track.setPreferredSize(new Dimension(0, 8));
        row.add(track);
        return row;
    }

    // ── Bar Chart ─────────────────────────────────────────────────────────────
    static class BarChart extends JPanel {
        int[] values; String[] labels;
        BarChart(int[] values, String[] labels) {
            this.values = values; this.labels = labels;
            setBackground(Theme.BG_CARD);
            setBorder(new EmptyBorder(12, 18, 14, 18));
        }
        @Override protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            int w = getWidth() - 36, h = getHeight() - 36;
            int n = values.length, barW = (w / n) - 8;
            int max = 100;
            for (int i = 0; i < n; i++) {
                int barH = (int)((values[i] / (float)max) * h);
                int x = 18 + i * (w / n) + 4, y = h - barH + 4;
                boolean hi = values[i] >= 80;
                g2.setColor(hi ? new Color(255, 107, 30, 180) : new Color(255, 107, 30, 70));
                g2.fillRoundRect(x, y, barW, barH, 4, 4);
                g2.setFont(new Font("Segoe UI", Font.PLAIN, 10));
                g2.setColor(Theme.TEXT_HINT);
                FontMetrics fm = g2.getFontMetrics();
                g2.drawString(labels[i], x + (barW - fm.stringWidth(labels[i])) / 2, h + 20);
            }
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainDashboard::new);
    }
}

