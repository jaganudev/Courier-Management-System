package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;
import db.DBConnection;

public class DeleteCustomerFrame extends JFrame {

    private JTextField idField;

    public DeleteCustomerFrame() {
        setTitle("Delete Customer");
        setSize(350, 200);
        setLayout(new GridLayout(3, 2, 10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel idLabel = new JLabel("Customer ID:");
        idField = new JTextField();
        JButton deleteBtn = new JButton("Delete");
        JButton clearBtn = new JButton("Clear");

        add(idLabel); add(idField);
        add(deleteBtn); add(clearBtn);

        deleteBtn.addActionListener(e -> deleteCustomer());
        clearBtn.addActionListener(e -> idField.setText(""));

        setVisible(true);
    }

    private void deleteCustomer() {
        try (Connection conn = DBConnection.getConnection()) {
            int id = Integer.parseInt(idField.getText());
            String sql = "DELETE FROM customers WHERE customer_id = ?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, id);
            int rows = ps.executeUpdate();

            if (rows > 0) {
                JOptionPane.showMessageDialog(this, "Customer deleted successfully!");
            } else {
                JOptionPane.showMessageDialog(this, "No customer found with that ID.");
            }

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
        }
    }
}
