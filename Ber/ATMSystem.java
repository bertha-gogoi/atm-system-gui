package Ber;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

public class ATMSystem extends JFrame implements ActionListener {

    // ---------- THEME (Blue) ----------
    static final Color BLUE = new Color(0x1F, 0x3A, 0x5F);
    static final Color BLUE_DARK = new Color(0x14, 0x28, 0x45);
    static final Color BLUE_LIGHT = new Color(0x2E, 0x5C, 0x8A);
    static final Color SKY = new Color(0x4A, 0x90, 0xD9);
    static final Color SKY_HOVER = new Color(0x66, 0xA6, 0xE8);
    static final Color BG = new Color(0xF4, 0xF7, 0xFB);
    static final Color BG_DARK = new Color(0xE4, 0xEC, 0xF5);
    static final Color CARD = Color.WHITE;
    static final Color TEXT = new Color(0x1A, 0x1A, 0x1A);
    static final Color TEXT_MUTED = new Color(0x5A, 0x6B, 0x80);
    static final Color BORDER = new Color(0xD2, 0xDD, 0xEB);
    static final Color GREEN = new Color(0x1E, 0x84, 0x49);
    static final Color RED = new Color(0xB8, 0x28, 0x28);

    // ---------- STATE ----------
    String accountNumber = "1001";
    String accountPin = "1234";
    String accountName = "Alice";
    double balance = 5000.00;
    ArrayList<String> transactions = new ArrayList<>();

    // ---------- UI REFS ----------
    JLabel headerBalance;
    JLabel balanceValue;
    JLabel welcomeLabel;
    JTextField depositField;
    JTextField withdrawField;
    JTextArea statementArea;
    JTextField newPinField;
    JButton accountTab, transactionsTab, settingsTab;
    JPanel contentArea;
    CardLayout contentLayout;
    JButton activeTab;
    JButton depositBtn, withdrawBtn, refreshBtn, clearStatementBtn,
    changePinBtn, logoutBtn;

    public ATMSystem() {
        setTitle("ATM System");
        setSize(760, 680);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(BG);
        transactions.add(stamp() + " | Account opened with Rs. 5000.00");
        add(buildHeader(), BorderLayout.NORTH);
        JPanel main = new JPanel();
        main.setLayout(new BoxLayout(main, BoxLayout.Y_AXIS));
        main.setBackground(BG);
        main.add(buildWelcomeStrip());
        main.add(buildBalanceStrip());
        main.add(buildTabStrip());
        contentLayout = new CardLayout();
        contentArea = new JPanel(contentLayout);
        contentArea.setBackground(BG);
        contentArea.add(buildAccountTab(), "ACCOUNT");
        contentArea.add(buildTransactionsTab(), "TRANSACTIONS");
        contentArea.add(buildSettingsTab(), "SETTINGS");
        main.add(contentArea);
        add(main, BorderLayout.CENTER);
        activeTab = accountTab;
        setActiveTab(accountTab, "ACCOUNT");
        setVisible(true);
    }

    // ============================================================
    // HEADER
    // ============================================================
    private JPanel buildHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(BLUE);
        header.setBorder(new EmptyBorder(16, 28, 16, 28));
        JLabel brand = new JLabel("JAVA BANK");
        brand.setFont(new Font("Segoe UI", Font.BOLD, 22));
        brand.setForeground(Color.WHITE);
        JLabel tagline = new JLabel("ATM Services");
        tagline.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tagline.setForeground(new Color(0xC8, 0xDA, 0xF0));
        JPanel left = new JPanel(new GridLayout(2, 1));
        left.setBackground(BLUE);
        left.add(brand);
        left.add(tagline);
        headerBalance = new JLabel("Balance: Rs. 5000.00");
        headerBalance.setFont(new Font("Segoe UI", Font.BOLD, 13));
        headerBalance.setForeground(Color.WHITE);
        header.add(left, BorderLayout.WEST);
        header.add(headerBalance, BorderLayout.EAST);
        return header;
    }

    // ============================================================
    // WELCOME STRIP
    // ============================================================
    private JPanel buildWelcomeStrip() {
        JPanel strip = new JPanel(new BorderLayout());
        strip.setBackground(BG_DARK);
        strip.setBorder(new EmptyBorder(16, 40, 16, 40));
        strip.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        welcomeLabel = new JLabel("Welcome, " + accountName
            + " | Account No: " + accountNumber);
        welcomeLabel.setFont(new Font("Segoe UI", Font.BOLD, 15));
        welcomeLabel.setForeground(BLUE_DARK);
        JLabel sub = new JLabel("Select an option from the menu below");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        sub.setForeground(TEXT_MUTED);
        JPanel stack = new JPanel(new GridLayout(2, 1));
        stack.setBackground(BG_DARK);
        stack.add(welcomeLabel);
        stack.add(sub);
        strip.add(stack, BorderLayout.WEST);
        return strip;
    }

    // ============================================================
    // BALANCE STRIP
    // ============================================================
    private JPanel buildBalanceStrip() {
        JPanel strip = new JPanel(new BorderLayout());
        strip.setBackground(BLUE);
        strip.setBorder(new EmptyBorder(12, 40, 12, 40));
        strip.setMaximumSize(new Dimension(Integer.MAX_VALUE, 54));
        JLabel label = new JLabel("AVAILABLE BALANCE");
        label.setFont(new Font("Segoe UI", Font.BOLD, 12));
        label.setForeground(new Color(0xA8, 0xC4, 0xE0));
        balanceValue = new JLabel("Rs. 5000.00");
        balanceValue.setFont(new Font("Segoe UI", Font.BOLD, 20));
        balanceValue.setForeground(Color.WHITE);
        strip.add(label, BorderLayout.WEST);
        strip.add(balanceValue, BorderLayout.EAST);
        return strip;
    }

    // ============================================================
    // TAB STRIP
    // ============================================================
    private JPanel buildTabStrip() {
        JPanel wrap = new JPanel(new GridLayout(1, 3, 14, 0));
        wrap.setBackground(BG);
        wrap.setBorder(new EmptyBorder(16, 40, 16, 40));
        wrap.setMaximumSize(new Dimension(Integer.MAX_VALUE, 100));
        wrap.setPreferredSize(new Dimension(10, 100));
        accountTab = createAtmMenuButton("Account", "Deposit / Withdraw");
        transactionsTab = createAtmMenuButton("Transactions", "View history");
        settingsTab = createAtmMenuButton("Settings", "PIN & Session");
        accountTab.addActionListener(e -> setActiveTab(accountTab,
            "ACCOUNT"));
        transactionsTab.addActionListener(e -> setActiveTab(transactionsTab,
            "TRANSACTIONS"));
        settingsTab.addActionListener(e -> setActiveTab(settingsTab,
            "SETTINGS"));
        wrap.add(accountTab);
        wrap.add(transactionsTab);
        wrap.add(settingsTab);
        return wrap;
    }

    private JButton createAtmMenuButton(String title, String subtitle) {
        AtmMenuButton btn = new AtmMenuButton(title, subtitle);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(220, 68));
        return btn;
    }

    private void setActiveTab(JButton tab, String key) {
        activeTab = tab;
        JButton[] all = { accountTab, transactionsTab, settingsTab };
        for (JButton t : all) {
            AtmMenuButton amb = (AtmMenuButton) t;
            amb.setActive(t == tab);
            amb.repaint();
        }
        contentLayout.show(contentArea, key);
        if ("TRANSACTIONS".equals(key)) refreshStatement();
    }

    // ============================================================
    // TAB 1: ACCOUNT
    // ============================================================
    private JPanel buildAccountTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG);
        panel.setBorder(new EmptyBorder(10, 40, 25, 40));
        panel.add(sectionTitle("Account Operations"), BorderLayout.NORTH);
        JPanel row = new JPanel(new GridLayout(1, 2, 18, 0));
        row.setBackground(BG);
        row.add(buildOperationCard(
            "Deposit",
            "Add funds to your account",
            depositField = new JTextField(),
            depositBtn = createActionButton("Deposit", BLUE, SKY)
        ));
        row.add(buildOperationCard(
            "Withdraw",
            "Take cash from your account",
            withdrawField = new JTextField(),
            withdrawBtn = createActionButton("Withdraw", BLUE_DARK,
            BLUE_LIGHT)
        ));
        panel.add(row, BorderLayout.CENTER);
        return panel;
    }

    private JPanel buildOperationCard(String title, String sub,
        JTextField field, JButton button) {
        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(CARD);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(16, 18, 16, 18)
        ));
        JLabel t = new JLabel(title);
        t.setFont(new Font("Segoe UI", Font.BOLD, 15));
        t.setForeground(BLUE_DARK);
        t.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel s = new JLabel(sub);
        s.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        s.setForeground(TEXT_MUTED);
        s.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel amountLbl = new JLabel("AMOUNT (Rs.)");
        amountLbl.setFont(new Font("Segoe UI", Font.BOLD, 10));
        amountLbl.setForeground(TEXT_MUTED);
        amountLbl.setAlignmentX(Component.LEFT_ALIGNMENT);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        field.setForeground(TEXT);
        field.setBackground(BG);
        field.setCaretColor(BLUE_DARK);
        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(6, 10, 6, 10)
        ));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        field.setPreferredSize(new Dimension(200, 34));
        field.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        button.setPreferredSize(new Dimension(140, 34));
        card.add(t);
        card.add(Box.createVerticalStrut(3));
        card.add(s);
        card.add(Box.createVerticalStrut(12));
        card.add(amountLbl);
        card.add(Box.createVerticalStrut(4));
        card.add(field);
        card.add(Box.createVerticalStrut(12));
        card.add(button);
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 175));
        card.setPreferredSize(new Dimension(280, 175));
        return card;
    }

    // ============================================================
    // TAB 2: TRANSACTIONS
    // ============================================================
    private JPanel buildTransactionsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG);
        panel.setBorder(new EmptyBorder(10, 40, 25, 40));
        panel.add(sectionTitle("Transaction History"), BorderLayout.NORTH);
        statementArea = new JTextArea();
        statementArea.setEditable(false);
        statementArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        statementArea.setBackground(CARD);
        statementArea.setForeground(TEXT);
        statementArea.setBorder(new EmptyBorder(14, 16, 14, 16));
        JScrollPane scroll = new JScrollPane(statementArea);
        scroll.setBorder(BorderFactory.createLineBorder(BORDER, 1));
        scroll.getViewport().setBackground(CARD);
        panel.add(scroll, BorderLayout.CENTER);
        JPanel south = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10,
            12));
        south.setBackground(BG);
        refreshBtn = createActionButton("Refresh", BLUE, SKY);
        clearStatementBtn = createActionButton("Clear History",
            BLUE_DARK, BLUE_LIGHT);
        south.add(refreshBtn);
        south.add(clearStatementBtn);
        panel.add(south, BorderLayout.SOUTH);
        return panel;
    }

    // ============================================================
    // TAB 3: SETTINGS
    // ============================================================
    private JPanel buildSettingsTab() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG);
        panel.setBorder(new EmptyBorder(10, 40, 25, 40));
        panel.add(sectionTitle("Settings"), BorderLayout.NORTH);
        JPanel wrap = new JPanel();
        wrap.setLayout(new BoxLayout(wrap, BoxLayout.Y_AXIS));
        wrap.setBackground(BG);

        // Change PIN card
        JPanel pinCard = new JPanel(new BorderLayout());
        pinCard.setBackground(CARD);
        pinCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(16, 18, 16, 18)
        ));
        pinCard.setMaximumSize(new Dimension(Integer.MAX_VALUE,
            190));
        JLabel pinTitle = new JLabel("Change PIN");
        pinTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        pinTitle.setForeground(BLUE_DARK);
        JLabel pinSub = new JLabel("New PIN must be exactly 4 digits");
        pinSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        pinSub.setForeground(TEXT_MUTED);
        pinSub.setBorder(new EmptyBorder(2, 0, 10, 0));
        JPanel pinHeader = new JPanel(new GridLayout(2, 1));
        pinHeader.setBackground(CARD);
        pinHeader.add(pinTitle);
        pinHeader.add(pinSub);
        newPinField = new JTextField();
        newPinField.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        newPinField.setForeground(TEXT);
        newPinField.setBackground(BG);
        newPinField.setCaretColor(BLUE_DARK);
        newPinField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(6, 10, 6, 10)
        ));
        newPinField.setMaximumSize(new Dimension(Integer.MAX_VALUE,
            34));
        newPinField.setPreferredSize(new Dimension(200, 34));
        changePinBtn = createActionButton("Update PIN", BLUE, SKY);
        JPanel pinBody = new JPanel(new BorderLayout());
        pinBody.setBackground(CARD);
        pinBody.setBorder(new EmptyBorder(0, 0, 0, 0));
        pinBody.add(newPinField, BorderLayout.CENTER);
        JPanel pinFooter = new JPanel(new BorderLayout());
        pinFooter.setBackground(CARD);
        pinFooter.setBorder(new EmptyBorder(12, 0, 0, 0));
        pinFooter.add(changePinBtn, BorderLayout.WEST);
        pinCard.add(pinHeader, BorderLayout.NORTH);
        pinCard.add(pinBody, BorderLayout.CENTER);
        pinCard.add(pinFooter, BorderLayout.SOUTH);

        // Logout card
        JPanel logoutCard = new JPanel(new BorderLayout());
        logoutCard.setBackground(CARD);
        logoutCard.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(BORDER, 1),
            new EmptyBorder(16, 18, 16, 18)
        ));
        logoutCard.setMaximumSize(new Dimension(Integer.MAX_VALUE,
            130));
        JLabel loTitle = new JLabel("Session");
        loTitle.setFont(new Font("Segoe UI", Font.BOLD, 15));
        loTitle.setForeground(BLUE_DARK);
        JLabel loSub = new JLabel("Safely end your ATM session");
        loSub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        loSub.setForeground(TEXT_MUTED);
        loSub.setBorder(new EmptyBorder(2, 0, 10, 0));
        JPanel loHeader = new JPanel(new GridLayout(2, 1));
        loHeader.setBackground(CARD);
        loHeader.add(loTitle);
        loHeader.add(loSub);
        logoutBtn = createActionButton("Logout", BLUE_DARK,
            BLUE_LIGHT);
        JPanel loFooter = new JPanel(new BorderLayout());
        loFooter.setBackground(CARD);
        loFooter.add(logoutBtn, BorderLayout.WEST);
        logoutCard.add(loHeader, BorderLayout.NORTH);
        logoutCard.add(loFooter, BorderLayout.CENTER);
        wrap.add(pinCard);
        wrap.add(Box.createVerticalStrut(16));
        wrap.add(logoutCard);
        JScrollPane scroll = new JScrollPane(wrap);
        scroll.setBorder(null);
        scroll.getViewport().setBackground(BG);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }

    // ============================================================
    // HELPERS
    // ============================================================
    private JLabel sectionTitle(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 16));
        label.setForeground(BLUE_DARK);
        label.setBorder(new EmptyBorder(6, 0, 12, 0));
        return label;
    }

    private JButton createActionButton(String text, Color normal, Color
        hover) {
        FlatButton btn = new FlatButton(text, normal, Color.WHITE, null);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(140, 34));
        btn.setBorder(new EmptyBorder(6, 14, 6, 14));
        btn.addActionListener(this);
        return btn;
    }

    private String stamp() {
        return new SimpleDateFormat("dd-MM-yyyy HH:mm:ss").format(new
            Date());
    }

    private void refreshBalanceLabels() {
        String formatted = String.format("Rs. %.2f", balance);
        balanceValue.setText(formatted);
        headerBalance.setText("Balance: " + formatted);
    }

    private void refreshStatement() {
        StringBuilder sb = new StringBuilder();
        sb.append("TRANSACTION HISTORY\n");
        sb.append("-------------------------------------------------\n\n");
        for (int i = transactions.size() - 1; i >= 0; i--) {
            sb.append(transactions.get(i)).append("\n");
        }
        sb.append("\n-------------------------------------------------\n");
        sb.append(String.format("Current Balance: Rs. %.2f%n", balance));
        statementArea.setText(sb.toString());
        statementArea.setCaretPosition(0);
    }

    // ============================================================
    // EVENTS
    // ============================================================
    @Override
    public void actionPerformed(ActionEvent e) {
        Object src = e.getSource();
        if (src == depositBtn) {
            String input = depositField.getText().trim();
            if (input.isEmpty()) {
                warn("Please enter a deposit amount.");
                return;
            }
            try {
                double amt = Double.parseDouble(input);
                if (amt <= 0) {
                    warn("Amount must be positive.");
                    return;
                }
                balance += amt;
                transactions.add(stamp() + " | Deposited Rs. " +
                    String.format("%.2f", amt));
                refreshBalanceLabels();
                depositField.setText("");
                info("Rs. " + String.format("%.2f", amt) + " deposited successfully.");
            } catch (NumberFormatException ex) {
                warn("Invalid amount.");
            }
        } else if (src == withdrawBtn) {
            String input = withdrawField.getText().trim();
            if (input.isEmpty()) {
                warn("Please enter a withdrawal amount.");
                return;
            }
            try {
                double amt = Double.parseDouble(input);
                if (amt <= 0) {
                    warn("Amount must be positive.");
                    return;
                }
                if (amt > balance) {
                    warn("Insufficient balance.");
                    return;
                }
                balance -= amt;
                transactions.add(stamp() + " | Withdrew Rs. " +
                    String.format("%.2f", amt));
                refreshBalanceLabels();
                withdrawField.setText("");
                info("Please collect your cash: Rs. " + String.format("%.2f", amt));
            } catch (NumberFormatException ex) {
                warn("Invalid amount.");
            }
        } else if (src == refreshBtn) {
            refreshStatement();
        } else if (src == clearStatementBtn) {
            int choice = JOptionPane.showConfirmDialog(this,
                "Clear transaction history?", "Confirm",
                JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                transactions.clear();
                transactions.add(stamp() + " | History cleared");
                refreshStatement();
            }
        } else if (src == changePinBtn) {
            String newPin = newPinField.getText().trim();
            if (!newPin.matches("\\d{4}")) {
                warn("New PIN must be exactly 4 digits.");
                return;
            }
            accountPin = newPin;
            transactions.add(stamp() + " | PIN changed");
            newPinField.setText("");
            info("PIN updated successfully.");
        } else if (src == logoutBtn) {
            int choice = JOptionPane.showConfirmDialog(this,
                "Logout of the ATM session?", "Logout",
                JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                dispose();
            }
        }
    }

    private void info(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Success",
            JOptionPane.INFORMATION_MESSAGE);
    }

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "Notice",
            JOptionPane.WARNING_MESSAGE);
    }

    // ============================================================
    // FLAT BUTTON
    // ============================================================
    static class FlatButton extends JButton {
        private Color bg;

        private Color fg;

        private Color hoverBg;

        FlatButton(String text, Color bg, Color fg, Color hoverBg) {
            super(text);
            this.bg = bg;
            this.fg = fg;
            this.hoverBg = hoverBg;
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setFocusable(false);
            setRolloverEnabled(false);
            setForeground(fg);
            setHorizontalAlignment(SwingConstants.CENTER);
            setVerticalAlignment(SwingConstants.CENTER);
        }

        void setBg(Color c) {
            this.bg = c;
            repaint();
        }

        void setFg(Color c) {
            this.fg = c;
            setForeground(c);
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
            Color paint = bg;
            if (hoverBg != null && getModel().isRollover()) {
                paint = hoverBg;
            }
            g2.setColor(paint);
            g2.fillRect(0, 0, getWidth(), getHeight());
            g2.dispose();
            super.paintComponent(g);
        }
    }

    // ============================================================
    // ATM MENU BUTTON (tab)
    // ============================================================
    static class AtmMenuButton extends JButton {
        private final String title;

        private final String subtitle;

        private boolean active = false;

        AtmMenuButton(String title, String subtitle) {
            super();
            this.title = title;
            this.subtitle = subtitle;
            setOpaque(false);
            setContentAreaFilled(false);
            setBorderPainted(false);
            setFocusPainted(false);
            setFocusable(false);
            setRolloverEnabled(false);
            setBorder(new EmptyBorder(0, 0, 0, 0));
        }

        void setActive(boolean a) {
            this.active = a;
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING,
                RenderingHints.VALUE_TEXT_ANTIALIAS_ON);
            int w = getWidth();
            int h = getHeight();
            int arc = 10;
            Color bg = active ? BLUE : CARD;
            Color border = active ? BLUE_DARK : BORDER;
            Color titleC = active ? Color.WHITE : BLUE_DARK;
            Color subC = active ? new Color(0xC8, 0xDA, 0xF0) :
            TEXT_MUTED;
            g2.setColor(bg);
            g2.fillRoundRect(0, 0, w - 1, h - 1, arc, arc);
            g2.setColor(border);
            g2.setStroke(new BasicStroke(active ? 2f : 1f));
            g2.drawRoundRect(1, 1, w - 3, h - 3, arc, arc);
            g2.setColor(active ? SKY : BLUE_LIGHT);
            g2.fillRoundRect(10, 14, 4, h - 28, 4, 4);
            g2.setFont(new Font("Segoe UI", Font.BOLD, 14));
            g2.setColor(titleC);
            int textX = 22;
            int titleBaseline = h / 2 - 2;
            g2.drawString(title, textX, titleBaseline);
            g2.setFont(new Font("Segoe UI", Font.PLAIN, 11));
            g2.setColor(subC);
            g2.drawString(subtitle, textX, titleBaseline + 16);
            g2.dispose();
        }
    }

    public static void main(String[] args) {
        try {
            for (UIManager.LookAndFeelInfo info :
                UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(ATMSystem::new);
    }
}
