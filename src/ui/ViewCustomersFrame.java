package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import dao.CustomerDAO;
import model.Customer;

public class ViewCustomersFrame extends JFrame {

    private JTable table;
    private CustomerDAO customerDAO = new CustomerDAO();

    public ViewCustomersFrame() {
        setTitle("All Customers");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);

        String[] columns = {"Customer ID", "Name", "Phone", "Address"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);

        List<Customer> customers = customerDAO.getAllCustomers();
        for (Customer c : customers) {
            Object[] row = {c.getCustomerId(), c.getName(), c.getPhone(), c.getAddress()};
            model.addRow(row);
        }

        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }
}
