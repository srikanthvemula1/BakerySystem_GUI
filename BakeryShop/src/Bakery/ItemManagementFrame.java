package Bakery;

import java.awt.*;
import java.awt.event.*;
import java.io.File;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class ItemManagementFrame extends JFrame implements ActionListener {

    JLabel lblTitle, lblName, lblCategory, lblPrice, lblStock, lblImage, lblPreview, bg;
    JTextField txtName, txtCategory, txtPrice, txtStock;
    JButton btnAdd, btnUpdate, btnDelete, btnClear, btnBrowse,btnback;
    JTable table;
    JScrollPane scroll;
    ImageIcon ii;
    String selectedImagePath = null;

    DefaultTableModel model;

    public ItemManagementFrame() {

        setTitle("Item Management - Sweet Crust Bakery POS 🍩");
        setSize(1700, 900);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        getContentPane().setBackground(new Color(211, 211, 211)); // Light Grey

        // ===== Title =====
        lblTitle = new JLabel("Item Management");
        lblTitle.setBounds(600, 20, 600, 60);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 40));
        lblTitle.setForeground(new Color(25, 25, 112));
        add(lblTitle);

        // ===== Labels and TextFields =====
        lblName = new JLabel("Item Name:");
        lblName.setBounds(100, 150, 200, 30);
        lblName.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(lblName);

        txtName = new JTextField();
        txtName.setBounds(300, 150, 300, 35);
        txtName.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        add(txtName);

        lblCategory = new JLabel("Category:");
        lblCategory.setBounds(100, 220, 200, 30);
        lblCategory.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(lblCategory);

        txtCategory = new JTextField();
        txtCategory.setBounds(300, 220, 300, 35);
        txtCategory.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        add(txtCategory);

        lblPrice = new JLabel("Price (₹):");
        lblPrice.setBounds(100, 290, 200, 30);
        lblPrice.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(lblPrice);

        txtPrice = new JTextField();
        txtPrice.setBounds(300, 290, 300, 35);
        txtPrice.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        add(txtPrice);

        lblStock = new JLabel("Stock Qty:");
        lblStock.setBounds(100, 360, 200, 30);
        lblStock.setFont(new Font("Segoe UI", Font.BOLD, 20));
        add(lblStock);

        txtStock = new JTextField();
        txtStock.setBounds(300, 360, 300, 35);
        txtStock.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        add(txtStock);

        lblImage = new JLabel("Image:");
        lblImage.setBounds(920, 170, 200, 30);
        lblImage.setFont(new Font("Segoe UI", Font.BOLD, 23));
        add(lblImage);

        btnBrowse = new JButton("Browse Image");
        btnBrowse.setBounds(890, 240, 160, 35);
        styleButton(btnBrowse);
        btnBrowse.addActionListener(this);
        add(btnBrowse);

        // ===== Image Preview =====
        lblPreview = new JLabel();
        lblPreview.setBounds(1100, 150, 300, 200);
        lblPreview.setBorder(BorderFactory.createLineBorder(Color.GRAY, 2));
        add(lblPreview);

        // ===== Buttons =====
        btnAdd = new JButton("Add");
        btnAdd.setBounds(700, 150, 150, 40);
        styleButton(btnAdd);
        btnAdd.addActionListener(this);
        add(btnAdd);
        
        btnback = new JButton("Back");
        btnback.setBounds(50, 60, 150, 40);
        styleButton(btnback);
        btnback.setFont(new Font("Segoe UI", Font.BOLD, 20));
        btnback.setForeground(Color.BLACK); // 👈 sets button text color to gray
        btnback.setBackground(Color.GRAY);
        
        btnback.addActionListener(this);
        add(btnback);

        btnUpdate = new JButton("Update");
        btnUpdate.setBounds(700, 220, 150, 40);
        styleButton(btnUpdate);
        btnUpdate.addActionListener(this);
        add(btnUpdate);

        btnDelete = new JButton("Delete");
        btnDelete.setBounds(700, 290, 150, 40);
        styleButton(btnDelete);
        btnDelete.addActionListener(this);
        add(btnDelete);

        btnClear = new JButton("Clear");
        btnClear.setBounds(700, 360, 150, 40);
        styleButton(btnClear);
        btnClear.addActionListener(this);
        add(btnClear);

        // ===== Table =====
        model = new DefaultTableModel(new String[]{"Item ID", "Name", "Category", "Price", "Stock Qty", "Image Path"}, 0);
        table = new JTable(model);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        table.setRowHeight(30);
        
        

        // === When user clicks on a row, show data in text fields ===
        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                int row = table.getSelectedRow();
                if (row != -1) {
                    txtName.setText(model.getValueAt(row, 1).toString());
                    txtCategory.setText(model.getValueAt(row, 2).toString());
                    txtPrice.setText(model.getValueAt(row, 3).toString());
                    txtStock.setText(model.getValueAt(row, 4).toString());
                    selectedImagePath = model.getValueAt(row, 5).toString();
                    lblPreview.setIcon(new ImageIcon(new ImageIcon(selectedImagePath).getImage()
                            .getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
                }
            }
        });

        scroll = new JScrollPane(table);
        scroll.setBounds(100, 450, 1400, 400);
        add(scroll);

        loadTableData();
        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setBackground(new Color(30, 144, 255));
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btn.setFocusPainted(false);
        btn.setBorder(BorderFactory.createLineBorder(new Color(25, 25, 112), 2));

        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                btn.setBackground(Color.YELLOW);
                btn.setForeground(Color.BLACK);
            }

            public void mouseExited(java.awt.event.MouseEvent evt) {
                btn.setBackground(new Color(30, 144, 255));
                btn.setForeground(Color.WHITE);
            }
        });
    }
    

    // ====== Action Performed ======
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnBrowse) {
            JFileChooser chooser = new JFileChooser();
            int result = chooser.showOpenDialog(this);
            if (result == JFileChooser.APPROVE_OPTION) {
                File file = chooser.getSelectedFile();
                selectedImagePath = file.getAbsolutePath();
                lblPreview.setIcon(new ImageIcon(new ImageIcon(selectedImagePath).getImage()
                        .getScaledInstance(300, 200, Image.SCALE_SMOOTH)));
            }
        }
        else if (e.getSource() == btnback)
        {
        	MainDashboardFrame cf=new MainDashboardFrame();
    		cf.setTitle("Main_frame");
    		cf.setSize(1700, 900);
    		cf.setVisible(true);
    		cf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }

        // ===== Add =====
        else if (e.getSource() == btnAdd) {
            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");

                String query = "INSERT INTO items (name, category, price, stock_qty, image_path) VALUES (?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(query);
                ps.setString(1, txtName.getText());
                ps.setString(2, txtCategory.getText());
                ps.setDouble(3, Double.parseDouble(txtPrice.getText()));
                ps.setInt(4, Integer.parseInt(txtStock.getText()));
                ps.setString(5, selectedImagePath);
                int rows = ps.executeUpdate();

                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Item Added Successfully!");
                    loadTableData();
                }
                con.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }
        
        // ===== Update =====
        else if (e.getSource() == btnUpdate) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a row to update!");
                return;
            }

            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection(
                        "jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");

                int itemId = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
                String query = "UPDATE items SET name=?, category=?, price=?, stock_qty=?, image_path=? WHERE item_id=?";
                PreparedStatement ps = con.prepareStatement(query);

                ps.setString(1, txtName.getText());
                ps.setString(2, txtCategory.getText());
                ps.setDouble(3, Double.parseDouble(txtPrice.getText()));
                ps.setInt(4, Integer.parseInt(txtStock.getText()));
                ps.setString(5, selectedImagePath);
                ps.setInt(6, itemId);

                int rows = ps.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Item Updated Successfully!");
                    loadTableData();
                }

                con.close();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        }


        // ===== Delete =====
        else if (e.getSource() == btnDelete) {
            int selectedRow = table.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(this, "Please select a row to delete!");
                return;
            }

            int confirm = JOptionPane.showConfirmDialog(this, "Are you sure you want to delete this item?", "Confirm Delete", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                try {
                    Class.forName("oracle.jdbc.driver.OracleDriver");
                    Connection con = DriverManager.getConnection(
                            "jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");

                    int itemId = Integer.parseInt(model.getValueAt(selectedRow, 0).toString());
                    String query = "DELETE FROM items WHERE item_id = ?";
                    PreparedStatement ps = con.prepareStatement(query);
                    ps.setInt(1, itemId);
                    int rows = ps.executeUpdate();

                    if (rows > 0) {
                        JOptionPane.showMessageDialog(this, "Item Deleted Successfully!");
                        loadTableData();
                    }
                    con.close();
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
                }
            }
            
        }

        // ===== Clear =====
        else if (e.getSource() == btnClear) {
            txtName.setText("");
            txtCategory.setText("");
            txtPrice.setText("");
            txtStock.setText("");
            lblPreview.setIcon(null);
        }
    }

    // ===== Load Data into Table =====
    private void loadTableData() {
        try {
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");

            model.setRowCount(0);
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery("SELECT * FROM items");

            while (rs.next()) {
                Object[] row = {
                        rs.getInt("item_id"),
                        rs.getString("name"),
                        rs.getString("category"),
                        rs.getDouble("price"),
                        rs.getInt("stock_qty"),
                        rs.getString("image_path")
                };
                model.addRow(row);
            }
            con.close();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error Loading Data: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new ItemManagementFrame();
    }
}
