package Bakery;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class LoginFrame extends JFrame implements ActionListener {

    JTextField txtAdminUser, txtCashierUser;
    JPasswordField txtAdminPass, txtCashierPass;
    JButton btnAdminLogin, btnCashierLogin;

    public LoginFrame() {
        setTitle("Bakery Shop Login");
        setSize(1700, 900);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        getContentPane().setBackground(Color.WHITE);

        // ===== Left Panel (Image Section) =====
        JLabel lblImage = new JLabel();
        lblImage.setBounds(0, 0, 850, 800); // half frame for image
        ImageIcon icon = new ImageIcon("C:\\Users\\MADHAN\\eclipse-workspace\\BakeryShop\\Bakeryimg\\ChatGPT Image Nov 7, 2025, 07_10_06 PM.png");

        // Scale image to fit label
        Image img = icon.getImage().getScaledInstance(lblImage.getWidth(), lblImage.getHeight(), Image.SCALE_SMOOTH);
        lblImage.setIcon(new ImageIcon(img));
        add(lblImage);

        // ===== Right Panel (Login Section) =====
        JPanel panelRight = new JPanel();
        panelRight.setBounds(850, 0, 850, 900);
        panelRight.setLayout(null);
        panelRight.setBackground(Color.WHITE);
        add(panelRight);

        // ===== Admin Login Section =====
        JLabel lblAdminTitle = new JLabel("Bakery Shop Management - Admin Login");
        lblAdminTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblAdminTitle.setBounds(80, 40, 700, 40);
        panelRight.add(lblAdminTitle);

        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblUser.setBounds(70, 110, 150, 30);
        panelRight.add(lblUser);

        txtAdminUser = new JTextField();
        txtAdminUser.setBounds(70, 150, 600, 45);
        txtAdminUser.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        panelRight.add(txtAdminUser);

        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblPass.setBounds(70, 210, 150, 30);
        panelRight.add(lblPass);
        
        

        txtAdminPass = new JPasswordField();
        txtAdminPass.setBounds(70, 260, 600, 45);
        txtAdminPass.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        panelRight.add(txtAdminPass);

        btnAdminLogin = new JButton("ADMIN LOGIN");
        btnAdminLogin.setBounds(70, 350, 230, 50);
        btnAdminLogin.setBackground(new Color(139, 69, 19)); // Brown color
        btnAdminLogin.setForeground(Color.WHITE);
        btnAdminLogin.setFont(new Font("Segoe UI", Font.BOLD, 22));
        btnAdminLogin.setFocusPainted(false);
        btnAdminLogin.addActionListener(this);
        panelRight.add(btnAdminLogin);

        // ===== Cashier Login Section (Below Admin) =====
        JLabel lblCashierTitle = new JLabel("Cashier Login");
        lblCashierTitle.setFont(new Font("Segoe UI", Font.BOLD, 26));
        lblCashierTitle.setBounds(80, 430, 300, 40);
        panelRight.add(lblCashierTitle);

        JLabel lblCashierUser = new JLabel("Username");
        lblCashierUser.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblCashierUser.setBounds(70, 500, 150, 30);
        panelRight.add(lblCashierUser);

        txtCashierUser = new JTextField();
        txtCashierUser.setBounds(70, 550, 600, 45);
        txtCashierUser.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        panelRight.add(txtCashierUser);

        JLabel lblCashierPass = new JLabel("Password");
        lblCashierPass.setFont(new Font("Segoe UI", Font.PLAIN, 20));
        lblCashierPass.setBounds(70, 600, 150, 30);
        panelRight.add(lblCashierPass);

        txtCashierPass = new JPasswordField();
        txtCashierPass.setBounds(70, 650, 600, 45);
        txtCashierPass.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        panelRight.add(txtCashierPass);

        btnCashierLogin = new JButton("CASHIER LOGIN");
        btnCashierLogin.setBounds(70, 720, 230, 50);
        btnCashierLogin.setBackground(new Color(34, 139, 34)); // Green
        btnCashierLogin.setForeground(Color.WHITE);
        btnCashierLogin.setFont(new Font("Segoe UI", Font.BOLD, 22));
        btnCashierLogin.setFocusPainted(false);
        btnCashierLogin.addActionListener(this);
        panelRight.add(btnCashierLogin);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        // ===== Admin Login =====
        if (e.getSource() == btnAdminLogin) {
            String username = txtAdminUser.getText();
            String password = new String(txtAdminPass.getPassword());

            try {
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");
                PreparedStatement psmt = con.prepareStatement("SELECT * FROM admin WHERE username=? AND password=?");
                psmt.setString(1, username);
                psmt.setString(2, password);

                ResultSet rs = psmt.executeQuery();

                if (rs.next()) {
                    JOptionPane.showMessageDialog(null, "✅ Admin Login Successful! Welcome back 🎉", "Success", JOptionPane.INFORMATION_MESSAGE);
                    this.dispose();
                    MainDashboardFrame tf = new MainDashboardFrame();
                    tf.setTitle("Admin Dashboard");
                    tf.setSize(1700, 900);
                    tf.setVisible(true);
                    tf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                } else {
                    JOptionPane.showMessageDialog(null, "❌ Login Failed! Invalid Admin credentials!", "Error", JOptionPane.ERROR_MESSAGE);
                }

                rs.close();
                psmt.close();
                con.close();

            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(null, "⚠️ Error connecting to database!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }

        // ===== Cashier Login =====
        if (e.getSource() == btnCashierLogin) {
            String cashierUser = txtCashierUser.getText();
            String cashierPass = new String(txtCashierPass.getPassword());

            if (cashierUser.equals("ram") && cashierPass.equals("ram123")) {
                JOptionPane.showMessageDialog(null, "✅ Cashier Login Successful! Welcome Ram 🧁", "Success", JOptionPane.INFORMATION_MESSAGE);
                this.dispose();

                // For now, open MainDashboardFrame (you can replace with Cashier frame later)
                CustomerOrdersFrame cf = new CustomerOrdersFrame();
                cf.setTitle("Cashier Dashboard");
                cf.setSize(1700, 900);
                cf.setVisible(true);
                cf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            } else {
                JOptionPane.showMessageDialog(null, "❌ Invalid Cashier credentials!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    public static void main(String[] args) {
        new LoginFrame().setVisible(true);
    }
}
