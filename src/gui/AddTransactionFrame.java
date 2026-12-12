package gui;

import dao.CategoryDAO;
import dao.TransactionDAO;
import models.Category;
import models.Transaction;
import models.User;
import javax.swing.*;
import java.awt.*;
import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

public class AddTransactionFrame extends JFrame {
    private final User user;
    private final Runnable onSaved;
    private final JComboBox<String> typeBox = new JComboBox<>(new String[]{"EXPENSE", "INCOME"});
    private final JComboBox<Category> categoryBox = new JComboBox<>();
    private final JTextField amountField = new JTextField(15);
    private final JTextField descField = new JTextField(15);
    private final JTextField dateField = new JTextField(LocalDate.now().toString(), 15);

    public AddTransactionFrame(User user, Runnable onSaved) {
        this.user = user;
        this.onSaved = onSaved;
        setTitle("Add Transaction");
        setSize(420, 320);
        setLocationRelativeTo(null);

        JPanel p = new JPanel(new GridBagLayout());
        GridBagConstraints g = new GridBagConstraints();
        g.insets = new Insets(6, 6, 6, 6);
        g.fill = GridBagConstraints.HORIZONTAL;

        g.gridx = 0; g.gridy = 0; p.add(new JLabel("Type:"), g);
        g.gridx = 1; p.add(typeBox, g);
        g.gridy = 1; g.gridx = 0; p.add(new JLabel("Category:"), g);
        g.gridx = 1; p.add(categoryBox, g);
        g.gridy = 2; g.gridx = 0; p.add(new JLabel("Amount:"), g);
        g.gridx = 1; p.add(amountField, g);
        g.gridy = 3; g.gridx = 0; p.add(new JLabel("Description:"), g);
        g.gridx = 1; p.add(descField, g);
        g.gridy = 4; g.gridx = 0; p.add(new JLabel("Date (yyyy-mm-dd):"), g);
        g.gridx = 1; p.add(dateField, g);

        JButton save = new JButton("Save");
        g.gridy = 5; g.gridx = 0; g.gridwidth = 2; p.add(save, g);
        add(p);

        typeBox.addActionListener(e -> loadCategories());
        loadCategories();

        save.addActionListener(e -> save());
    }

    private void loadCategories() {
        String type = (String) typeBox.getSelectedItem();
        List<Category> cats = new CategoryDAO().getByType(type);
        categoryBox.removeAllItems();
        for (Category c : cats) categoryBox.addItem(c);
    }

    private void save() {
        try {
            Category cat = (Category) categoryBox.getSelectedItem();
            if (cat == null) { JOptionPane.showMessageDialog(this, "Select a category."); return; }
            double amount = Double.parseDouble(amountField.getText().trim());
            if (amount <= 0) { JOptionPane.showMessageDialog(this, "Amount must be positive."); return; }
            Date date = Date.valueOf(dateField.getText().trim());

            Transaction t = new Transaction();
            t.setUserId(user.getId());
            t.setCategoryId(cat.getId());
            t.setType((String) typeBox.getSelectedItem());
            t.setAmount(amount);
            t.setDescription(descField.getText().trim());
            t.setDate(date);

            if (new TransactionDAO().add(t)) {
                JOptionPane.showMessageDialog(this, "Saved successfully!");
                if (onSaved != null) onSaved.run();
                dispose();
            } else {
                JOptionPane.showMessageDialog(this, "Save failed.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Invalid amount number.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, "Invalid date. Use yyyy-mm-dd.");
        }
    }
}