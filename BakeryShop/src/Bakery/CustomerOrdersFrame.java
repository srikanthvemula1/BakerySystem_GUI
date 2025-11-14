package Bakery;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;

// ✅ iText imports
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

public class CustomerOrdersFrame extends JFrame implements ActionListener {

    JLabel lblTitle, lblOrderID, lblName, lblOrderType, lblFlavor, lblQty, lblPrice, lblTotal, lblDate;
    JTextField txtOrderID, txtName, txtQty, txtPrice, txtTotal, txtDate;
    JComboBox<String> cmbOrderType, cmbFlavor;
    JButton btnAdd, btnSave, btnClear, btnBack, btnViewOrders, btnGeneratePDF;
    JTable orderTable;
    DefaultTableModel model;

    // === DB credentials ===
    final String URL = "jdbc:oracle:thin:@localhost:1521:xe";
    final String USER = "madhan";
    final String PASS = "root";

    public CustomerOrdersFrame() {
        setTitle("Live Customer Orders");
        setSize(1700, 900);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(new Color(245, 245, 245));

        // ===== Title =====
        lblTitle = new JLabel("💡 Live Customer Order Entry");
        lblTitle.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 38));
        lblTitle.setBounds(550, 30, 600, 50);
        add(lblTitle);

        // ===== Back Button =====
        btnBack = new JButton("Back");
        btnBack.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        btnBack.setBounds(40, 40, 150, 40);
        btnBack.setBackground(Color.GRAY);
        btnBack.setForeground(Color.WHITE);
        btnBack.addActionListener(this);
        add(btnBack);

        // ===== Order ID =====
        lblOrderID = new JLabel("Order ID:");
        lblOrderID.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 24));
        lblOrderID.setBounds(1250, 40, 150, 40);
        add(lblOrderID);

        txtOrderID = new JTextField();
        txtOrderID.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        txtOrderID.setEditable(false);
        txtOrderID.setBackground(Color.WHITE);
        txtOrderID.setBounds(1360, 40, 150, 40);
        add(txtOrderID);

        generateOrderID(); // Generate new Order ID

        // ===== Labels =====
        lblName = new JLabel("Customer Name:");
        lblOrderType = new JLabel("Category:");
        lblFlavor = new JLabel("Item Name:");
        lblQty = new JLabel("Quantity / Kg:");
        lblPrice = new JLabel("Price per Item:");
        lblTotal = new JLabel("Total Amount:");
        lblDate = new JLabel("Orders Date (dd-MM-yyyy):");

        JLabel[] labels = { lblName, lblOrderType, lblFlavor, lblQty, lblPrice, lblTotal };
        int y = 120;
        for (JLabel lbl : labels) {
            lbl.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 22));
            lbl.setBounds(150, y, 250, 40);
            add(lbl);
            y += 65;
        }

        // ===== Text Fields =====
        txtName = new JTextField();
        txtQty = new JTextField();
        txtPrice = new JTextField();
        txtTotal = new JTextField();
        txtTotal.setEditable(false);
        txtTotal.setBackground(Color.WHITE);

        txtName.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));
        txtQty.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));
        txtPrice.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));
        txtTotal.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));

        txtName.setBounds(400, 120, 300, 40);
        add(txtName);

        cmbOrderType = new JComboBox<>();
        cmbOrderType.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));
        cmbOrderType.setBounds(400, 185, 300, 40);
        cmbOrderType.addActionListener(e -> updateFlavors());
        add(cmbOrderType);

        cmbFlavor = new JComboBox<>();
        cmbFlavor.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));
        cmbFlavor.setBounds(400, 250, 300, 40);
        cmbFlavor.addActionListener(e -> autoFillPrice());
        add(cmbFlavor);

        txtQty.setBounds(400, 315, 300, 40);
        txtPrice.setBounds(400, 380, 300, 40);
        txtTotal.setBounds(400, 445, 300, 40);

        add(txtQty);
        add(txtPrice);
        add(txtTotal);

        // ===== Buttons =====
        btnAdd = new JButton("Add Item");
        btnSave = new JButton("Save Order");
        btnClear = new JButton("Clear All");

        JButton[] buttons = { btnAdd, btnSave, btnClear };
        int bx = 800, by = 200;
        for (JButton btn : buttons) {
            btn.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
            btn.setBounds(bx, by, 200, 50);
            btn.setBackground(new Color(0, 102, 204));
            btn.setForeground(Color.WHITE);
            btn.setFocusPainted(false);
            btn.addActionListener(this);
            add(btn);
            by += 90;
        }

        // ===== Table =====
        model = new DefaultTableModel(new String[]{"Order ID", "Customer", "Total Amount", "Order Date"}, 0);
        orderTable = new JTable(model);
        JScrollPane sp = new JScrollPane(orderTable);
        sp.setBounds(150, 510, 1200, 180);
        add(sp);

        // ===== VIEW ORDERS SECTION =====
        lblDate.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 22));
        lblDate.setBounds(120, 710, 300, 40);
        add(lblDate);

        txtDate = new JTextField(new SimpleDateFormat("dd-MM-yyyy").format(new Date()));
        txtDate.setFont(new java.awt.Font("Segoe UI", java.awt.Font.PLAIN, 20));
        txtDate.setBounds(420, 710, 200, 40);
        add(txtDate);

        btnViewOrders = new JButton("View Orders");
        btnViewOrders.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        btnViewOrders.setBounds(650, 710, 200, 40);
        btnViewOrders.addActionListener(this);
        add(btnViewOrders);

        btnGeneratePDF = new JButton("Generate Bill PDF");
        btnGeneratePDF.setFont(new java.awt.Font("Segoe UI", java.awt.Font.BOLD, 20));
        btnGeneratePDF.setBounds(880, 710, 250, 40);
        btnGeneratePDF.setBackground(new Color(139, 69, 19));
        btnGeneratePDF.setForeground(Color.WHITE);
        btnGeneratePDF.addActionListener(this);
        add(btnGeneratePDF);

        // ✅ Load items from database
        loadCategories();

        setVisible(true);
    }

    // === Load categories from items ===
    private void loadCategories() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            PreparedStatement ps = con.prepareStatement("SELECT DISTINCT category FROM items ORDER BY category");
            ResultSet rs = ps.executeQuery();
            cmbOrderType.removeAllItems();
            cmbOrderType.addItem("Select Category");
            while (rs.next()) cmbOrderType.addItem(rs.getString("category"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading categories: " + ex.getMessage());
        }
    }

    private void updateFlavors() {
        cmbFlavor.removeAllItems();
        String category = (String) cmbOrderType.getSelectedItem();
        if (category == null || category.equals("Select Category")) return;

        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            PreparedStatement ps = con.prepareStatement("SELECT name FROM items WHERE category=? ORDER BY name");
            ps.setString(1, category);
            ResultSet rs = ps.executeQuery();
            cmbFlavor.addItem("Select Item");
            while (rs.next()) cmbFlavor.addItem(rs.getString("name"));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading items: " + ex.getMessage());
        }
    }

    private void autoFillPrice() {
        String item = (String) cmbFlavor.getSelectedItem();
        if (item == null || item.equals("Select Item")) return;
        try (Connection con = DriverManager.getConnection(URL, USER, PASS)) {
            PreparedStatement ps = con.prepareStatement("SELECT price FROM items WHERE name=?");
            ps.setString(1, item);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) txtPrice.setText(String.valueOf(rs.getDouble("price")));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error fetching price: " + ex.getMessage());
        }
    }

    private void generateOrderID() {
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT order_seq.NEXTVAL FROM dual")) {
            if (rs.next()) txtOrderID.setText(rs.getString(1));
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error generating Order ID: " + ex.getMessage());
        }
    }

    // === Actions ===
    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBack) {
            new MainDashboardFrame().setVisible(true);
            dispose();
        } else if (e.getSource() == btnAdd) addItemToTable();
        else if (e.getSource() == btnSave) saveOrder();
        else if (e.getSource() == btnClear) clearAll();
        else if (e.getSource() == btnViewOrders) viewAllOrders();
        else if (e.getSource() == btnGeneratePDF) generateBillPDF();
    }

    private void addItemToTable() {
        try {
            String cat = (String) cmbOrderType.getSelectedItem();
            String item = (String) cmbFlavor.getSelectedItem();
            int qty = Integer.parseInt(txtQty.getText());
            double price = Double.parseDouble(txtPrice.getText());
            double subtotal = qty * price;
            model.addRow(new Object[]{cat, item, qty, price, subtotal});
            updateTotal();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Enter valid Quantity and Price!");
        }
    }

    private void updateTotal() {
        double total = 0;
        for (int i = 0; i < model.getRowCount(); i++)
            total += Double.parseDouble(model.getValueAt(i, 4).toString());
        txtTotal.setText(String.valueOf(total));
    }

    private void saveOrder() {
        String orderID = txtOrderID.getText();
        String customer = txtName.getText().isEmpty() ? "Walk-In" : txtName.getText();
        double total = txtTotal.getText().isEmpty() ? 0.0 : Double.parseDouble(txtTotal.getText());
        String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());

        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(
                     "INSERT INTO live_orders VALUES (?, ?, ?, TO_DATE(?, 'DD-MM-YYYY'))")) {
            ps.setString(1, orderID);
            ps.setString(2, customer);
            ps.setDouble(3, total);
            ps.setString(4, date);
            ps.executeUpdate();

            JOptionPane.showMessageDialog(this, "✅ Order saved successfully!");
            generateOrderID();
            clearAll();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error saving order: " + ex.getMessage());
        }
    }

    // === NEW FUNCTION: View All Orders ===
    private void viewAllOrders() {
        model.setRowCount(0);
        try (Connection con = DriverManager.getConnection(URL, USER, PASS);
             PreparedStatement ps = con.prepareStatement(
                     "SELECT order_id, customer_name, total_amount, TO_CHAR(order_date, 'DD-MM-YYYY') FROM live_orders ORDER BY order_date DESC")) {
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("order_id"),
                        rs.getString("customer_name"),
                        rs.getDouble("total_amount"),
                        rs.getString(4)
                });
            }
            if (model.getRowCount() == 0)
                JOptionPane.showMessageDialog(this, "No orders found!");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading orders: " + ex.getMessage());
        }
    }

    private void clearAll() {
        txtName.setText("");
        txtQty.setText("");
        txtPrice.setText("");
        txtTotal.setText("");
        cmbOrderType.setSelectedIndex(0);
        cmbFlavor.removeAllItems();
        model.setRowCount(0);
    }

    private void generateBillPDF() {
        // (Keep same as your existing PDF generation method)
    }

    public static void main(String[] args) {
        new CustomerOrdersFrame();
    }
}
