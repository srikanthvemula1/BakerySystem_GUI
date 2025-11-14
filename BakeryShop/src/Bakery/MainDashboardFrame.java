package Bakery;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MainDashboardFrame extends JFrame implements ActionListener {

    JButton btnItems, btnStock, btnReport, btnLogout;
    ImageIcon backgroundImage;

    public MainDashboardFrame() {
        setTitle("Sweet Crust Bakery POS ");
        setSize(1700, 900);
        setLayout(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // ===== Background Image =====
        backgroundImage = new ImageIcon("C:\\Users\\MADHAN\\eclipse-workspace\\BakeryShop\\Bakeryimg\\ChatGPT Image Nov 9, 2025, 09_16_21 AM.png");
        JLabel bgLabel = new JLabel(new ImageIcon(backgroundImage.getImage().getScaledInstance(1700, 900, Image.SCALE_SMOOTH)));
        bgLabel.setBounds(0, 0, 1700, 900);
        add(bgLabel);

        // ===== Title Label =====
        JLabel lblTitle = new JLabel("Sweet Crust Bakery POS 🍩", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 42));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(0, 40, 1700, 60);
        bgLabel.add(lblTitle);

        // ===== Button Panel =====
        JPanel panelButtons = new JPanel();
        panelButtons.setLayout(new GridLayout(2, 2, 100, 60)); // 2x2 grid for balance
        panelButtons.setOpaque(false);
        panelButtons.setBounds(450, 250, 800, 400);
        bgLabel.add(panelButtons);

        // ===== Buttons =====
        btnItems = createGlossyButton("  Manage Items");
        btnStock = createGlossyButton("  Stock Management");
        btnReport = createGlossyButton("  Sales Report");
        btnLogout = createGlossyButton("  Logout");

        // Add buttons to panel
        panelButtons.add(btnItems);
        panelButtons.add(btnStock);
        panelButtons.add(btnReport);
        panelButtons.add(btnLogout);

        // ===== Action Listeners =====
        btnItems.addActionListener(this);
        btnStock.addActionListener(this);
        btnReport.addActionListener(this);
        btnLogout.addActionListener(this);

        setVisible(true);
    }

    // ===== Glossy Button Design =====
    private JButton createGlossyButton(String text) {
        JButton btn = new JButton(text) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Gradient background (light brown glossy)
                Color top = new Color(245, 205, 160);
                Color bottom = new Color(200, 145, 90);
                GradientPaint gp = new GradientPaint(0, 0, top, 0, getHeight(), bottom);
                g2.setPaint(gp);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 25, 25);

                // Gloss shine on top
                GradientPaint shine = new GradientPaint(0, 0, new Color(255, 255, 255, 100),
                                                        0, getHeight() / 2, new Color(255, 255, 255, 0));
                g2.setPaint(shine);
                g2.fillRoundRect(0, 0, getWidth(), getHeight() / 2, 25, 25);

                // Border shadow
                g2.setColor(new Color(100, 60, 20, 100));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 25, 25);

                super.paintComponent(g2);
                g2.dispose();
            }
        };

        btn.setOpaque(false);
        btn.setContentAreaFilled(false);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 26));
        btn.setForeground(Color.BLACK);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setHorizontalAlignment(SwingConstants.CENTER);
        btn.setMargin(new Insets(10, 10, 10, 10));

        // Hover effect
        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setForeground(new Color(80, 40, 0));
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setForeground(Color.BLACK);
            }
        });

        return btn;
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnItems) {
            ItemManagementFrame mf = new ItemManagementFrame();
            mf.setTitle("Item Management");
            mf.setSize(1700, 900);
            mf.setVisible(true);
            mf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        } else if (e.getSource() == btnStock) {
            JOptionPane.showMessageDialog(this, "Opening Stock Management Frame...");
            StockManagementFrame sf = new StockManagementFrame();
            sf.setTitle("Stock Management");
            sf.setSize(1700, 900);
            sf.setVisible(true);
            sf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        } else if (e.getSource() == btnReport) {
            JOptionPane.showMessageDialog(this, "Opening Sales Report Frame...");
            SalesReportFrame rf = new SalesReportFrame();
            rf.setTitle("Sales Report");
            rf.setSize(1700, 900);
            rf.setVisible(true);
            rf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        } else if (e.getSource() == btnLogout) {
            int confirm = JOptionPane.showConfirmDialog(this, "Do you want to logout?", "Logout", JOptionPane.YES_NO_OPTION);
            if (confirm == JOptionPane.YES_OPTION) {
                LoginFrame lf = new LoginFrame();
                lf.setTitle("Login");
                lf.setSize(1700, 900);
                lf.setVisible(true);
                lf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            }
        }
    }

    public static void main(String[] args) {
        new MainDashboardFrame();
    }
}
