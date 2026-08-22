package com.healthalarm.model;

import java.sql.Timestamp;

public class HealthData {
    private int recordId;
    private int userId;
    private int heartRate;
    private String bloodPressure;
    private float temperature;
    private int glucoseLevel;
    private Timestamp timestamp;
    private String notes;
    private Timestamp createdAt;

    // Constructor
    public HealthData(int recordId, int userId, int heartRate, String bloodPressure, 
                      float temperature, int glucoseLevel, Timestamp timestamp, String notes) {
        this.recordId = recordId;
        this.userId = userId;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
        this.temperature = temperature;
        this.glucoseLevel = glucoseLevel;
        this.timestamp = timestamp;
        this.notes = notes;
    }

    public HealthData(int userId, int heartRate, String bloodPressure, 
                      float temperature, int glucoseLevel, Timestamp timestamp, String notes) {
        this.userId = userId;
        this.heartRate = heartRate;
        this.bloodPressure = bloodPressure;
        this.temperature = temperature;
        this.glucoseLevel = glucoseLevel;
        this.timestamp = timestamp;
        this.notes = notes;
    }

    // Getters and Setters
    public int getRecordId() {
        return recordId;
    }

    public void setRecordId(int recordId) {
        this.recordId = recordId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public int getHeartRate() {
        return heartRate;
    }

    public void setHeartRate(int heartRate) {
        this.heartRate = heartRate;
    }

    public String getBloodPressure() {
        return bloodPressure;
    }

    public void setBloodPressure(String bloodPressure) {
        this.bloodPressure = bloodPressure;
    }

    public float getTemperature() {
        return temperature;
    }

    public void setTemperature(float temperature) {
        this.temperature = temperature;
    }

    public int getGlucoseLevel() {
        return glucoseLevel;
    }

    public void setGlucoseLevel(int glucoseLevel) {
        this.glucoseLevel = glucoseLevel;
    }

    public Timestamp getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) {
        this.timestamp = timestamp;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "HealthData{" +
                "recordId=" + recordId +
                ", userId=" + userId +
                ", heartRate=" + heartRate +
                ", bloodPressure='" + bloodPressure + '\'' +
                ", temperature=" + temperature +
                ", glucoseLevel=" + glucoseLevel +
                ", timestamp=" + timestamp +
                ", notes='" + notes + '\'' +
                '}';
    }
}
