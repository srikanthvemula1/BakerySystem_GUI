package Bakery;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import java.util.Vector;

public class OrdersTableFrame extends JFrame {

    JTable table;
    JButton j1;
    

    public OrdersTableFrame() {
        setTitle("All Customer Orders");
        setSize(1700, 900);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        getContentPane().setBackground(Color.GRAY);
        
        

        try {
            // === Database Connection ===
            Class.forName("oracle.jdbc.driver.OracleDriver");
            Connection con = DriverManager.getConnection(
                    "jdbc:oracle:thin:@localhost:1521:xe", "madhan", "root");

            // === Fetch Data ===
            String query = "SELECT order_id, customer_name, phone, order_type, flavor, order_size, price, delivery_date FROM orders";
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            // === Build Table ===
            table = new JTable(buildTableModel(rs));
            JScrollPane sp = new JScrollPane(table);
            add(sp, BorderLayout.CENTER);
            

            con.close();

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }

        setVisible(true);
    }

    // === Convert ResultSet to TableModel ===
    public static javax.swing.table.DefaultTableModel buildTableModel(ResultSet rs) throws SQLException {
        ResultSetMetaData metaData = rs.getMetaData();

        // Column names
        int columnCount = metaData.getColumnCount();
        Vector<String> columnNames = new Vector<>();
        for (int i = 1; i <= columnCount; i++) {
            columnNames.add(metaData.getColumnName(i));
        }

        // Data rows
        Vector<Vector<Object>> data = new Vector<>();
        while (rs.next()) {
            Vector<Object> vector = new Vector<>();
            for (int i = 1; i <= columnCount; i++) {
                vector.add(rs.getObject(i));
            }
            data.add(vector);
        }

        return new javax.swing.table.DefaultTableModel(data, columnNames);
    }

    // === Run Frame Independently ===
    public static void main(String[] args) {
        new OrdersTableFrame();
    }
}
