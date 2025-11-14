package Bakery;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class StockManagementFrame extends JFrame implements ActionListener {

    JLabel lblTitle, lblName, lblQty, lblUnit;
    JTextField txtName, txtQty, txtUnit;
    JButton btnAdd, btnUpdate, btnDelete, btnClear,btnback;
    JTable table;
    JScrollPane scroll;
    DefaultTableModel model;

    public StockManagementFrame() {
        setTitle("Stock Management - Sweet Crust Bakery 🍞");
        setSize(1700, 900);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.GRAY);
        setLocationRelativeTo(null);

        // ===== Title =====
        lblTitle = new JLabel("Stock Management");
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 40));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(600, 30, 600, 60);
        add(lblTitle);

        // ===== Labels =====
        lblName = new JLabel("Ingredient Name:");
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblName.setForeground(Color.WHITE);
        lblName.setBounds(130, 150, 250, 40);
        add(lblName);

        lblQty = new JLabel("Quantity:");
        lblQty.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblQty.setForeground(Color.WHITE);
        lblQty.setBounds(130, 220, 250, 40);
        add(lblQty);

        lblUnit = new JLabel("Unit (kg/ltr/pcs):");
        lblUnit.setFont(new Font("Segoe UI", Font.BOLD, 22));
        lblUnit.setForeground(Color.WHITE);
        lblUnit.setBounds(130, 290, 250, 40);
        add(lblUnit);

        // ===== TextFields =====
        txtName = new JTextField();
        txtName.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        txtName.setBounds(400, 150, 300, 40);
        add(txtName);

        txtQty = new JTextField();
        txtQty.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        txtQty.setBounds(400, 220, 300, 40);
        add(txtQty);

        txtUnit = new JTextField();
        txtUnit.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        txtUnit.setBounds(400, 290, 300, 40);
        add(txtUnit);

        // ===== Buttons =====
        btnAdd = createButton("Add", 130, 400);
        btnUpdate = createButton("Update", 320, 400);
        btnDelete = createButton("Delete", 520, 400);
        btnClear = createButton("Clear", 320, 500);
        btnback = createButton("Back",40,70);
        btnback.addActionListener(this);
        
        
        add(btnback);

        add(btnAdd);
        add(btnUpdate);
        add(btnDelete);
        add(btnClear);

        // ===== Table =====
        model = new DefaultTableModel(new String[]{"ID", "Name", "Quantity", "Unit"}, 0);
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        table.setRowHeight(30);

        scroll = new JScrollPane(table);
        scroll.setBounds(780, 120, 730, 600);
        add(scroll);

        loadTableData();

        // ===== Listeners =====
        btnAdd.addActionListener(this);
        btnUpdate.addActionListener(this);
        btnDelete.addActionListener(this);
        btnClear.addActionListener(this);

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    txtName.setText(model.getValueAt(row, 1).toString());
                    txtQty.setText(model.getValueAt(row, 2).toString());
                    txtUnit.setText(model.getValueAt(row, 3).toString());
                }
            }
        });

        setVisible(true);
    }

    // ===== Create Button Method =====
    private JButton createButton(String text, int x, int y) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btn.setBounds(x, y, 150, 45);
        btn.setBackground(new Color(0, 102, 204));
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(25, 25, 112), 2));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.YELLOW);
                btn.setForeground(Color.BLACK);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(0, 102, 204));
                btn.setForeground(Color.WHITE);
            }
        });
        return btn;
    }

    // ===== Load Table Data =====
    private void loadTableData() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");
            model.setRowCount(0);

            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM ingredients");

            while (rs.next()) {
                int qty = rs.getInt("quantity");
                model.addRow(new Object[]{
                        rs.getInt("id"),
                        rs.getString("name"),
                        qty,
                        rs.getString("unit")
                });

                // Low stock alert
                if (qty < 5) {
                    JOptionPane.showMessageDialog(this,
                            "⚠️ Warning: Low stock for " + rs.getString("name") + " (" + qty + " " + rs.getString("unit") + ")",
                            "Low Stock Alert", JOptionPane.WARNING_MESSAGE);
                }
            }
            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error loading data: " + ex.getMessage());
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");

            if (e.getSource() == btnAdd) {
                PreparedStatement ps = con.prepareStatement("INSERT INTO ingredients (id, name, quantity, unit) VALUES (ingredients_seq.NEXTVAL, ?, ?, ?)");
                ps.setString(1, txtName.getText());
                ps.setInt(2, Integer.parseInt(txtQty.getText()));
                ps.setString(3, txtUnit.getText());
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Ingredient Added Successfully!");
                loadTableData();
            }
            else if (e.getSource() == btnback)
            {
            	MainDashboardFrame cf=new MainDashboardFrame();
        		cf.setTitle("Main_frame");
        		cf.setSize(1700, 900);
        		cf.setVisible(true);
        		cf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            }


            else if (e.getSource() == btnUpdate) {
                int row = table.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select an ingredient to update!");
                    return;
                }
                int id = Integer.parseInt(model.getValueAt(row, 0).toString());
                PreparedStatement ps = con.prepareStatement("UPDATE ingredients SET name=?, quantity=?, unit=? WHERE id=?");
                ps.setString(1, txtName.getText());
                ps.setInt(2, Integer.parseInt(txtQty.getText()));
                ps.setString(3, txtUnit.getText());
                ps.setInt(4, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Ingredient Updated Successfully!");
                loadTableData();
            }

            else if (e.getSource() == btnDelete) {
                int row = table.getSelectedRow();
                if (row == -1) {
                    JOptionPane.showMessageDialog(this, "Select an ingredient to delete!");
                    return;
                }
                int id = Integer.parseInt(model.getValueAt(row, 0).toString());
                PreparedStatement ps = con.prepareStatement("DELETE FROM ingredients WHERE id=?");
                ps.setInt(1, id);
                ps.executeUpdate();
                JOptionPane.showMessageDialog(this, "Ingredient Deleted Successfully!");
                loadTableData();
            }

            else if (e.getSource() == btnClear) {
                txtName.setText("");
                txtQty.setText("");
                txtUnit.setText("");
            }

            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new StockManagementFrame();
    }
}
