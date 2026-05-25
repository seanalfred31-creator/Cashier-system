package cashiersystem;

import java.awt.print.PrinterException;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class CashierSystem extends javax.swing.JFrame {

    DefaultTableModel model;
    double subtotal = 0;
    double vat = 0;
    double grandTotal = 0;
    final double VAT_RATE = 0.12;

    public CashierSystem() {
        initComponents();
        setLocationRelativeTo(null);

        model = new DefaultTableModel();
        model.addColumn("Item");
        model.addColumn("Qty");
        model.addColumn("Price");
        model.addColumn("Total");

        table.setModel(model);
    }

    private void initComponents() {

        txtItem = new JTextField();
        txtQty = new JTextField();
        txtPrice = new JTextField();
        txtCash = new JTextField();

        lblSubtotal = new JLabel("Subtotal: 0.00");
        lblVAT = new JLabel("VAT (12%): 0.00");
        lblGrandTotal = new JLabel("Grand Total: 0.00");
        lblChange = new JLabel("Change: 0.00");

        JButton btnAdd = new JButton("Add Item");
        JButton btnPay = new JButton("Pay");
        JButton btnPrint = new JButton("Print");
        JButton btnNew = new JButton("New Sale");

        table = new JTable();
        JScrollPane scrollPane = new JScrollPane(table);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setTitle("Supermarket POS");

        btnAdd.addActionListener(e -> addItem());
        btnPay.addActionListener(e -> calculateChange());
        btnPrint.addActionListener(e -> printReceipt());
        btnNew.addActionListener(e -> newSale());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("Item Name"));
        panel.add(txtItem);
        panel.add(new JLabel("Quantity"));
        panel.add(txtQty);
        panel.add(new JLabel("Price"));
        panel.add(txtPrice);
        panel.add(btnAdd);
        panel.add(scrollPane);
        panel.add(lblSubtotal);
        panel.add(lblVAT);
        panel.add(lblGrandTotal);
        panel.add(new JLabel("Cash"));
        panel.add(txtCash);
        panel.add(lblChange);
        panel.add(btnPay);
        panel.add(btnPrint);
        panel.add(btnNew);

        add(panel);
        setSize(500, 600);
    }

    private void addItem() {
        try {
            String item = txtItem.getText();
            int qty = Integer.parseInt(txtQty.getText());
            double price = Double.parseDouble(txtPrice.getText());

            double total = qty * price;
            subtotal += total;

            vat = subtotal * VAT_RATE;
            grandTotal = subtotal + vat;

            model.addRow(new Object[]{item, qty, price, total});

            lblSubtotal.setText("Subtotal: " + String.format("%.2f", subtotal));
            lblVAT.setText("VAT (12%): " + String.format("%.2f", vat));
            lblGrandTotal.setText("Grand Total: " + String.format("%.2f", grandTotal));

            txtItem.setText("");
            txtQty.setText("");
            txtPrice.setText("");

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Invalid input!");
        }
    }

    private void calculateChange() {
        try {
            double cash = Double.parseDouble(txtCash.getText());

            if (cash < grandTotal) {
                JOptionPane.showMessageDialog(this, "Insufficient Cash!");
                return;
            }

            double change = cash - grandTotal;
            lblChange.setText("Change: " + String.format("%.2f", change));

        } catch (Exception e) {
            JOptionPane.showMessageDialog(this, "Enter valid cash!");
        }
    }

    private void printReceipt() {
        try {
            table.print();
        } catch (PrinterException e) {
            JOptionPane.showMessageDialog(this, "Printer Error!");
        }
    }

    private void newSale() {
        model.setRowCount(0);
        subtotal = 0;
        vat = 0;
        grandTotal = 0;

        lblSubtotal.setText("Subtotal: 0.00");
        lblVAT.setText("VAT (12%): 0.00");
        lblGrandTotal.setText("Grand Total: 0.00");
        lblChange.setText("Change: 0.00");

        txtItem.setText("");
        txtQty.setText("");
        txtPrice.setText("");
        txtCash.setText("");
    }

    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(() -> {
            new CashierSystem().setVisible(true);
        });
    }

    private JTextField txtItem, txtQty, txtPrice, txtCash;
    private JLabel lblSubtotal, lblVAT, lblGrandTotal, lblChange;
    private JTable table;
}
