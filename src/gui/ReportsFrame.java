package gui;

import dao.TransactionDAO;
import models.Transaction;
import models.User;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.YearMonth;
import java.util.List;

public class ReportsFrame extends JFrame {
    private final User user;
    private final JTextField monthField = new JTextField(YearMonth.now().toString(), 8);
    private final JLabel incomeLbl = new JLabel("0.00");
    private final JLabel expenseLbl = new JLabel("0.00");
    private final JLabel savingsLbl = new JLabel("0.00");
    private final DefaultTableModel model = new DefaultTableModel(
            new Object[]{"Date","Type","Category","Amount","Description"}, 0);

    public ReportsFrame(User user) {
        this.user = user;
        setTitle("Monthly Report");
        setSize(750, 500);
        setLocationRelativeTo(null);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Month (yyyy-MM):"));
        top.add(monthField);
        JButton loadBtn = new JButton("Load");
        top.add(loadBtn);

        JPanel summary = new JPanel(new GridLayout(1, 3, 10, 10));
        summary.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        summary.add(summaryCard("Income", incomeLbl));
        summary.add(summaryCard("Expenses", expenseLbl));
        summary.add(summaryCard("Savings", savingsLbl));

        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);

        add(top, BorderLayout.NORTH);
        add(summary, BorderLayout.CENTER);
        add(scroll, BorderLayout.SOUTH);
        summary.setPreferredSize(new Dimension(700, 70));

        loadBtn.addActionListener(e -> loadReport());
        loadReport();
    }

    private JPanel summaryCard(String title, JLabel value) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(title));
        value.setHorizontalAlignment(SwingConstants.CENTER);
        value.setFont(new Font("Arial", Font.BOLD, 16));
        p.add(value, BorderLayout.CENTER);
        return p;
    }

    private void loadReport() {
        String ym = monthField.getText().trim();
        TransactionDAO dao = new TransactionDAO();
        double inc = dao.getMonthlyTotal(user.getId(), ym, "INCOME");
        double exp = dao.getMonthlyTotal(user.getId(), ym, "EXPENSE");
        incomeLbl.setText(String.format("%.2f", inc));
        expenseLbl.setText(String.format("%.2f", exp));
        savingsLbl.setText(String.format("%.2f", inc - exp));

        model.setRowCount(0);
        List<Transaction> list = dao.getByUserAndMonth(user.getId(), ym);
        for (Transaction t : list) {
            model.addRow(new Object[]{
                    t.getDate(), t.getType(), t.getCategoryName(),
                    String.format("%.2f", t.getAmount()), t.getDescription()
            });
        }
    }
}