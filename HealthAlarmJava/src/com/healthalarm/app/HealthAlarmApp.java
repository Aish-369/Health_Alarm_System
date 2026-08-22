package com.healthalarm.app;

import com.healthalarm.ui.MainWindow;
import com.healthalarm.db.DBConnection;

/**
 * Main entry point for Health Alarm System application
 */
public class HealthAlarmApp {
    
    public static void main(String[] args) {
        // Test database connection
        System.out.println("=== Health Alarm System ===");
        System.out.println("Testing database connection...");
        DBConnection.testConnection();
        
        // Launch the main UI
        javax.swing.SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new MainWindow();
            }
        });
    }
}
