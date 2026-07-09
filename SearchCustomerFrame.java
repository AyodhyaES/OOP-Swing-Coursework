package view;

import controller.BurgerShopController;
import model.Customer;
import model.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SearchCustomerFrame extends JFrame {

    private JTextField txtCustomerId;
    private BurgerShopController controller;
    private JFrame parentFrame;

    public SearchCustomerFrame(BurgerShopController controller, JFrame parentFrame) {
        this.controller = controller;
        this.parentFrame = parentFrame;
        setTitle("Search Customer");
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        // ---------- Title ----------
        JLabel lblTitle = new JLabel("Search Customer", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(204, 0, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        // ---------- Search Panel ----------
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));
        searchPanel.add(new JLabel("Enter Customer ID:"));
        txtCustomerId = new JTextField(12);
        searchPanel.add(txtCustomerId);
        JButton btnSearch = new JButton("Search");
        btnSearch.setFont(new Font("Arial", Font.PLAIN, 14));
        searchPanel.add(btnSearch);

        // ---------- Result Table ----------
        String[] columns = {"Order ID", "Customer Name", "Quantity", "Status", "NET Total"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(tableModel);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

        // ---------- Button Panel ----------
        JPanel btnPanel = new JPanel();
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
        JButton btnContinue = new JButton("Search Another");
        JButton btnBack = new JButton("Back to Home");
        btnContinue.setFont(new Font("Arial", Font.PLAIN, 14));
        btnBack.setFont(new Font("Arial", Font.PLAIN, 14));
        btnPanel.add(btnContinue);
        btnPanel.add(btnBack);

        // ---------- Layout ----------
        setLayout(new BorderLayout());
        add(lblTitle, BorderLayout.NORTH);
        add(searchPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // ---------- Search Action ----------
        btnSearch.addActionListener(e -> performSearch(tableModel));

        // ---------- Continue Action ----------
        btnContinue.addActionListener(e -> {
            txtCustomerId.setText("");
            tableModel.setRowCount(0);
            txtCustomerId.requestFocus();
        });

        // ---------- Back Action ----------
        btnBack.addActionListener(e -> goBackToHome());
    }

    private void performSearch(DefaultTableModel tableModel) {
        String customerId = txtCustomerId.getText().trim();
        if (customerId.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please enter a Customer ID!", "Validation Error",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        // Clear previous results
        tableModel.setRowCount(0);

        Customer customer = controller.searchCustomer(customerId);
        if (customer != null) {
            for (Order order : customer.getOrders()) {
                tableModel.addRow(new Object[]{
                        order.getOrderId(),
                        order.getCustomerName(),
                        order.getBurgerQuantity(),
                        order.getOrderStatus(),
                        "Rs. " + String.format("%.2f", order.getNetTotal())
                });
            }
        } else {
            JOptionPane.showMessageDialog(this,
                    "Customer ID '" + customerId + "' not found!",
                    "Not Found", JOptionPane.WARNING_MESSAGE);
        }
    }

    private void goBackToHome() {
        new HomeFrame(controller).setVisible(true);
        dispose();
    }
}