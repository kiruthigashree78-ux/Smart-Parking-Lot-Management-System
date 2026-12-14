package dao;

import java.sql.*;
import java.util.Scanner;

public class DB_connection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the plate: ");
        String plate = sc.next().toUpperCase();

        String sql = "SELECT * FROM parking_ticket WHERE plate = ? AND exit_time IS NULL";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, plate);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Found: " + rs.getString("owner_name") + ", spot " + rs.getInt("spot_id"));
                } else {
                    System.out.println("No parked vehicle with that plate");
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}