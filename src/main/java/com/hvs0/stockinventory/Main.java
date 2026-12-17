package com.hvs0.stockinventory;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;

/**
 * Swing window for {@link Inventory}. Rows at or below their reorder level are
 * listed in the status line.
 */
public class Main extends JFrame {

    private final Inventory inventory = new Inventory();
    private final JTextField nameField = new JTextField(14);
    private final JTextField qtyField = new JTextField(6);
    private final JTextField levelField = new JTextField(6);
    private final JLabel status = new JLabel(" ");
    private final DefaultTableModel model =
            new DefaultTableModel(new Object[] {"Product", "Quantity", "Reorder level"}, 0) {
                @Override
                public boolean isCellEditable(int row, int column) {
                    return false;
                }
            };

    public Main() {
        super("Stock Inventory");
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel controls = new JPanel(new FlowLayout(FlowLayout.LEFT));
        controls.add(new JLabel("Product:"));
        controls.add(nameField);
        controls.add(new JLabel("Qty:"));
        controls.add(qtyField);
        controls.add(new JLabel("Reorder level (new products):"));
        controls.add(levelField);
        JButton add = new JButton("Add stock");
        add.addActionListener(e -> change(true));
        JButton remove = new JButton("Remove stock");
        remove.addActionListener(e -> change(false));
        controls.add(add);
        controls.add(remove);

        JPanel root = new JPanel(new BorderLayout(10, 10));
        root.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        root.add(controls, BorderLayout.NORTH);
        root.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        root.add(status, BorderLayout.SOUTH);
        setContentPane(root);
        setSize(640, 400);
        setLocationRelativeTo(null);
    }

    private void change(boolean adding) {
        try {
            String name = nameField.getText().trim();
            int qty = Integer.parseInt(qtyField.getText().trim());
            if (adding) {
                int level = levelField.getText().isBlank() ? 0 : Integer.parseInt(levelField.getText().trim());
                inventory.addStock(name, qty, level);
            } else {
                inventory.removeStock(name, qty);
            }
            qtyField.setText("");
            refresh();
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Quantity and reorder level must be whole numbers.");
        } catch (IllegalArgumentException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage());
        }
    }

    private void refresh() {
        model.setRowCount(0);
        StringBuilder low = new StringBuilder();
        for (Inventory.Item item : inventory.all()) {
            model.addRow(new Object[] {item.getName(), item.getQuantity(), item.getReorderLevel()});
            if (item.needsReorder()) {
                low.append(low.length() == 0 ? "" : ", ").append(item.getName());
            }
        }
        status.setText(low.length() == 0 ? "Nothing needs reordering."
                : "Reorder: " + low);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}
