package com.healthalarm.dao;

import com.healthalarm.db.DBConnection;
import com.healthalarm.model.HealthData;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for HealthData table
 *
 * NOTE: Connection comes from DBConnection.getConnection() and is a shared, long-lived
 * connection managed by DBConnection -- it must NOT be closed here. Only the
 * PreparedStatement/Statement/ResultSet opened by each method are closed.
 */
public class HealthDataDAO {

    /**
     * Insert a new health data record into the database
     * @param healthData HealthData object to insert
     * @return true if insertion is successful, false otherwise
     */
    public boolean insertHealthData(HealthData healthData) {
        String query = "INSERT INTO health_data (user_id, heart_rate, blood_pressure, temperature, glucose_level, timestamp, notes) VALUES (?, ?, ?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, healthData.getUserId());
            pstmt.setInt(2, healthData.getHeartRate());
            pstmt.setString(3, healthData.getBloodPressure());
            pstmt.setFloat(4, healthData.getTemperature());
            pstmt.setInt(5, healthData.getGlucoseLevel());
            pstmt.setTimestamp(6, healthData.getTimestamp());
            pstmt.setString(7, healthData.getNotes());

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("Error inserting health data: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get all health data records from the database
     * @return List of HealthData objects
     */
    public List<HealthData> getAllHealthData() {
        List<HealthData> healthDataList = new ArrayList<>();
        String query = "SELECT * FROM health_data ORDER BY timestamp DESC";
        Connection conn = DBConnection.getConnection();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                HealthData hd = new HealthData(
                    rs.getInt("record_id"),
                    rs.getInt("user_id"),
                    rs.getInt("heart_rate"),
                    rs.getString("blood_pressure"),
                    rs.getFloat("temperature"),
                    rs.getInt("glucose_level"),
                    rs.getTimestamp("timestamp"),
                    rs.getString("notes")
                );
                hd.setCreatedAt(rs.getTimestamp("created_at"));
                healthDataList.add(hd);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving health data: " + e.getMessage());
            e.printStackTrace();
        }
        return healthDataList;
    }

    /**
     * Get health data records for a specific user
     * @param userId User ID to search for
     * @return List of HealthData objects for the user
     */
    public List<HealthData> getHealthDataByUserId(int userId) {
        List<HealthData> healthDataList = new ArrayList<>();
        String query = "SELECT * FROM health_data WHERE user_id = ? ORDER BY timestamp DESC";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    HealthData hd = new HealthData(
                        rs.getInt("record_id"),
                        rs.getInt("user_id"),
                        rs.getInt("heart_rate"),
                        rs.getString("blood_pressure"),
                        rs.getFloat("temperature"),
                        rs.getInt("glucose_level"),
                        rs.getTimestamp("timestamp"),
                        rs.getString("notes")
                    );
                    hd.setCreatedAt(rs.getTimestamp("created_at"));
                    healthDataList.add(hd);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving health data by user: " + e.getMessage());
            e.printStackTrace();
        }
        return healthDataList;
    }

    /**
     * Get a specific health data record by ID
     * @param recordId Record ID to search for
     * @return HealthData object or null if not found
     */
    public HealthData getHealthDataById(int recordId) {
        String query = "SELECT * FROM health_data WHERE record_id = ?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, recordId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    HealthData hd = new HealthData(
                        rs.getInt("record_id"),
                        rs.getInt("user_id"),
                        rs.getInt("heart_rate"),
                        rs.getString("blood_pressure"),
                        rs.getFloat("temperature"),
                        rs.getInt("glucose_level"),
                        rs.getTimestamp("timestamp"),
                        rs.getString("notes")
                    );
                    hd.setCreatedAt(rs.getTimestamp("created_at"));
                    return hd;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving health data: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Update health data record
     * @param healthData HealthData object with updated information
     * @return true if update is successful, false otherwise
     */
    public boolean updateHealthData(HealthData healthData) {
        String query = "UPDATE health_data SET user_id=?, heart_rate=?, blood_pressure=?, temperature=?, glucose_level=?, timestamp=?, notes=? WHERE record_id=?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, healthData.getUserId());
            pstmt.setInt(2, healthData.getHeartRate());
            pstmt.setString(3, healthData.getBloodPressure());
            pstmt.setFloat(4, healthData.getTemperature());
            pstmt.setInt(5, healthData.getGlucoseLevel());
            pstmt.setTimestamp(6, healthData.getTimestamp());
            pstmt.setString(7, healthData.getNotes());
            pstmt.setInt(8, healthData.getRecordId());

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            System.out.println("Error updating health data: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete a health data record by ID
     * @param recordId Record ID to delete
     * @return true if deletion is successful, false otherwise
     */
    public boolean deleteHealthData(int recordId) {
        String query = "DELETE FROM health_data WHERE record_id = ?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, recordId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting health data: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get latest health data for a specific user
     * @param userId User ID to search for
     * @param limit Number of records to retrieve
     * @return List of latest HealthData objects for the user
     */
    public List<HealthData> getLatestHealthData(int userId, int limit) {
        List<HealthData> healthDataList = new ArrayList<>();
        String query = "SELECT * FROM health_data WHERE user_id = ? ORDER BY timestamp DESC LIMIT ?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, userId);
            pstmt.setInt(2, limit);

            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) {
                    HealthData hd = new HealthData(
                        rs.getInt("record_id"),
                        rs.getInt("user_id"),
                        rs.getInt("heart_rate"),
                        rs.getString("blood_pressure"),
                        rs.getFloat("temperature"),
                        rs.getInt("glucose_level"),
                        rs.getTimestamp("timestamp"),
                        rs.getString("notes")
                    );
                    hd.setCreatedAt(rs.getTimestamp("created_at"));
                    healthDataList.add(hd);
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving latest health data: " + e.getMessage());
            e.printStackTrace();
        }
        return healthDataList;
    }
}
