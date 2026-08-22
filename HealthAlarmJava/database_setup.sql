-- Create Health Alarm Database
CREATE DATABASE health_alarm;

-- Connect to the database
\c health_alarm;

-- Create users table
CREATE TABLE users (
    user_id SERIAL PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    age INTEGER,
    gender VARCHAR(10),
    contact_no VARCHAR(15),
    address TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Create alerts table
CREATE TABLE alerts (
    alert_id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    alert_type VARCHAR(50) NOT NULL,
    alert_time TIMESTAMP NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Create health_data table
CREATE TABLE health_data (
    record_id SERIAL PRIMARY KEY,
    user_id INTEGER NOT NULL,
    heart_rate INTEGER,
    blood_pressure VARCHAR(10),
    temperature FLOAT,
    glucose_level INTEGER,
    timestamp TIMESTAMP NOT NULL,
    notes TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (user_id) REFERENCES users(user_id) ON DELETE CASCADE
);

-- Create indexes for better performance
CREATE INDEX idx_alerts_user_id ON alerts(user_id);
CREATE INDEX idx_health_data_user_id ON health_data(user_id);
CREATE INDEX idx_alerts_time ON alerts(alert_time);
CREATE INDEX idx_health_data_timestamp ON health_data(timestamp);

-- Insert sample data
INSERT INTO users (name, age, gender, contact_no, address) VALUES 
('John Doe', 45, 'Male', '9876543210', '123 Main St, City'),
('Jane Smith', 38, 'Female', '9876543211', '456 Oak Ave, Town'),
('Mike Johnson', 52, 'Male', '9876543212', '789 Pine Rd, Village');

INSERT INTO alerts (user_id, alert_type, alert_time, description) VALUES 
(1, 'High Blood Pressure', CURRENT_TIMESTAMP, 'BP reading above normal'),
(1, 'Medication Reminder', CURRENT_TIMESTAMP, 'Take morning medication'),
(2, 'High Glucose', CURRENT_TIMESTAMP, 'Blood glucose level elevated');

INSERT INTO health_data (user_id, heart_rate, blood_pressure, temperature, glucose_level, timestamp, notes) VALUES 
(1, 72, '120/80', 98.6, 95, CURRENT_TIMESTAMP, 'Normal readings'),
(1, 75, '125/82', 98.7, 98, CURRENT_TIMESTAMP - INTERVAL '1 hour', 'After exercise'),
(2, 68, '118/78', 98.5, 110, CURRENT_TIMESTAMP, 'Pre-breakfast reading'),
(3, 80, '130/85', 99.1, 105, CURRENT_TIMESTAMP, 'Elevated temperature');
