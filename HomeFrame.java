package view;

import controller.BurgerShopController;

import javax.swing.*;
import java.awt.*;

public class HomeFrame extends JFrame {

    private JButton btnPlaceOrder;
    private JButton btnSearchBestCustomer;
    private JButton btnSearchOrder;
    private JButton btnSearchCustomer;
    private JButton btnViewOrders;
    private JButton btnUpdateOrder;

    public HomeFrame(BurgerShopController controller) {
        setTitle("iHungry Burger Shop");
        setSize(500, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        // ---------- Header Label ----------
        JLabel lblTitle = new JLabel("Welcome to iHungry Burger Shop", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 22));
        lblTitle.setForeground(new Color(204, 0, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(20, 10, 20, 10));

        // ---------- Buttons ----------
        btnPlaceOrder = new JButton("01. Place Order");
        btnSearchBestCustomer = new JButton("02. Search Best Customer");
        btnSearchOrder = new JButton("03. Search Order");
        btnSearchCustomer = new JButton("04. Search Customer");
        btnViewOrders = new JButton("05. View Orders");
        btnUpdateOrder = new JButton("06. Update Order Details");

        JButton[] buttons = {btnPlaceOrder, btnSearchBestCustomer, btnSearchOrder,
                btnSearchCustomer, btnViewOrders, btnUpdateOrder};

        JPanel btnPanel = new JPanel();
        btnPanel.setLayout(new GridLayout(6, 1, 10, 10));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 50, 20, 50));

        for (JButton btn : buttons) {
            btn.setFont(new Font("Arial", Font.PLAIN, 16));
            btn.setFocusPainted(false);
            btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
            btnPanel.add(btn);
        }

        // ---------- Layout ----------
        setLayout(new BorderLayout());
        add(lblTitle, BorderLayout.NORTH);
        add(btnPanel, BorderLayout.CENTER);

        // ---------- Action Listeners ----------
        btnPlaceOrder.addActionListener(e -> {
            new PlaceOrderFrame(controller, HomeFrame.this).setVisible(true);
            dispose();
        });

        btnSearchBestCustomer.addActionListener(e -> {
            new SearchBestCustomerFrame(controller, HomeFrame.this).setVisible(true);
            dispose();
        });

        btnSearchOrder.addActionListener(e -> {
            new SearchOrderFrame(controller, HomeFrame.this).setVisible(true);
            dispose();
        });

        btnSearchCustomer.addActionListener(e -> {
            new SearchCustomerFrame(controller, HomeFrame.this).setVisible(true);
            dispose();
        });

        btnViewOrders.addActionListener(e -> {
            new ViewOrdersFrame(controller, HomeFrame.this).setVisible(true);
            dispose();
        });

        btnUpdateOrder.addActionListener(e -> {
            new UpdateOrderFrame(controller, HomeFrame.this).setVisible(true);
            dispose();
        });
    }
}