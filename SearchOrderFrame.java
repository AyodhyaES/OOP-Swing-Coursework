package view;

import controller.BurgerShopController;
import model.Order;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SearchOrderFrame extends JFrame {

    private JTextField txtOrderId;
    private BurgerShopController controller;
    private JFrame parentFrame;

    public SearchOrderFrame(BurgerShopController controller, JFrame parentFrame) {
        this.controller = controller;
        this.parentFrame = parentFrame;
        setTitle("Search Order");
        setSize(550, 380);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        // ---------- Title ----------
        JLabel lblTitle = new JLabel("Search Order", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(204, 0, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        // ---------- Search Panel ----------
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 10));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));
        searchPanel.add(new JLabel("Enter Order ID:"));
        txtOrderId = new JTextField(12);
        searchPanel.add(txtOrderId);
        JButton btnSearch = new JButton("Search");
        btnSearch.setFont(new Font("Arial", Font.PLAIN, 14));
        searchPanel.add(btnSearch);

        // ---------- Result Table ----------
        String[] columns = {"Order ID", "Customer ID", "Customer Name",
                "Quantity", "Status", "NET Total"};
        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        JTable table = new JTable(model);
        table.setFont(new Font("Arial", Font.PLAIN, 13));
        table.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.setBorder(BorderFactory.createEmptyBorder(0, 20, 10, 20));

        // ---------- Button Panel ----------
        JPanel btnPanel = new JPanel();
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
        JButton btnBack = new JButton("Back to Home");
        btnBack.setFont(new Font("Arial", Font.PLAIN, 14));
        btnPanel.add(btnBack);

        // ---------- Layout ----------
        setLayout(new BorderLayout());
        add(lblTitle, BorderLayout.NORTH);
        add(searchPanel, BorderLayout.CENTER);
        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // ---------- Search Action ----------
        btnSearch.addActionListener(e -> {
            String orderId = txtOrderId.getText().trim();
            if (orderId.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter an Order ID!", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Clear previous results
            model.setRowCount(0);

            Order order = controller.searchOrder(orderId);
            if (order != null) {
                model.addRow(new Object[]{
                        order.getOrderId(),
                        order.getCustomerId(),
                        order.getCustomerName(),
                        order.getBurgerQuantity(),
                        order.getOrderStatus(),
                        "Rs. " + String.format("%.2f", order.getNetTotal())
                });
            } else {
                JOptionPane.showMessageDialog(this,
                        "Order ID '" + orderId + "' not found!",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
            }
        });

        // ---------- Back Action ----------
        btnBack.addActionListener(e -> goBackToHome());
    }

    private void goBackToHome() {
        new HomeFrame(controller).setVisible(true);
        dispose();
    }
}