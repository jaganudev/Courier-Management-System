package dao;

import java.sql.*;
import java.util.*;
import model.Customer;
import db.DBConnection; // ✅ Import fixed

public class CustomerDAO {

    // ➕ Add a new customer to the database
    public void addCustomer(Customer c) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO customers(name, phone, address) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, c.getName());
            ps.setString(2, c.getPhone());
            ps.setString(3, c.getAddress());
            ps.executeUpdate();
            System.out.println("✅ Customer added successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Error adding customer: " + e.getMessage());
        }
    }

    // 📋 Retrieve all customers from the database
    public List<Customer> getAllCustomers() {
        List<Customer> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM customers";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Customer(
                    rs.getInt("customer_id"),
                    rs.getString("name"),
                    rs.getString("phone"),
                    rs.getString("address")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error retrieving customers: " + e.getMessage());
        }
        return list;
    }
}
