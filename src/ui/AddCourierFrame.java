package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import dao.CourierDAO;
import model.Courier;

public class AddCourierFrame extends JFrame {

    private JTextField senderIdField, receiverField, destinationField, weightField, statusField, dateField;
    private CourierDAO courierDAO = new CourierDAO();

    public AddCourierFrame() {
        setTitle("Add Courier");
        setSize(400, 350);
        setLayout(new GridLayout(8, 2, 10, 10));
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        JLabel senderLabel = new JLabel("Sender ID:");
        JLabel receiverLabel = new JLabel("Receiver Name:");
        JLabel destinationLabel = new JLabel("Destination:");
        JLabel weightLabel = new JLabel("Weight (kg):");
        JLabel statusLabel = new JLabel("Status:");
        JLabel dateLabel = new JLabel("Booking Date (YYYY-MM-DD):");

        senderIdField = new JTextField();
        receiverField = new JTextField();
        destinationField = new JTextField();
        weightField = new JTextField();
        statusField = new JTextField("Pending");
        dateField = new JTextField();

        JButton addBtn = new JButton("Add Courier");
        JButton clearBtn = new JButton("Clear");

        add(senderLabel); add(senderIdField);
        add(receiverLabel); add(receiverField);
        add(destinationLabel); add(destinationField);
        add(weightLabel); add(weightField);
        add(statusLabel); add(statusField);
        add(dateLabel); add(dateField);
        add(addBtn); add(clearBtn);

        // Button Actions
        addBtn.addActionListener(e -> {
            try {
                int senderId = Integer.parseInt(senderIdField.getText());
                String receiver = receiverField.getText();
                String destination = destinationField.getText();
                double weight = Double.parseDouble(weightField.getText());
                String status = statusField.getText();
                String date = dateField.getText();

                Courier c = new Courier(0, senderId, receiver, destination, weight, status, date);
                courierDAO.addCourier(c);
                JOptionPane.showMessageDialog(this, "Courier added successfully!");
                clearFields();
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage());
            }
        });

        clearBtn.addActionListener(e -> clearFields());

        setVisible(true);
    }

    private void clearFields() {
        senderIdField.setText("");
        receiverField.setText("");
        destinationField.setText("");
        weightField.setText("");
        statusField.setText("Pending");
        dateField.setText("");
    }
}
