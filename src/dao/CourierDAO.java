package dao;

import java.sql.*;
import java.util.*;
import model.Courier;
import db.DBConnection; // ✅ Import fixed

public class CourierDAO {

    // ➕ Add a new courier
    public void addCourier(Courier c) {
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "INSERT INTO couriers(sender_id, receiver_name, destination, weight, status, booking_date) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, c.getSenderId());
            ps.setString(2, c.getReceiverName());
            ps.setString(3, c.getDestination());
            ps.setDouble(4, c.getWeight());
            ps.setString(5, c.getStatus());
            ps.setString(6, c.getBookingDate());
            ps.executeUpdate();
            System.out.println("✅ Courier added successfully!");
        } catch (SQLException e) {
            System.out.println("❌ Error adding courier: " + e.getMessage());
        }
    }

    // 📋 Retrieve all couriers
    public List<Courier> getAllCouriers() {
        List<Courier> list = new ArrayList<>();
        try (Connection conn = DBConnection.getConnection()) {
            String sql = "SELECT * FROM couriers";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                list.add(new Courier(
                    rs.getInt("courier_id"),
                    rs.getInt("sender_id"),
                    rs.getString("receiver_name"),
                    rs.getString("destination"),
                    rs.getDouble("weight"),
                    rs.getString("status"),
                    rs.getString("booking_date")
                ));
            }
        } catch (SQLException e) {
            System.out.println("❌ Error retrieving couriers: " + e.getMessage());
        }
        return list;
    }
}
