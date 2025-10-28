package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import dao.CustomerDAO;
import model.Customer;

public class AddCustomerFrame extends JFrame {

    private JTextField nameField, phoneField, addressField;
    private CustomerDAO customerDAO = new CustomerDAO();

    public AddCustomerFrame() {
        setTitle("Add Customer");
        setSize(400, 250);
        setLayout(new GridLayout(5, 2, 10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel nameLabel = new JLabel("Name:");
        JLabel phoneLabel = new JLabel("Phone:");
        JLabel addressLabel = new JLabel("Address:");

        nameField = new JTextField();
        phoneField = new JTextField();
        addressField = new JTextField();

        JButton addBtn = new JButton("Add");
        JButton clearBtn = new JButton("Clear");

        add(nameLabel); add(nameField);
        add(phoneLabel); add(phoneField);
        add(addressLabel); add(addressField);
        add(addBtn); add(clearBtn);

        // Add Customer Action
        addBtn.addActionListener(e -> {
            String name = nameField.getText();
            String phone = phoneField.getText();
            String address = addressField.getText();

            if (name.isEmpty() || phone.isEmpty() || address.isEmpty()) {
                JOptionPane.showMessageDialog(this, "All fields are required!");
                return;
            }

            Customer c = new Customer(0, name, phone, address);
            customerDAO.addCustomer(c);
            JOptionPane.showMessageDialog(this, "Customer added successfully!");
            nameField.setText("");
            phoneField.setText("");
            addressField.setText("");
        });

        clearBtn.addActionListener(e -> {
            nameField.setText("");
            phoneField.setText("");
            addressField.setText("");
        });

        setVisible(true);
    }
}
