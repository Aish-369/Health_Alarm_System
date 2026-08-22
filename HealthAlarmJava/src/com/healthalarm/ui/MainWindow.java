package com.healthalarm.ui;

import com.healthalarm.dao.UserDAO;
import com.healthalarm.dao.AlertDAO;
import com.healthalarm.dao.HealthDataDAO;
import com.healthalarm.model.User;
import com.healthalarm.model.Alert;
import com.healthalarm.model.HealthData;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.Timestamp;
import java.util.List;

/**
 * Main UI window for Health Alarm System
 */
public class MainWindow extends JFrame {

    private static final long serialVersionUID = 1L;

    private transient UserDAO userDAO;
    private transient AlertDAO alertDAO;
    private transient HealthDataDAO healthDataDAO;

    private JTabbedPane tabbedPane;
    private JTable usersTable;
    private JTable alertsTable;
    private JTable healthDataTable;

    private JLabel usersStatusLabel;
    private JLabel alertsStatusLabel;
    private JLabel healthDataStatusLabel;

    public MainWindow() {
        setTitle("Health Alarm System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(true);

        // Initialize DAOs
        userDAO = new UserDAO();
        alertDAO = new AlertDAO();
        healthDataDAO = new HealthDataDAO();

        // Initialize UI components
        initializeComponents();

        setVisible(true);
    }

    private void initializeComponents() {
        // Create tabbed pane
        tabbedPane = new JTabbedPane();

        // Add tabs
        tabbedPane.addTab("Users", createUsersPanel());
        tabbedPane.addTab("Alerts", createAlertsPanel());
        tabbedPane.addTab("Health Data", createHealthDataPanel());
        tabbedPane.addTab("Add User", createAddUserPanel());
        tabbedPane.addTab("Add Alert", createAddAlertPanel());
        tabbedPane.addTab("Add Health Data", createAddHealthDataPanel());

        add(tabbedPane, BorderLayout.CENTER);
    }

    // ==================== USERS TAB ====================
    private JPanel createUsersPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Create table
        usersTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(usersTable);

        // Create button panel
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Refresh");
        JButton deleteButton = new JButton("Delete Selected");

        refreshButton.addActionListener(e -> loadUsersData());
        deleteButton.addActionListener(e -> deleteSelectedUser());

        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);

        usersStatusLabel = new JLabel(" ");

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(usersStatusLabel, BorderLayout.NORTH);

        // Load initial data
        loadUsersData();

        return panel;
    }

    private void loadUsersData() {
        List<User> users = userDAO.getAllUsers();

        // Create table model
        String[] columns = {"User ID", "Name", "Age", "Gender", "Contact No", "Address"};
        Object[][] data = new Object[users.size()][6];

        for (int i = 0; i < users.size(); i++) {
            User user = users.get(i);
            data[i][0] = user.getUserId();
            data[i][1] = user.getName();
            data[i][2] = user.getAge();
            data[i][3] = user.getGender();
            data[i][4] = user.getContactNo();
            data[i][5] = user.getAddress();
        }

        usersTable.setModel(new DefaultTableModel(data, columns) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        usersStatusLabel.setText("Loaded " + users.size() + " users from database");
    }

    private void deleteSelectedUser() {
        int selectedRow = usersTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a user to delete");
            return;
        }

        int userId = (int) usersTable.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete user with ID " + userId + "?");

        if (confirm == JOptionPane.YES_OPTION) {
            if (userDAO.deleteUser(userId)) {
                JOptionPane.showMessageDialog(this, "User deleted successfully");
                loadUsersData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete user");
            }
        }
    }

    // ==================== ALERTS TAB ====================
    private JPanel createAlertsPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Create table
        alertsTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(alertsTable);

        // Create button panel
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Refresh");
        JButton deleteButton = new JButton("Delete Selected");

        refreshButton.addActionListener(e -> loadAlertsData());
        deleteButton.addActionListener(e -> deleteSelectedAlert());

        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);

        alertsStatusLabel = new JLabel(" ");

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(alertsStatusLabel, BorderLayout.NORTH);

        // Load initial data
        loadAlertsData();

        return panel;
    }

    private void loadAlertsData() {
        List<Alert> alerts = alertDAO.getAllAlerts();

        // Create table model
        String[] columns = {"Alert ID", "User ID", "Alert Type", "Alert Time", "Description"};
        Object[][] data = new Object[alerts.size()][5];

        for (int i = 0; i < alerts.size(); i++) {
            Alert alert = alerts.get(i);
            data[i][0] = alert.getAlertId();
            data[i][1] = alert.getUserId();
            data[i][2] = alert.getAlertType();
            data[i][3] = alert.getAlertTime();
            data[i][4] = alert.getDescription();
        }

        alertsTable.setModel(new DefaultTableModel(data, columns) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        alertsStatusLabel.setText("Loaded " + alerts.size() + " alerts from database");
    }

    private void deleteSelectedAlert() {
        int selectedRow = alertsTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select an alert to delete");
            return;
        }

        int alertId = (int) alertsTable.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete alert with ID " + alertId + "?");

        if (confirm == JOptionPane.YES_OPTION) {
            if (alertDAO.deleteAlert(alertId)) {
                JOptionPane.showMessageDialog(this, "Alert deleted successfully");
                loadAlertsData();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete alert");
            }
        }
    }

    // ==================== HEALTH DATA TAB ====================
    private JPanel createHealthDataPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        // Create table
        healthDataTable = new JTable();
        JScrollPane scrollPane = new JScrollPane(healthDataTable);

        // Create button panel
        JPanel buttonPanel = new JPanel();
        JButton refreshButton = new JButton("Refresh");
        JButton deleteButton = new JButton("Delete Selected");

        refreshButton.addActionListener(e -> loadHealthDataAll());
        deleteButton.addActionListener(e -> deleteSelectedHealthData());

        buttonPanel.add(refreshButton);
        buttonPanel.add(deleteButton);

        healthDataStatusLabel = new JLabel(" ");

        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);
        panel.add(healthDataStatusLabel, BorderLayout.NORTH);

        // Load initial data
        loadHealthDataAll();

        return panel;
    }

    private void loadHealthDataAll() {
        List<HealthData> healthDataList = healthDataDAO.getAllHealthData();

        // Create table model
        String[] columns = {"Record ID", "User ID", "Heart Rate", "Blood Pressure", "Temperature", "Glucose Level", "Timestamp"};
        Object[][] data = new Object[healthDataList.size()][7];

        for (int i = 0; i < healthDataList.size(); i++) {
            HealthData hd = healthDataList.get(i);
            data[i][0] = hd.getRecordId();
            data[i][1] = hd.getUserId();
            data[i][2] = hd.getHeartRate();
            data[i][3] = hd.getBloodPressure();
            data[i][4] = hd.getTemperature();
            data[i][5] = hd.getGlucoseLevel();
            data[i][6] = hd.getTimestamp();
        }

        healthDataTable.setModel(new DefaultTableModel(data, columns) {
            private static final long serialVersionUID = 1L;

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        });

        healthDataStatusLabel.setText("Loaded " + healthDataList.size() + " health records from database");
    }

    private void deleteSelectedHealthData() {
        int selectedRow = healthDataTable.getSelectedRow();
        if (selectedRow == -1) {
            JOptionPane.showMessageDialog(this, "Please select a record to delete");
            return;
        }

        int recordId = (int) healthDataTable.getValueAt(selectedRow, 0);
        int confirm = JOptionPane.showConfirmDialog(this, "Delete record with ID " + recordId + "?");

        if (confirm == JOptionPane.YES_OPTION) {
            if (healthDataDAO.deleteHealthData(recordId)) {
                JOptionPane.showMessageDialog(this, "Record deleted successfully");
                loadHealthDataAll();
            } else {
                JOptionPane.showMessageDialog(this, "Failed to delete record");
            }
        }
    }

    // ==================== ADD USER TAB ====================
    private JPanel createAddUserPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // Name label and field
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("Name:"), gbc);
        gbc.gridx = 1;
        JTextField nameField = new JTextField(20);
        panel.add(nameField, gbc);

        // Age label and field
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Age:"), gbc);
        gbc.gridx = 1;
        JTextField ageField = new JTextField(20);
        panel.add(ageField, gbc);

        // Gender label and field
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Gender:"), gbc);
        gbc.gridx = 1;
        String[] genders = {"Male", "Female", "Other"};
        JComboBox<String> genderCombo = new JComboBox<>(genders);
        panel.add(genderCombo, gbc);

        // Contact label and field
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Contact No:"), gbc);
        gbc.gridx = 1;
        JTextField contactField = new JTextField(20);
        panel.add(contactField, gbc);

        // Address label and field
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Address:"), gbc);
        gbc.gridx = 1;
        JTextArea addressArea = new JTextArea(3, 20);
        addressArea.setLineWrap(true);
        addressArea.setWrapStyleWord(true);
        JScrollPane addressScroll = new JScrollPane(addressArea);
        panel.add(addressScroll, gbc);

        // Submit button
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        JButton submitButton = new JButton("Add User");
        submitButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    String name = nameField.getText();
                    int age = Integer.parseInt(ageField.getText());
                    String gender = (String) genderCombo.getSelectedItem();
                    String contact = contactField.getText();
                    String address = addressArea.getText();

                    if (name.isEmpty() || contact.isEmpty() || address.isEmpty()) {
                        JOptionPane.showMessageDialog(panel, "All fields are required");
                        return;
                    }

                    User newUser = new User(name, age, gender, contact, address);

                    if (userDAO.insertUser(newUser)) {
                        JOptionPane.showMessageDialog(panel, "User added successfully!");
                        nameField.setText("");
                        ageField.setText("");
                        contactField.setText("");
                        addressArea.setText("");
                        loadUsersData(); // Refresh users table
                    } else {
                        JOptionPane.showMessageDialog(panel, "Failed to add user");
                    }
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(panel, "Age must be a number");
                }
            }
        });
        panel.add(submitButton, gbc);

        return panel;
    }

    // ==================== ADD ALERT TAB ====================
    private JPanel createAddAlertPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // User dropdown
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("User:"), gbc);
        gbc.gridx = 1;
        JComboBox<UserItem> userCombo = new JComboBox<>();
        panel.add(userCombo, gbc);

        // Alert type
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Alert Type:"), gbc);
        gbc.gridx = 1;
        JTextField alertTypeField = new JTextField(20);
        panel.add(alertTypeField, gbc);

        // Alert time
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Alert Time (yyyy-MM-dd HH:mm:ss):"), gbc);
        gbc.gridx = 1;
        JTextField alertTimeField = new JTextField(20);
        alertTimeField.setText(new Timestamp(System.currentTimeMillis()).toString());
        panel.add(alertTimeField, gbc);

        // Description
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Description:"), gbc);
        gbc.gridx = 1;
        JTextArea descriptionArea = new JTextArea(3, 20);
        descriptionArea.setLineWrap(true);
        descriptionArea.setWrapStyleWord(true);
        JScrollPane descriptionScroll = new JScrollPane(descriptionArea);
        panel.add(descriptionScroll, gbc);

        // Refresh users button (populate dropdown)
        gbc.gridx = 0; gbc.gridy = 4;
        gbc.gridwidth = 1;
        JButton refreshUsersButton = new JButton("Refresh User List");
        refreshUsersButton.addActionListener(e -> populateUserCombo(userCombo));
        panel.add(refreshUsersButton, gbc);

        // Submit button
        gbc.gridx = 0; gbc.gridy = 5;
        gbc.gridwidth = 2;
        JButton submitButton = new JButton("Add Alert");
        submitButton.addActionListener(e -> {
            UserItem selectedUser = (UserItem) userCombo.getSelectedItem();
            if (selectedUser == null) {
                JOptionPane.showMessageDialog(panel, "No user selected. Click 'Refresh User List' first.");
                return;
            }

            String alertType = alertTypeField.getText();
            String description = descriptionArea.getText();

            if (alertType.isEmpty() || description.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "All fields are required");
                return;
            }

            Timestamp alertTime;
            try {
                alertTime = Timestamp.valueOf(alertTimeField.getText().trim());
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(panel, "Alert Time must be in format yyyy-MM-dd HH:mm:ss");
                return;
            }

            Alert newAlert = new Alert(selectedUser.getUserId(), alertType, alertTime, description);

            if (alertDAO.insertAlert(newAlert)) {
                JOptionPane.showMessageDialog(panel, "Alert added successfully!");
                alertTypeField.setText("");
                descriptionArea.setText("");
                loadAlertsData(); // Refresh alerts table
            } else {
                JOptionPane.showMessageDialog(panel, "Failed to add alert");
            }
        });
        panel.add(submitButton, gbc);

        // Populate the dropdown initially
        populateUserCombo(userCombo);

        return panel;
    }

    // ==================== ADD HEALTH DATA TAB ====================
    private JPanel createAddHealthDataPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.anchor = GridBagConstraints.WEST;

        // User dropdown
        gbc.gridx = 0; gbc.gridy = 0;
        panel.add(new JLabel("User:"), gbc);
        gbc.gridx = 1;
        JComboBox<UserItem> userCombo = new JComboBox<>();
        panel.add(userCombo, gbc);

        // Heart rate
        gbc.gridx = 0; gbc.gridy = 1;
        panel.add(new JLabel("Heart Rate:"), gbc);
        gbc.gridx = 1;
        JTextField heartRateField = new JTextField(20);
        panel.add(heartRateField, gbc);

        // Blood pressure
        gbc.gridx = 0; gbc.gridy = 2;
        panel.add(new JLabel("Blood Pressure (e.g. 120/80):"), gbc);
        gbc.gridx = 1;
        JTextField bpField = new JTextField(20);
        panel.add(bpField, gbc);

        // Temperature
        gbc.gridx = 0; gbc.gridy = 3;
        panel.add(new JLabel("Temperature:"), gbc);
        gbc.gridx = 1;
        JTextField temperatureField = new JTextField(20);
        panel.add(temperatureField, gbc);

        // Glucose level
        gbc.gridx = 0; gbc.gridy = 4;
        panel.add(new JLabel("Glucose Level:"), gbc);
        gbc.gridx = 1;
        JTextField glucoseField = new JTextField(20);
        panel.add(glucoseField, gbc);

        // Timestamp
        gbc.gridx = 0; gbc.gridy = 5;
        panel.add(new JLabel("Timestamp (yyyy-MM-dd HH:mm:ss):"), gbc);
        gbc.gridx = 1;
        JTextField timestampField = new JTextField(20);
        timestampField.setText(new Timestamp(System.currentTimeMillis()).toString());
        panel.add(timestampField, gbc);

        // Notes
        gbc.gridx = 0; gbc.gridy = 6;
        panel.add(new JLabel("Notes:"), gbc);
        gbc.gridx = 1;
        JTextArea notesArea = new JTextArea(3, 20);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);
        JScrollPane notesScroll = new JScrollPane(notesArea);
        panel.add(notesScroll, gbc);

        // Refresh users button
        gbc.gridx = 0; gbc.gridy = 7;
        gbc.gridwidth = 1;
        JButton refreshUsersButton = new JButton("Refresh User List");
        refreshUsersButton.addActionListener(e -> populateUserCombo(userCombo));
        panel.add(refreshUsersButton, gbc);

        // Submit button
        gbc.gridx = 0; gbc.gridy = 8;
        gbc.gridwidth = 2;
        JButton submitButton = new JButton("Add Health Data");
        submitButton.addActionListener(e -> {
            UserItem selectedUser = (UserItem) userCombo.getSelectedItem();
            if (selectedUser == null) {
                JOptionPane.showMessageDialog(panel, "No user selected. Click 'Refresh User List' first.");
                return;
            }

            String bloodPressure = bpField.getText();
            String notes = notesArea.getText();

            if (bloodPressure.isEmpty()) {
                JOptionPane.showMessageDialog(panel, "Blood Pressure is required");
                return;
            }

            int heartRate;
            float temperature;
            int glucoseLevel;
            try {
                heartRate = Integer.parseInt(heartRateField.getText().trim());
                temperature = Float.parseFloat(temperatureField.getText().trim());
                glucoseLevel = Integer.parseInt(glucoseField.getText().trim());
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(panel, "Heart Rate and Glucose Level must be whole numbers, Temperature must be a number");
                return;
            }

            Timestamp timestamp;
            try {
                timestamp = Timestamp.valueOf(timestampField.getText().trim());
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(panel, "Timestamp must be in format yyyy-MM-dd HH:mm:ss");
                return;
            }

            HealthData newHealthData = new HealthData(
                selectedUser.getUserId(), heartRate, bloodPressure, temperature, glucoseLevel, timestamp, notes
            );

            if (healthDataDAO.insertHealthData(newHealthData)) {
                JOptionPane.showMessageDialog(panel, "Health data added successfully!");
                heartRateField.setText("");
                bpField.setText("");
                temperatureField.setText("");
                glucoseField.setText("");
                notesArea.setText("");
                loadHealthDataAll(); // Refresh health data table
            } else {
                JOptionPane.showMessageDialog(panel, "Failed to add health data");
            }
        });
        panel.add(submitButton, gbc);

        // Populate the dropdown initially
        populateUserCombo(userCombo);

        return panel;
    }

    /**
     * Refill a user dropdown with the current users in the database.
     */
    private void populateUserCombo(JComboBox<UserItem> userCombo) {
        userCombo.removeAllItems();
        List<User> users = userDAO.getAllUsers();
        for (User user : users) {
            userCombo.addItem(new UserItem(user.getUserId(), user.getName()));
        }
    }

    /**
     * Lightweight wrapper so a JComboBox can show "id - name" while keeping the raw
     * user id available for the DAO calls.
     */
    private static class UserItem {
        private final int userId;
        private final String name;

        UserItem(int userId, String name) {
            this.userId = userId;
            this.name = name;
        }

        int getUserId() {
            return userId;
        }

        @Override
        public String toString() {
            return userId + " - " + name;
        }
    }
}
