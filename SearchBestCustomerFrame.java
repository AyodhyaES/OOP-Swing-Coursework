package view;

import controller.BurgerShopController;
import model.Customer;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class SearchBestCustomerFrame extends JFrame {

    private BurgerShopController controller;
    private JFrame parentFrame;

    public SearchBestCustomerFrame(BurgerShopController controller, JFrame parentFrame) {
        this.controller = controller;
        this.parentFrame = parentFrame;
        setTitle("Search Best Customer");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);
        initUI();
    }

    private void initUI() {
        // ---------- Title ----------
        JLabel lblTitle = new JLabel("Best Customers (By Total Purchase)", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(204, 0, 0));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));

        // ---------- Result Table ----------
        String[] columns = {"Rank", "Customer ID", "Customer Name", "Total Purchase (Rs.)"};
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
        JButton btnStay = new JButton("Refresh");
        JButton btnBack = new JButton("Back to Home");
        btnStay.setFont(new Font("Arial", Font.PLAIN, 14));
        btnBack.setFont(new Font("Arial", Font.PLAIN, 14));
        btnPanel.add(btnStay);
        btnPanel.add(btnBack);

        // ---------- Layout ----------
        setLayout(new BorderLayout());
        add(lblTitle, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        // ---------- Load Data ----------
        loadBestCustomers(tableModel);

        // ---------- Refresh Action ----------
        btnStay.addActionListener(e -> {
            tableModel.setRowCount(0);
            loadBestCustomers(tableModel);
        });

        // ---------- Back Action ----------
        btnBack.addActionListener(e -> goBackToHome());
    }

    private void loadBestCustomers(DefaultTableModel tableModel) {
        List<Customer> bestCustomers = controller.getBestCustomers();
        if (bestCustomers.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "No customer data available yet!",
                    "No Data", JOptionPane.INFORMATION_MESSAGE);
            return;
        }

        int rank = 1;
        for (Customer customer : bestCustomers) {
            tableModel.addRow(new Object[]{
                    rank++,
                    customer.getCustomerId(),
                    customer.getCustomerName(),
                    String.format("%.2f", customer.getTotalPurchase())
            });
        }
    }

    private void goBackToHome() {
        new HomeFrame(controller).setVisible(true);
        dispose();
    }
}