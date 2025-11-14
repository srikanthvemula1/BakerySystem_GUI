package Bakery;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class SalesReportFrame extends JFrame implements ActionListener {

    JLabel lblTitle, lblDate, lblMonth, lblDailyTotal, lblMonthlyTotal;
    JTextField txtDate;
    JComboBox<String> cmbMonth, cmbYear;
    JButton btnDaily, btnMonthly, btnBack;
    JTable reportTable;
    DefaultTableModel model;

    final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    final String USER = "madhan";
    final String PASS = "root";

    public SalesReportFrame() {
        setTitle("Sales Report - Sweet Crust Bakery");
        setSize(1700, 900);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(250, 245, 240));

        // ===== Title =====
        lblTitle = new JLabel("📊 Sales Report Dashboard", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 42));
        lblTitle.setBounds(0, 30, 1700, 60);
        lblTitle.setForeground(new Color(80, 40, 0));
        add(lblTitle);

        // ===== Back Button =====
        btnBack = new JButton("← Back");
        btnBack.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btnBack.setBackground(Color.GRAY);
        btnBack.setForeground(Color.WHITE);
        btnBack.setBounds(50, 40, 150, 40);
        btnBack.addActionListener(this);
        add(btnBack);

        // ===== Daily Sales Section =====
        lblDate = new JLabel("Select Date (dd-MM-yyyy):");
        lblDate.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblDate.setBounds(200, 130, 300, 40);
        add(lblDate);

        txtDate = new JTextField(new SimpleDateFormat("dd-MM-yyyy").format(new java.util.Date()));
        txtDate.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        txtDate.setBounds(500, 130, 200, 40);
        add(txtDate);

        btnDaily = new JButton("View Daily Sales");
        btnDaily.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btnDaily.setBounds(740, 130, 220, 40);
        btnDaily.setBackground(new Color(0, 102, 204));
        btnDaily.setForeground(Color.WHITE);
        btnDaily.addActionListener(this);
        add(btnDaily);

        lblDailyTotal = new JLabel("Total: ₹ 0.00 | Orders: 0");
        lblDailyTotal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblDailyTotal.setForeground(new Color(0, 102, 0));
        lblDailyTotal.setBounds(1000, 130, 500, 40);
        add(lblDailyTotal);

        // ===== Monthly Sales Section =====
        lblMonth = new JLabel("Select Month & Year:");
        lblMonth.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblMonth.setBounds(200, 200, 300, 40);
        add(lblMonth);

        cmbMonth = new JComboBox<>(new String[]{
                "01 - January", "02 - February", "03 - March", "04 - April", "05 - May", "06 - June",
                "07 - July", "08 - August", "09 - September", "10 - October", "11 - November", "12 - December"
        });
        cmbMonth.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        cmbMonth.setBounds(500, 200, 200, 40);
        add(cmbMonth);

        cmbYear = new JComboBox<>();
        int currentYear = Calendar.getInstance().get(Calendar.YEAR);
        for (int i = currentYear; i >= 2020; i--) cmbYear.addItem(String.valueOf(i));
        cmbYear.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        cmbYear.setBounds(720, 200, 150, 40);
        add(cmbYear);

        btnMonthly = new JButton("View Monthly Sales");
        btnMonthly.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btnMonthly.setBounds(890, 200, 250, 40);
        btnMonthly.setBackground(new Color(153, 102, 51));
        btnMonthly.setForeground(Color.WHITE);
        btnMonthly.addActionListener(this);
        add(btnMonthly);

        lblMonthlyTotal = new JLabel("Total: ₹ 0.00 | Orders: 0");
        lblMonthlyTotal.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblMonthlyTotal.setForeground(new Color(102, 51, 0));
        lblMonthlyTotal.setBounds(1170, 200, 500, 40);
        add(lblMonthlyTotal);

        // ===== Sales Table =====
        model = new DefaultTableModel(new String[]{"Order ID", "Customer Name", "Total Amount (₹)", "Order Date"}, 0);
        reportTable = new JTable(model);
        reportTable.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        reportTable.setRowHeight(30);

        JScrollPane sp = new JScrollPane(reportTable);
        sp.setBounds(100, 300, 1400, 500);
        add(sp);

        setVisible(true);
    }

    // === Event Handling ===
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) {
            new MainDashboardFrame().setVisible(true);
            dispose();
        } else if (e.getSource() == btnDaily) {
            loadDailySales();
        } else if (e.getSource() == btnMonthly) {
            loadMonthlySales();
        }
    }

    // === Load Daily Sales ===
    private void loadDailySales() {
        String date = txtDate.getText().trim();
        if (date.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a date!");
            return;
        }

        model.setRowCount(0);
        double total = 0;
        int count = 0;

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(
                     "SELECT order_id, customer_name, total_amount, TO_CHAR(order_date, 'DD-MM-YYYY') " +
                             "FROM live_orders WHERE TO_CHAR(order_date, 'DD-MM-YYYY') = ?")) {

            ps.setString(1, date);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getString(4)
                });
                total += rs.getDouble(3);
                count++;
            }

            lblDailyTotal.setText("Total: ₹ " + String.format("%.2f", total) + " | Orders: " + count);

            if (count == 0)
                JOptionPane.showMessageDialog(this, "No sales found for " + date);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading daily sales: " + ex.getMessage());
        }
    }

    // === Load Monthly Sales ===
    private void loadMonthlySales() {
        String month = cmbMonth.getSelectedItem().toString().substring(0, 2);
        String year = cmbYear.getSelectedItem().toString();
        model.setRowCount(0);

        double total = 0;
        int count = 0;

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(
                     "SELECT order_id, customer_name, total_amount, TO_CHAR(order_date, 'DD-MM-YYYY') " +
                             "FROM live_orders WHERE TO_CHAR(order_date, 'MM') = ? AND TO_CHAR(order_date, 'YYYY') = ? ORDER BY order_date DESC")) {

            ps.setString(1, month);
            ps.setString(2, year);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getString(1),
                        rs.getString(2),
                        rs.getDouble(3),
                        rs.getString(4)
                });
                total += rs.getDouble(3);
                count++;
            }

            lblMonthlyTotal.setText("Total: ₹ " + String.format("%.2f", total) + " | Orders: " + count);

            if (count == 0)
                JOptionPane.showMessageDialog(this, "No sales found for " + cmbMonth.getSelectedItem() + " " + year);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading monthly sales: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new SalesReportFrame();
    }
}
