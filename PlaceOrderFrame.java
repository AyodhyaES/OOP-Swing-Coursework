package view;

import controller.BurgerShopController;
import model.Order;

import javax.swing.*;
import java.awt.*;

public class PlaceOrderFrame extends JFrame {

    private JTextField txtCustomerName;
    private JTextField txtQuantity;
    private JLabel lblOrderId;
    private JLabel lblCustomerId;
    private JLabel lblNetTotal;
    private BurgerShopController controller;
    private JFrame parentFrame;

    public PlaceOrderFrame(BurgerShopController controller, JFrame parentFrame) {
        this.controller = controller;
        this.parentFrame = parentFrame;
        setTitle("Place Order");
        setSize(480, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        // ---------- Title ----------
        JLabel lblTitle = new JLabel("Place Order", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(204, 0, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        // ---------- Form Panel ----------
        JPanel formPanel = new JPanel(new GridBagLayout());
        formPanel.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 5, 8, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Order ID
        gbc.gridx = 0; gbc.gridy = 0;
        formPanel.add(new JLabel("Order ID:"), gbc);
        lblOrderId = new JLabel("(auto-generated)");
        lblOrderId.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 1;
        formPanel.add(lblOrderId, gbc);

        // Customer ID
        gbc.gridx = 0; gbc.gridy = 1;
        formPanel.add(new JLabel("Customer ID:"), gbc);
        lblCustomerId = new JLabel("(auto-generated)");
        lblCustomerId.setFont(new Font("Arial", Font.BOLD, 14));
        gbc.gridx = 1;
        formPanel.add(lblCustomerId, gbc);

        // Customer Name
        gbc.gridx = 0; gbc.gridy = 2;
        formPanel.add(new JLabel("Customer Name:"), gbc);
        txtCustomerName = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(txtCustomerName, gbc);

        // Burger Quantity
        gbc.gridx = 0; gbc.gridy = 3;
        formPanel.add(new JLabel("Burger Quantity:"), gbc);
        txtQuantity = new JTextField(20);
        gbc.gridx = 1;
        formPanel.add(txtQuantity, gbc);

        // Net Total
        gbc.gridx = 0; gbc.gridy = 4;
        formPanel.add(new JLabel("NET Total:"), gbc);
        lblNetTotal = new JLabel("Rs. 0.00");
        lblNetTotal.setFont(new Font("Arial", Font.BOLD, 16));
        lblNetTotal.setForeground(new Color(0, 102, 0));
        gbc.gridx = 1;
        formPanel.add(lblNetTotal, gbc);

        // Burger price info
        JLabel lblPriceInfo = new JLabel("(Burger Price = Rs. 500.00)");
        lblPriceInfo.setFont(new Font("Arial", Font.ITALIC, 11));
        lblPriceInfo.setForeground(Color.GRAY);
        gbc.gridx = 1; gbc.gridy = 5;
        formPanel.add(lblPriceInfo, gbc);

        // ---------- Button Panel ----------
        JPanel btnPanel = new JPanel();
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));

        JButton btnPlaceOrder = new JButton("Place Order");
        JButton btnBack = new JButton("Back to Home");

        btnPlaceOrder.setFont(new Font("Arial", Font.PLAIN, 14));
        btnBack.setFont(new Font("Arial", Font.PLAIN, 14));

        btnPanel.add(btnPlaceOrder);
        btnPanel.add(btnBack);

        // ---------- Layout ----------
        setLayout(new BorderLayout());
        add(lblTitle, BorderLayout.NORTH);
        add(formPanel, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // ---------- Calculate Net Total on quantity change ----------
        txtQuantity.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyReleased(java.awt.event.KeyEvent e) {
                calculateNetTotal();
            }
        });

        // ---------- Place Order Action ----------
        btnPlaceOrder.addActionListener(e -> {
            String customerName = txtCustomerName.getText().trim();
            String quantityText = txtQuantity.getText().trim();

            // Validation: Customer Name
            if (customerName.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Customer Name cannot be empty!", "Validation Error",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Validation: Quantity
            int quantity;
            try {
                quantity = Integer.parseInt(quantityText);
                if (quantity <= 0) {
                    JOptionPane.showMessageDialog(this,
                            "Burger Quantity must be greater than 0!",
                            "Validation Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                        "Please enter a valid number for Burger Quantity!",
                        "Validation Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Place Order
            Order order = controller.placeOrder(customerName, quantity);

            JOptionPane.showMessageDialog(this,
                    "Order Placed Successfully!\n\n" +
                            "Order ID    : " + order.getOrderId() + "\n" +
                            "Customer ID : " + order.getCustomerId() + "\n" +
                            "Customer    : " + order.getCustomerName() + "\n" +
                            "Quantity    : " + order.getBurgerQuantity() + "\n" +
                            "NET Total   : Rs. " + String.format("%.2f", order.getNetTotal()) + "\n" +
                            "Status      : " + order.getOrderStatus(),
                    "Order Placed", JOptionPane.INFORMATION_MESSAGE);

            goBackToHome();
        });

        // ---------- Back Action ----------
        btnBack.addActionListener(e -> goBackToHome());
    }

    private void calculateNetTotal() {
        try {
            int qty = Integer.parseInt(txtQuantity.getText().trim());
            if (qty > 0) {
                lblNetTotal.setText("Rs. " + String.format("%.2f", qty * Order.BURGER_PRICE));
            } else {
                lblNetTotal.setText("Rs. 0.00");
            }
        } catch (NumberFormatException ex) {
            lblNetTotal.setText("Rs. 0.00");
        }
    }

    private void goBackToHome() {
        new HomeFrame(controller).setVisible(true);
        dispose();
    }
}