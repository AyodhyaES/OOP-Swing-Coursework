package view;

import controller.BurgerShopController;
import model.Order;
import model.OrderStatus;

import javax.swing.*;
import java.awt.*;

public class UpdateOrderFrame extends JFrame {

    private JTextField txtOrderId;
    private JLabel lblCustomerId;
    private JLabel lblCustomerName;
    private JLabel lblQuantity;
    private JLabel lblNetTotal;
    private JLabel lblStatus;
    private BurgerShopController controller;
    private JFrame parentFrame;
    private Order currentOrder;

    public UpdateOrderFrame(BurgerShopController controller, JFrame parentFrame) {
        this.controller = controller;
        this.parentFrame = parentFrame;
        setTitle("Update Order Details");
        setSize(500, 480);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        // ---------- Title ----------
        JLabel lblTitle = new JLabel("Update Order Details", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(204, 0, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));

        // ---------- Search Panel ----------
        JPanel searchPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 5));
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 20, 5, 20));
        searchPanel.add(new JLabel("Enter Order ID:"));
        txtOrderId = new JTextField(12);
        searchPanel.add(txtOrderId);
        JButton btnFind = new JButton("Find Order");
        btnFind.setFont(new Font("Arial", Font.PLAIN, 14));
        searchPanel.add(btnFind);

        // ---------- Details Panel ----------
        JPanel detailsPanel = new JPanel(new GridBagLayout());
        detailsPanel.setBorder(BorderFactory.createTitledBorder("Order Details"));
        detailsPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(10, 20, 5, 20),
                BorderFactory.createTitledBorder("Order Details")));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.WEST;

        gbc.gridx = 0; gbc.gridy = 0;
        detailsPanel.add(new JLabel("Customer ID:"), gbc);
        lblCustomerId = new JLabel("-");
        lblCustomerId.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 1; gbc.gridwidth = 2;
        detailsPanel.add(lblCustomerId, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.gridwidth = 1;
        detailsPanel.add(new JLabel("Customer Name:"), gbc);
        lblCustomerName = new JLabel("-");
        lblCustomerName.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 1; gbc.gridwidth = 2;
        detailsPanel.add(lblCustomerName, gbc);

        gbc.gridx = 0; gbc.gridy = 2; gbc.gridwidth = 1;
        detailsPanel.add(new JLabel("Quantity:"), gbc);
        lblQuantity = new JLabel("-");
        lblQuantity.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 1; gbc.gridwidth = 2;
        detailsPanel.add(lblQuantity, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 1;
        detailsPanel.add(new JLabel("Order Value:"), gbc);
        lblNetTotal = new JLabel("-");
        lblNetTotal.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 1; gbc.gridwidth = 2;
        detailsPanel.add(lblNetTotal, gbc);

        gbc.gridx = 0; gbc.gridy = 4; gbc.gridwidth = 1;
        detailsPanel.add(new JLabel("Order Status:"), gbc);
        lblStatus = new JLabel("-");
        lblStatus.setFont(new Font("Arial", Font.BOLD, 13));
        gbc.gridx = 1; gbc.gridwidth = 2;
        detailsPanel.add(lblStatus, gbc);

        // ---------- Update Options Panel ----------
        JPanel updatePanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        updatePanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        JButton btnUpdateQuantity = new JButton("1. Update Quantity");
        JButton btnUpdateStatus = new JButton("2. Update Status");
        btnUpdateQuantity.setFont(new Font("Arial", Font.PLAIN, 14));
        btnUpdateStatus.setFont(new Font("Arial", Font.PLAIN, 14));
        btnUpdateQuantity.setEnabled(false);
        btnUpdateStatus.setEnabled(false);
        updatePanel.add(btnUpdateQuantity);
        updatePanel.add(btnUpdateStatus);

        // ---------- Bottom Button Panel ----------
        JPanel btnPanel = new JPanel();
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
        JButton btnContinue = new JButton("Update Another");
        JButton btnBack = new JButton("Back to Home");
        btnContinue.setFont(new Font("Arial", Font.PLAIN, 14));
        btnBack.setFont(new Font("Arial", Font.PLAIN, 14));
        btnPanel.add(btnContinue);
        btnPanel.add(btnBack);

        // ---------- Layout ----------
        setLayout(new BorderLayout());
        add(lblTitle, BorderLayout.NORTH);
        add(searchPanel, BorderLayout.NORTH);
        add(detailsPanel, BorderLayout.CENTER);
        add(updatePanel, BorderLayout.SOUTH);
        add(btnPanel, BorderLayout.SOUTH);

        // ---------- Find Order Action ----------
        btnFind.addActionListener(e -> {
            String orderId = txtOrderId.getText().trim();
            if (orderId.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Please enter an Order ID!", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            Order order = controller.searchOrder(orderId);
            if (order == null) {
                JOptionPane.showMessageDialog(this,
                        "Order ID '" + orderId + "' not found!",
                        "Not Found", JOptionPane.WARNING_MESSAGE);
                clearDetails();
                btnUpdateQuantity.setEnabled(false);
                btnUpdateStatus.setEnabled(false);
                return;
            }

            if (order.getOrderStatus() != OrderStatus.PREPARING) {
                JOptionPane.showMessageDialog(this,
                        "Only PREPARING orders can be updated!\n" +
                                "This order is currently: " + order.getOrderStatus(),
                        "Cannot Update", JOptionPane.WARNING_MESSAGE);
                clearDetails();
                btnUpdateQuantity.setEnabled(false);
                btnUpdateStatus.setEnabled(false);
                return;
            }

            currentOrder = order;
            displayOrderDetails(order);
            btnUpdateQuantity.setEnabled(true);
            btnUpdateStatus.setEnabled(true);
        });

        // ---------- Update Quantity Action ----------
        btnUpdateQuantity.addActionListener(e -> {
            String input = JOptionPane.showInputDialog(this,
                    "Current Quantity: " + currentOrder.getBurgerQuantity() +
                            "\nEnter new Burger Quantity:",
                    "Update Quantity", JOptionPane.QUESTION_MESSAGE);
            if (input != null) {
                try {
                    int newQty = Integer.parseInt(input.trim());
                    if (newQty <= 0) {
                        JOptionPane.showMessageDialog(this,
                                "Quantity must be greater than 0!",
                                "Validation Error", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    controller.updateOrderQuantity(currentOrder.getOrderId(), newQty);
                    currentOrder = controller.searchOrder(currentOrder.getOrderId());
                    displayOrderDetails(currentOrder);
                    JOptionPane.showMessageDialog(this,
                            "Order Quantity updated successfully!\nNew Quantity: " + newQty,
                            "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(this,
                            "Please enter a valid number!",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // ---------- Update Status Action ----------
        btnUpdateStatus.addActionListener(e -> {
            String[] options = {"DELIVERED", "CANCELLED"};
            String newStatus = (String) JOptionPane.showInputDialog(this,
                    "Current Status: " + currentOrder.getOrderStatus() +
                            "\nSelect new Order Status:",
                    "Update Status", JOptionPane.QUESTION_MESSAGE,
                    null, options, options[0]);
            if (newStatus != null) {
                OrderStatus status = OrderStatus.valueOf(newStatus);
                controller.updateOrderStatus(currentOrder.getOrderId(), status);
                currentOrder = controller.searchOrder(currentOrder.getOrderId());
                displayOrderDetails(currentOrder);
                btnUpdateQuantity.setEnabled(false);
                btnUpdateStatus.setEnabled(false);
                JOptionPane.showMessageDialog(this,
                        "Order Status updated successfully!\nNew Status: " + newStatus,
                        "Success", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        // ---------- Continue Action ----------
        btnContinue.addActionListener(e -> {
            txtOrderId.setText("");
            clearDetails();
            btnUpdateQuantity.setEnabled(false);
            btnUpdateStatus.setEnabled(false);
            currentOrder = null;
            txtOrderId.requestFocus();
        });

        // ---------- Back Action ----------
        btnBack.addActionListener(e -> goBackToHome());
    }

    private void displayOrderDetails(Order order) {
        lblCustomerId.setText(order.getCustomerId());
        lblCustomerName.setText(order.getCustomerName());
        lblQuantity.setText(String.valueOf(order.getBurgerQuantity()));
        lblNetTotal.setText("Rs. " + String.format("%.2f", order.getNetTotal()));
        lblStatus.setText(order.getOrderStatus().toString());
    }

    private void clearDetails() {
        lblCustomerId.setText("-");
        lblCustomerName.setText("-");
        lblQuantity.setText("-");
        lblNetTotal.setText("-");
        lblStatus.setText("-");
    }

    private void goBackToHome() {
        new HomeFrame(controller).setVisible(true);
        dispose();
    }
}