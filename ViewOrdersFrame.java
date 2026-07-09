package view;

import controller.BurgerShopController;
import model.Order;
import model.OrderStatus;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ViewOrdersFrame extends JFrame {

    private BurgerShopController controller;
    private JFrame parentFrame;

    public ViewOrdersFrame(BurgerShopController controller, JFrame parentFrame) {
        this.controller = controller;
        this.parentFrame = parentFrame;
        setTitle("View Orders");
        setSize(650, 420);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        // ---------- Title ----------
        JLabel lblTitle = new JLabel("View Orders", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(204, 0, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 10, 10));

        // ---------- Option Panel ----------
        JPanel optionPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 10));
        optionPanel.add(new JLabel("Select Order Category:"));

        JButton btnDelivered = new JButton("1 - Delivered Orders");
        JButton btnPreparing = new JButton("2 - Preparing Orders");
        JButton btnCancelled = new JButton("3 - Cancelled Orders");

        btnDelivered.setFont(new Font("Arial", Font.PLAIN, 13));
        btnPreparing.setFont(new Font("Arial", Font.PLAIN, 13));
        btnCancelled.setFont(new Font("Arial", Font.PLAIN, 13));

        optionPanel.add(btnDelivered);
        optionPanel.add(btnPreparing);
        optionPanel.add(btnCancelled);

        // ---------- Result Table ----------
        String[] columns = {"Order ID", "Customer ID", "Customer Name",
                "Quantity", "Status", "NET Total"};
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
        scrollPane.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));

        // ---------- Button Panel ----------
        JPanel btnPanel = new JPanel();
        btnPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 15, 10));
        JButton btnStay = new JButton("Stay Here");
        JButton btnBack = new JButton("Back to Home");
        btnStay.setFont(new Font("Arial", Font.PLAIN, 14));
        btnBack.setFont(new Font("Arial", Font.PLAIN, 14));
        btnPanel.add(btnStay);
        btnPanel.add(btnBack);

        // ---------- Layout ----------
        setLayout(new BorderLayout());
        add(lblTitle, BorderLayout.NORTH);
        add(optionPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // ---------- Category Button Actions ----------
        btnDelivered.addActionListener(e -> displayOrders(tableModel, OrderStatus.DELIVERED));

        btnPreparing.addActionListener(e -> displayOrders(tableModel, OrderStatus.PREPARING));

        btnCancelled.addActionListener(e -> displayOrders(tableModel, OrderStatus.CANCELLED));

        // ---------- Stay Action ----------
        btnStay.addActionListener(e -> {
            tableModel.setRowCount(0);
        });

        // ---------- Back Action ----------
        btnBack.addActionListener(e -> goBackToHome());
    }

    private void displayOrders(DefaultTableModel tableModel, OrderStatus status) {
        tableModel.setRowCount(0);
        List<Order> orders = controller.getOrdersByStatus(status);
        if (orders.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No " + status + " orders found!",
                    "No Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        for (Order order : orders) {
            tableModel.addRow(new Object[]{
                    order.getOrderId(),
                    order.getCustomerId(),
                    order.getCustomerName(),
                    order.getBurgerQuantity(),
                    order.getOrderStatus(),
                    "Rs. " + String.format("%.2f", order.getNetTotal())
            });
        }
    }

    private void goBackToHome() {
        new HomeFrame(controller).setVisible(true);
        dispose();
    }
}