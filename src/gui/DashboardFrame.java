package gui;

import dao.BudgetDAO;
import dao.TransactionDAO;
import models.Transaction;
import models.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.YearMonth;
import java.util.List;
import java.util.Map;

public class DashboardFrame extends JFrame {
    private final User user;
    private final String currentMonth = YearMonth.now().toString(); // yyyy-MM

    private final JLabel incomeLbl = new JLabel("0.00");
    private final JLabel expenseLbl = new JLabel("0.00");
    private final JLabel savingsLbl = new JLabel("0.00");
    private final JLabel budgetLbl = new JLabel("Not set");
    private final BarChartPanel chart = new BarChartPanel("Expenses by Category (this month)");
    private final DefaultTableModel tableModel;

    public DashboardFrame(User user) {
        this.user = user;
        setTitle("Dashboard - " + user.getUsername());
        setSize(1000, 650);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Top bar
        JPanel top = new JPanel(new BorderLayout());
        JLabel welcome = new JLabel(" Welcome, " + user.getUsername());
        welcome.setFont(new Font("Arial", Font.BOLD, 16));
        top.add(welcome, BorderLayout.WEST);

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton addBtn = new JButton("Add Transaction");
        JButton reportBtn = new JButton("Reports");
        JButton budgetBtn = new JButton("Set Budget");
        JButton logoutBtn = new JButton("Logout");
        actions.add(addBtn); actions.add(reportBtn); actions.add(budgetBtn); actions.add(logoutBtn);
        top.add(actions, BorderLayout.EAST);

        // Summary cards
        JPanel summary = new JPanel(new GridLayout(1, 4, 10, 10));
        summary.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        summary.add(card("Income", incomeLbl, new Color(39, 174, 96)));
        summary.add(card("Expenses", expenseLbl, new Color(192, 57, 43)));
        summary.add(card("Savings", savingsLbl, new Color(41, 128, 185)));
        summary.add(card("Budget", budgetLbl, new Color(142, 68, 173)));

        // Table
        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Date", "Type", "Category", "Amount", "Description"}, 0) {
            @Override public boolean isCellEditable(int r, int c) { return false; }
        };
        JTable table = new JTable(tableModel);
        JScrollPane scroll = new JScrollPane(table);

        JPanel bottom = new JPanel(new BorderLayout(5, 5));
        bottom.setBorder(BorderFactory.createTitledBorder("Recent Transactions"));
        bottom.add(scroll, BorderLayout.CENTER);

        JPanel btnBar = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        JButton delBtn = new JButton("Delete Selected");
        btnBar.add(delBtn);
        bottom.add(btnBar, BorderLayout.SOUTH);

        // Layout setup
        JPanel center = new JPanel(new GridLayout(1, 2, 10, 10));
        center.setBorder(BorderFactory.createEmptyBorder(0, 10, 10, 10));
        center.add(chart);
        center.add(bottom);

        JPanel main = new JPanel(new BorderLayout());
        main.add(top, BorderLayout.NORTH);
        JPanel mid = new JPanel(new BorderLayout());
        mid.add(summary, BorderLayout.NORTH);
        mid.add(center, BorderLayout.CENTER);
        main.add(mid, BorderLayout.CENTER);
        add(main);

        // Action Listeners
        addBtn.addActionListener(e -> new AddTransactionFrame(user, this::refresh).setVisible(true));
        reportBtn.addActionListener(e -> new ReportsFrame(user).setVisible(true));
        budgetBtn.addActionListener(e -> promptBudget());
        logoutBtn.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });

        delBtn.addActionListener(e -> {
            int row = table.getSelectedRow();
            if (row < 0) {
                JOptionPane.showMessageDialog(this, "Please select a transaction to delete.");
                return;
            }
            int id = (int) tableModel.getValueAt(row, 0);
            if (JOptionPane.showConfirmDialog(this, "Delete this transaction?", "Confirm", JOptionPane.YES_NO_OPTION) == JOptionPane.YES_OPTION) {
                if (new TransactionDAO().delete(id)) refresh();
            }
        });

        refresh();
    }

    private JPanel card(String label, JLabel value, Color color) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createLineBorder(color, 2));
        JLabel lbl = new JLabel(label, SwingConstants.CENTER);
        lbl.setForeground(color);
        lbl.setFont(new Font("Arial", Font.BOLD, 14));
        value.setHorizontalAlignment(SwingConstants.CENTER);
        value.setFont(new Font("Arial", Font.BOLD, 20));
        p.add(lbl, BorderLayout.NORTH);
        p.add(value, BorderLayout.CENTER);
        p.setPreferredSize(new Dimension(200, 80));
        return p;
    }

    private void promptBudget() {
        String s = JOptionPane.showInputDialog(this, "Enter budget limit for " + currentMonth + ":");
        if (s == null || s.trim().isEmpty()) return;
        try {
            double v = Double.parseDouble(s.trim());
            new BudgetDAO().setBudget(user.getId(), currentMonth, v);
            refresh();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount.");
        }
    }

    public void refresh() {
        TransactionDAO dao = new TransactionDAO();
        double income = dao.getMonthlyTotal(user.getId(), currentMonth, "INCOME");
        double expense = dao.getMonthlyTotal(user.getId(), currentMonth, "EXPENSE");
        incomeLbl.setText(String.format("%.2f", income));
        expenseLbl.setText(String.format("%.2f", expense));
        savingsLbl.setText(String.format("%.2f", income - expense));

        double budget = new BudgetDAO().getBudget(user.getId(), currentMonth);
        if (budget > 0) {
            double remaining = budget - expense;
            budgetLbl.setText(String.format("%.2f left", remaining));
            budgetLbl.setForeground(remaining < 0 ? new Color(192, 57, 43) : new Color(39, 174, 96));
        } else {
            budgetLbl.setText("Not set");
        }

        Map<String, Double> catData = dao.getExpensesByCategory(user.getId(), currentMonth);
        chart.setData(catData);

        tableModel.setRowCount(0);
        List<Transaction> list = dao.getByUser(user.getId());
        for (Transaction t : list) {
            tableModel.addRow(new Object[]{
                    t.getId(), t.getDate(), t.getType(), t.getCategoryName(),
                    String.format("%.2f", t.getAmount()), t.getDescription()
            });
        }
    }
}