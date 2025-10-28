package ui;

import javax.swing.*;
import java.awt.*;

public class MainMenu extends JFrame {

    public MainMenu() {
        setTitle("Courier Management System");
        setSize(400, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new GridLayout(6, 1, 10, 10));
        setLocationRelativeTo(null);

        JButton addCustomerBtn = new JButton("Add Customer");
        JButton viewCustomersBtn = new JButton("View All Customers");
        JButton deleteCustomerBtn = new JButton("Delete Customer");
        JButton addCourierBtn = new JButton("Add Courier");
        JButton exitBtn = new JButton("Exit");

        add(addCustomerBtn);
        add(viewCustomersBtn);
        add(deleteCustomerBtn);
        add(addCourierBtn);
        add(exitBtn);

        // Button Actions
        addCustomerBtn.addActionListener(e -> new AddCustomerFrame());
        viewCustomersBtn.addActionListener(e -> new ViewCustomersFrame());
        deleteCustomerBtn.addActionListener(e -> new DeleteCustomerFrame());
        addCourierBtn.addActionListener(e -> new AddCourierFrame());
        exitBtn.addActionListener(e -> System.exit(0));

        setVisible(true);
    }

    public static void main(String[] args) {
        new MainMenu();
    }
}
