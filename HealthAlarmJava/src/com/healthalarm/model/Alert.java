package com.healthalarm.model;

import java.sql.Timestamp;

public class Alert {
    private int alertId;
    private int userId;
    private String alertType;
    private Timestamp alertTime;
    private String description;
    private Timestamp createdAt;

    // Constructor
    public Alert(int alertId, int userId, String alertType, Timestamp alertTime, String description) {
        this.alertId = alertId;
        this.userId = userId;
        this.alertType = alertType;
        this.alertTime = alertTime;
        this.description = description;
    }

    public Alert(int userId, String alertType, Timestamp alertTime, String description) {
        this.userId = userId;
        this.alertType = alertType;
        this.alertTime = alertTime;
        this.description = description;
    }

    // Getters and Setters
    public int getAlertId() {
        return alertId;
    }

    public void setAlertId(int alertId) {
        this.alertId = alertId;
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getAlertType() {
        return alertType;
    }

    public void setAlertType(String alertType) {
        this.alertType = alertType;
    }

    public Timestamp getAlertTime() {
        return alertTime;
    }

    public void setAlertTime(Timestamp alertTime) {
        this.alertTime = alertTime;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Timestamp getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Timestamp createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "Alert{" +
                "alertId=" + alertId +
                ", userId=" + userId +
                ", alertType='" + alertType + '\'' +
                ", alertTime=" + alertTime +
                ", description='" + description + '\'' +
                '}';
    }
}
