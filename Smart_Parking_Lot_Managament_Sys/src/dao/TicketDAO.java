package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import management.ParkingTicket;
import management.Vehicle;
import management.Vehicle_type;

public class TicketDAO {

    // car parks: add a row
    public int insertTicket(ParkingTicket t) throws SQLException {
        String sql = "INSERT INTO parking_ticket (plate, owner_name, vehicle_type, spot_id, entry_time) VALUES (?, ?, ?, ?, ?)";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, t.getVehicle().getlicenseplate());
            ps.setString(2, t.getVehicle().getownername());
            ps.setString(3, t.getVehicle().gettype().toString());
            ps.setInt(4, t.getspotid());
            ps.setTimestamp(5, Timestamp.valueOf(t.getentrytime()));

            return ps.executeUpdate();
        }
    }

    // car leaves: fill in the exit columns of the open row
    public int updateOnExit(ParkingTicket t) throws SQLException {
        String sql = "UPDATE parking_ticket SET exit_time = ?, hours_billed = ?, fee = ? WHERE plate = ? AND exit_time IS NULL";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setTimestamp(1, Timestamp.valueOf(t.getexittime()));
            ps.setLong(2, t.gethoursbilled());
            ps.setDouble(3, t.getfee());
            ps.setString(4, t.getVehicle().getlicenseplate());

            return ps.executeUpdate();
        }
    }

    // NEW: all vehicles still parked
    public List<ParkingTicket> findOpenTickets() throws SQLException {
        List<ParkingTicket> list = new ArrayList<>();
        String sql = "SELECT plate, owner_name, vehicle_type, spot_id, entry_time FROM parking_ticket WHERE exit_time IS NULL";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Vehicle v = new Vehicle(
                        rs.getString("plate"),
                        Vehicle_type.valueOf(rs.getString("vehicle_type")),
                        rs.getString("owner_name"));
                ParkingTicket t = new ParkingTicket(
                        v,
                        rs.getInt("spot_id"),
                        rs.getTimestamp("entry_time").toLocalDateTime());
                list.add(t);
            }
        }
        return list;
    }
    public double getTodayRevenue() throws SQLException {
        String sql = "SELECT COALESCE(SUM(fee), 0) FROM parking_ticket WHERE DATE(exit_time) = CURDATE()";

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                return rs.getDouble(1);    
            }
            return 0;
        }
    }
}