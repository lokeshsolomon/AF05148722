package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import util.DBConnection;

public class TicketDAO {

    public void bookTicket(int passengerId, int trainId) {

        String checkSeats = "SELECT seats_available FROM trains WHERE train_id=?";
        String updateSeats = "UPDATE trains SET seats_available = seats_available - 1 WHERE train_id=?";
        String insertTicket = "INSERT INTO tickets (passenger_id, train_id) VALUES (?, ?)";

        try (Connection con = DBConnection.getConnection()) {

            // Check seats
            PreparedStatement ps1 = con.prepareStatement(checkSeats);
            ps1.setInt(1, trainId);
            ResultSet rs = ps1.executeQuery();

            if (rs.next() && rs.getInt("seats_available") > 0) {

                // Update seat
                PreparedStatement ps2 = con.prepareStatement(updateSeats);
                ps2.setInt(1, trainId);
                ps2.executeUpdate();

                // Insert ticket
                PreparedStatement ps3 = con.prepareStatement(insertTicket);
                ps3.setInt(1, passengerId);
                ps3.setInt(2, trainId);
                ps3.executeUpdate();

                System.out.println("Ticket booked successfully!");

            } else {
                System.out.println("No seats available!");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}