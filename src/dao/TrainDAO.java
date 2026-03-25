package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import model.Train;
import util.DBConnection;

public class TrainDAO {

    public void addTrain(Train train) {
        String query = "INSERT INTO trains (train_name, source, destination, seats_available) VALUES (?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query)) {

            ps.setString(1, train.getTrainName());
            ps.setString(2, train.getSource());
            ps.setString(3, train.getDestination());
            ps.setInt(4, train.getSeats());

            ps.executeUpdate();
            System.out.println("Train added successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void viewTrains() {
        String query = "SELECT * FROM trains";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getInt("train_id") + " | " +
                        rs.getString("train_name") + " | " +
                        rs.getString("source") + " → " +
                        rs.getString("destination") + " | Seats: " +
                        rs.getInt("seats_available")
                );
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}