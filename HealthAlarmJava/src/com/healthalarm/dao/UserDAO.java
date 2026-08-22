package com.healthalarm.dao;

import com.healthalarm.db.DBConnection;
import com.healthalarm.model.User;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for User table
 *
 * NOTE: Connection comes from DBConnection.getConnection() and is a shared, long-lived
 * connection managed by DBConnection -- it must NOT be closed here. Only the
 * PreparedStatement/Statement/ResultSet opened by each method are closed.
 */
public class UserDAO {

    /**
     * Insert a new user into the database
     * @param user User object to insert
     * @return true if insertion is successful, false otherwise
     */
    public boolean insertUser(User user) {
        String query = "INSERT INTO users (name, age, gender, contact_no, address) VALUES (?, ?, ?, ?, ?)";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, user.getName());
            pstmt.setInt(2, user.getAge());
            pstmt.setString(3, user.getGender());
            pstmt.setString(4, user.getContactNo());
            pstmt.setString(5, user.getAddress());

            int rowsInserted = pstmt.executeUpdate();
            return rowsInserted > 0;

        } catch (SQLException e) {
            System.out.println("Error inserting user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get all users from the database
     * @return List of User objects
     */
    public List<User> getAllUsers() {
        List<User> users = new ArrayList<>();
        String query = "SELECT * FROM users ORDER BY user_id DESC";
        Connection conn = DBConnection.getConnection();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            while (rs.next()) {
                User user = new User(
                    rs.getInt("user_id"),
                    rs.getString("name"),
                    rs.getInt("age"),
                    rs.getString("gender"),
                    rs.getString("contact_no"),
                    rs.getString("address")
                );
                user.setCreatedAt(rs.getTimestamp("created_at"));
                users.add(user);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving users: " + e.getMessage());
            e.printStackTrace();
        }
        return users;
    }

    /**
     * Get a specific user by ID
     * @param userId User ID to search for
     * @return User object or null if not found
     */
    public User getUserById(int userId) {
        String query = "SELECT * FROM users WHERE user_id = ?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {
            pstmt.setInt(1, userId);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    User user = new User(
                        rs.getInt("user_id"),
                        rs.getString("name"),
                        rs.getInt("age"),
                        rs.getString("gender"),
                        rs.getString("contact_no"),
                        rs.getString("address")
                    );
                    user.setCreatedAt(rs.getTimestamp("created_at"));
                    return user;
                }
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving user: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Update user information
     * @param user User object with updated information
     * @return true if update is successful, false otherwise
     */
    public boolean updateUser(User user) {
        String query = "UPDATE users SET name=?, age=?, gender=?, contact_no=?, address=? WHERE user_id=?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setString(1, user.getName());
            pstmt.setInt(2, user.getAge());
            pstmt.setString(3, user.getGender());
            pstmt.setString(4, user.getContactNo());
            pstmt.setString(5, user.getAddress());
            pstmt.setInt(6, user.getUserId());

            int rowsUpdated = pstmt.executeUpdate();
            return rowsUpdated > 0;

        } catch (SQLException e) {
            System.out.println("Error updating user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Delete a user by ID
     * @param userId User ID to delete
     * @return true if deletion is successful, false otherwise
     */
    public boolean deleteUser(int userId) {
        String query = "DELETE FROM users WHERE user_id = ?";
        Connection conn = DBConnection.getConnection();

        try (PreparedStatement pstmt = conn.prepareStatement(query)) {

            pstmt.setInt(1, userId);
            int rowsDeleted = pstmt.executeUpdate();
            return rowsDeleted > 0;

        } catch (SQLException e) {
            System.out.println("Error deleting user: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    /**
     * Get total count of users
     * @return Number of users in database
     */
    public int getUserCount() {
        String query = "SELECT COUNT(*) as count FROM users";
        Connection conn = DBConnection.getConnection();

        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(query)) {

            if (rs.next()) {
                return rs.getInt("count");
            }

        } catch (SQLException e) {
            System.out.println("Error counting users: " + e.getMessage());
            e.printStackTrace();
        }
        return 0;
    }
}
