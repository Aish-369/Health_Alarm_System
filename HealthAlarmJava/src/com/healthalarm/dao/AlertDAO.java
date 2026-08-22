package com.healthalarm.dao;

import com.healthalarm.db.DBConnection;
import com.healthalarm.model.Alert;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Alert table
 *
 * NOTE: Connection comes from DBConnection.getConnection() and is a shared, long-lived
 * connection managed by DBConnection -- it must NOT be closed here. Only the
 * PreparedStatement/Statement/ResultSet opened by each method are closed.
 */
public class AlertDAO {

    /**
     * Insert a new alert into the database
     * @param alert Alert object to insert
     * @return true if insertion is successful, false otherwise
     */
    public boolean insertAlert(Alert alert) {
        String query = "INSERT INTO alerts (user_id, alert_type, alert_time, description) VALUES (?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, alert.getUserId());
            pstmt.setString(2, alert.getAlertType());
            pstmt.setTimestamp(3, alert.getAlertTime());
            pstmt.setString(4, alert.getDescription());

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("Error inserting alert: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get all alerts from the database
     * @return List of Alert objects
     */
    public List<Alert> getAllAlerts() {
        List<Alert> alerts = new ArrayList<>();
        String query = "SELECT * FROM alerts ORDER BY alert_time DESC";
        Connection conn = DBConnection.getConnection();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                Alert alert = new Alert(
                    rs.getInt("alert_id"),
                    rs.getInt("user_id"),
                    rs.getString("alert_type"),
                    rs.getTimestamp("alert_time"),
                    rs.getString("description")
                );
                alert.setCreatedAt(rs.getTimestamp("created_at"));
                alerts.add(alert);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving alerts: " + e.getMessage());
            e.printStackTrace();
        }
        return alerts;
    }

    /**
     * Get alerts for a specific user
     * @param userId User ID to search for
     * @return List of Alert objects for the user
     */
    public List<Alert> getAlertsByUserId(int userId) {
        List<Alert> alerts = new ArrayList<>();
        String query = "SELECT * FROM alerts WHERE user_id = ? ORDER BY alert_time DESC";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    Alert alert = new Alert(
                        rs.getInt("alert_id"),
                        rs.getInt("user_id"),
                        rs.getString("alert_type"),
                        rs.getTimestamp("alert_time"),
                        rs.getString("description")
                    );
                    alert.setCreatedAt(rs.getTimestamp("created_at"));
                    alerts.add(alert);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving alerts by user: " + e.getMessage());
            e.printStackTrace();
        }
        return alerts;
    }

    /**
     * Get a specific alert by ID
     * @param alertId Alert ID to search for
     * @return Alert object or null if not found
     */
    public Alert getAlertById(int alertId) {
        String query = "SELECT * FROM alerts WHERE alert_id = ?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, alertId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    Alert alert = new Alert(
                        rs.getInt("alert_id"),
                        rs.getInt("user_id"),
                        rs.getString("alert_type"),
                        rs.getTimestamp("alert_time"),
                        rs.getString("description")
                    );
                    alert.setCreatedAt(rs.getTimestamp("created_at"));
                    return alert;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving alert: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Update alert information
     * @param alert Alert object with updated information
     * @return true if update is successful, false otherwise
     */
    public boolean updateAlert(Alert alert) {
        String query = "UPDATE alerts SET user_id=?, alert_type=?, alert_time=?, description=? WHERE alert_id=?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, alert.getUserId());
            pstmt.setString(2, alert.getAlertType());
            pstmt.setTimestamp(3, alert.getAlertTime());
            pstmt.setString(4, alert.getDescription());
            pstmt.setInt(5, alert.getAlertId());

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            System.out.println("Error updating alert: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete an alert by ID
     * @param alertId Alert ID to delete
     * @return true if deletion is successful, false otherwise
     */
    public boolean deleteAlert(int alertId) {
        String query = "DELETE FROM alerts WHERE alert_id = ?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, alertId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting alert: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }
}
