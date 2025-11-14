package Bakery;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.io.FileOutputStream;

// ✅ Import only what you need from iText to avoid Font conflict
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.Font;
import com.itextpdf.text.Font.FontFamily;

public class SalesBillingFrame extends JFrame implements ActionListener {

    JLabel lblTitle, lblOrderId, lblBillDate, lblName, lblPhone, lblType, lblFlavor, lblSize, lblPrice, lblQty, lblTotal, lblTax, lblFinal;
    JTextField txtOrderId, txtBillDate, txtName, txtPhone, txtType, txtFlavor, txtSize, txtPrice, txtQty, txtTotal, txtTax, txtFinal;
    JButton btnFetch, btnCalculate, btnClear, btnGenerateBill,btnback;

    public SalesBillingFrame() {
        setTitle("Sales & Billing Frame");
        setSize(1700, 900);
        setLayout(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.GRAY);

        lblTitle = new JLabel("Sales & Billing");
        lblTitle.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 40));
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setBounds(650, 40, 400, 50);
        add(lblTitle);

        // === LABELS ===
        int x = 400, y = 150, gap = 50;
        java.awt.Font labelFont = new java.awt.Font("Arial", java.awt.Font.BOLD, 20);

        lblOrderId = new JLabel("Order ID:");
        lblOrderId.setFont(labelFont);
        lblOrderId.setForeground(Color.WHITE);
        lblOrderId.setBounds(x, y, 200, 30);
        add(lblOrderId);

        // === BILL DATE ===
        lblBillDate = new JLabel("Bill Date:");
        lblBillDate.setFont(labelFont);
        lblBillDate.setForeground(Color.WHITE);
        lblBillDate.setBounds(x, y + gap, 200, 30);
        add(lblBillDate);

        lblName = new JLabel("Customer Name:");
        lblName.setFont(labelFont);
        lblName.setForeground(Color.WHITE);
        lblName.setBounds(x, y + gap * 2, 200, 30);
        add(lblName);

        lblPhone = new JLabel("Phone:");
        lblPhone.setFont(labelFont);
        lblPhone.setForeground(Color.WHITE);
        lblPhone.setBounds(x, y + gap * 3, 200, 30);
        add(lblPhone);

        lblType = new JLabel("Order Type:");
        lblType.setFont(labelFont);
        lblType.setForeground(Color.WHITE);
        lblType.setBounds(x, y + gap * 4, 200, 30);
        add(lblType);

        lblFlavor = new JLabel("Flavor:");
        lblFlavor.setFont(labelFont);
        lblFlavor.setForeground(Color.WHITE);
        lblFlavor.setBounds(x, y + gap * 5, 200, 30);
        add(lblFlavor);

        lblSize = new JLabel("Size:");
        lblSize.setFont(labelFont);
        lblSize.setForeground(Color.WHITE);
        lblSize.setBounds(x, y + gap * 6, 200, 30);
        add(lblSize);

        lblPrice = new JLabel("Unit Price:");
        lblPrice.setFont(labelFont);
        lblPrice.setForeground(Color.WHITE);
        lblPrice.setBounds(x, y + gap * 7, 200, 30);
        add(lblPrice);

        lblQty = new JLabel("Quantity:");
        lblQty.setFont(labelFont);
        lblQty.setForeground(Color.WHITE);
        lblQty.setBounds(x, y + gap * 8, 200, 30);
        add(lblQty);

        lblTotal = new JLabel("Subtotal:");
        lblTotal.setFont(labelFont);
        lblTotal.setForeground(Color.WHITE);
        lblTotal.setBounds(x, y + gap * 9, 200, 30);
        add(lblTotal);

        lblTax = new JLabel("Tax (5%):");
        lblTax.setFont(labelFont);
        lblTax.setForeground(Color.WHITE);
        lblTax.setBounds(x, y + gap * 10, 200, 30);
        add(lblTax);

        lblFinal = new JLabel("Final Total:");
        lblFinal.setFont(labelFont);
        lblFinal.setForeground(Color.WHITE);
        lblFinal.setBounds(x, y + gap * 11, 200, 30);
        add(lblFinal);

        // === TEXTFIELDS ===
        txtOrderId = new JTextField();
        txtOrderId.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtOrderId.setBounds(700, y, 300, 30);
        add(txtOrderId);

        txtBillDate = new JTextField();
        txtBillDate.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtBillDate.setBounds(700, y + gap, 300, 30);
        txtBillDate.setEditable(false);
        add(txtBillDate);

        // set current date automatically
        SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
        txtBillDate.setText(sdf.format(new java.util.Date()));

        txtName = new JTextField();
        txtName.setEditable(false);
        txtName.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtName.setBounds(700, y + gap * 2, 300, 30);
        add(txtName);

        txtPhone = new JTextField();
        txtPhone.setEditable(false);
        txtPhone.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtPhone.setBounds(700, y + gap * 3, 300, 30);
        add(txtPhone);

        txtType = new JTextField();
        txtType.setEditable(false);
        txtType.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtType.setBounds(700, y + gap * 4, 300, 30);
        add(txtType);

        txtFlavor = new JTextField();
        txtFlavor.setEditable(false);
        txtFlavor.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtFlavor.setBounds(700, y + gap * 5, 300, 30);
        add(txtFlavor);

        txtSize = new JTextField();
        txtSize.setEditable(false);
        txtSize.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtSize.setBounds(700, y + gap * 6, 300, 30);
        add(txtSize);

        txtPrice = new JTextField();
        txtPrice.setEditable(false);
        txtPrice.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtPrice.setBounds(700, y + gap * 7, 300, 30);
        add(txtPrice);

        txtQty = new JTextField();
        txtQty.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtQty.setBounds(700, y + gap * 8, 300, 30);
        add(txtQty);

        txtTotal = new JTextField();
        txtTotal.setEditable(false);
        txtTotal.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtTotal.setBounds(700, y + gap * 9, 300, 30);
        add(txtTotal);

        txtTax = new JTextField();
        txtTax.setEditable(false);
        txtTax.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtTax.setBounds(700, y + gap * 10, 300, 30);
        add(txtTax);

        txtFinal = new JTextField();
        txtFinal.setEditable(false);
        txtFinal.setFont(new java.awt.Font("Arial", java.awt.Font.PLAIN, 18));
        txtFinal.setBounds(700, y + gap * 11, 300, 30);
        add(txtFinal);

        // === BUTTONS ===
        java.awt.Font btnFont = new java.awt.Font("Arial", java.awt.Font.BOLD, 20);

        btnFetch = new JButton("Fetch Order");
        btnFetch.setFont(btnFont);
        btnFetch.setBounds(1050, 150, 200, 40);
        btnFetch.addActionListener(this);
        add(btnFetch);
        
        btnback = new JButton("BACK");
        btnback.setFont(btnFont);
        btnback.setBounds(40, 50, 200, 40);
        btnback.addActionListener(this);
        add(btnback);

        btnCalculate = new JButton("Calculate Bill");
        btnCalculate.setFont(btnFont);
        btnCalculate.setBounds(1050, 250, 200, 40);
        btnCalculate.addActionListener(this);
        add(btnCalculate);

        btnGenerateBill = new JButton("Generate Bill");
        btnGenerateBill.setFont(btnFont);
        btnGenerateBill.setBounds(1050, 350, 200, 40);
        btnGenerateBill.addActionListener(this);
        add(btnGenerateBill);

        btnClear = new JButton("Clear");
        btnClear.setFont(btnFont);
        btnClear.setBounds(1050, 450, 200, 40);
        btnClear.addActionListener(this);
        add(btnClear);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == btnFetch) {
            try {
                int id = Integer.parseInt(txtOrderId.getText());
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");
                PreparedStatement ps = con.prepareStatement("SELECT * FROM orders WHERE order_id=?");
                ps.setInt(1, id);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    txtName.setText(rs.getString("customer_name"));
                    txtPhone.setText(rs.getString("phone"));
                    txtType.setText(rs.getString("order_type"));
                    txtFlavor.setText(rs.getString("flavor"));
                    txtSize.setText(rs.getString("order_size"));
                    txtPrice.setText(rs.getString("price"));
                } else {
                    JOptionPane.showMessageDialog(this, "Order not found!");
                }
                con.close();
            } catch (Exception ae) {
                ae.printStackTrace();
            }
        }
        if (e.getSource() == btnback)
        {
        	MainDashboardFrame cf=new MainDashboardFrame();
    		cf.setTitle("Main_frame");
    		cf.setSize(1700, 900);
    		cf.setVisible(true);
    		cf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        }


        if (e.getSource() == btnCalculate) {
            if (txtPrice.getText().isEmpty() || txtQty.getText().isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fetch order and enter quantity first!");
                return;
            }

            double price = Double.parseDouble(txtPrice.getText());
            int qty = Integer.parseInt(txtQty.getText());
            double total = price * qty;
            double tax = total * 0.05;
            double finalAmt = total + tax;

            DecimalFormat df = new DecimalFormat("0.00");
            txtTotal.setText(df.format(total));
            txtTax.setText(df.format(tax));
            txtFinal.setText(df.format(finalAmt));
        }

        if (e.getSource() == btnGenerateBill) {
            generatePDF();

            try {
                Class.forName("oracle.jdbc.driver.OracleDriver");
                Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");

                String sql = "INSERT INTO sales (sale_id, customer_name, phone, items, total_amount, tax, final_amount, sale_date) "
                        + "VALUES (sale_seq.NEXTVAL, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement ps = con.prepareStatement(sql);

                ps.setString(1, txtName.getText());
                ps.setString(2, txtPhone.getText());
                ps.setString(3, txtFlavor.getText() + " " + txtType.getText());
                ps.setDouble(4, Double.parseDouble(txtTotal.getText()));
                ps.setDouble(5, Double.parseDouble(txtTax.getText()));
                ps.setDouble(6, Double.parseDouble(txtFinal.getText()));

                // parse bill date into SQL date
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
                java.util.Date utilDate = sdf.parse(txtBillDate.getText());
                ps.setDate(7, new java.sql.Date(utilDate.getTime()));

                int rows = ps.executeUpdate();

                if (rows > 0) {
                    Statement st = con.createStatement();
                    ResultSet rs = st.executeQuery("SELECT sale_seq.CURRVAL FROM dual");
                    if (rs.next()) {
                        int billId = rs.getInt(1);
                        JOptionPane.showMessageDialog(this, "✅ Bill saved successfully!\nBill ID: " + billId);
                    }
                }

                con.close();

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error saving sale: " + ex.getMessage());
            }

        }

        if (e.getSource() == btnClear) {
            txtOrderId.setText("");
            txtBillDate.setText(new SimpleDateFormat("dd-MM-yyyy").format(new java.util.Date()));
            txtName.setText("");
            txtPhone.setText("");
            txtType.setText("");
            txtFlavor.setText("");
            txtSize.setText("");
            txtPrice.setText("");
            txtQty.setText("");
            txtTotal.setText("");
            txtTax.setText("");
            txtFinal.setText("");
        }
    }

    // === PDF GENERATION METHOD ===
    private void generatePDF() {
        try {
            String fileName = "Bill_Order_" + txtOrderId.getText() + ".pdf";
            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(fileName));

            document.open();
            Font titleFont = new Font(FontFamily.HELVETICA, 22, Font.BOLD);
            Font normalFont = new Font(FontFamily.HELVETICA, 14, Font.NORMAL);

            document.add(new Paragraph("BILL RECEIPT", titleFont));
            document.add(new Paragraph("------------------------------------------------------------", normalFont));
            document.add(new Paragraph("Order ID: " + txtOrderId.getText(), normalFont));
            document.add(new Paragraph("Bill Date: " + txtBillDate.getText(), normalFont));
            document.add(new Paragraph("Customer Name: " + txtName.getText(), normalFont));
            document.add(new Paragraph("Phone: " + txtPhone.getText(), normalFont));
            document.add(new Paragraph("Order Type: " + txtType.getText(), normalFont));
            document.add(new Paragraph("Flavor: " + txtFlavor.getText(), normalFont));
            document.add(new Paragraph("Size: " + txtSize.getText(), normalFont));
            document.add(new Paragraph("Unit Price: " + txtPrice.getText(), normalFont));
            document.add(new Paragraph("Quantity: " + txtQty.getText(), normalFont));
            document.add(new Paragraph("Subtotal: " + txtTotal.getText(), normalFont));
            document.add(new Paragraph("Tax (5%): " + txtTax.getText(), normalFont));
            document.add(new Paragraph("Final Total: " + txtFinal.getText(), normalFont));
            document.add(new Paragraph("------------------------------------------------------------", normalFont));
            document.add(new Paragraph("Thank you for shopping with us!", new Font(FontFamily.HELVETICA, 14, Font.ITALIC)));

            document.close();

            JOptionPane.showMessageDialog(this, "PDF Bill Generated Successfully!\nSaved as: " + fileName);
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error while generating PDF: " + ex.getMessage());
        }
    }

    public static void main(String[] args) {
        new SalesBillingFrame();
    }
}
