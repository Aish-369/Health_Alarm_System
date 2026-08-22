# Health Alarm Java Desktop Application - Setup Guide

## Project Overview
A complete Java Swing desktop application for managing health alerts with PostgreSQL database integration.

## Project Structure
```
HealthAlarmJava/
├── src/
│   └── com/healthalarm/
│       ├── app/
│       │   └── HealthAlarmApp.java          (Main entry point)
│       ├── db/
│       │   └── DBConnection.java            (Database connection)
│       ├── dao/
│       │   ├── UserDAO.java                 (User data access)
│       │   ├── AlertDAO.java                (Alert data access)
│       │   └── HealthDataDAO.java           (Health data access)
│       ├── model/
│       │   ├── User.java                    (User entity)
│       │   ├── Alert.java                   (Alert entity)
│       │   └── HealthData.java              (Health data entity)
│       └── ui/
│           └── MainWindow.java              (Main UI window)
├── lib/
│   └── postgresql-42.x.x.jar               (PostgreSQL JDBC driver)
├── database_setup.sql                       (Database initialization script)
└── build/                                   (Compiled classes - created after compilation)
```

## Prerequisites
- Java Development Kit (JDK) 11 or higher
- PostgreSQL 12 or higher
- PostgreSQL JDBC Driver

## Step 1: Set Up PostgreSQL Database

1. **Open PostgreSQL Command Line or pgAdmin**

2. **Execute the database setup script:**
   ```sql
   -- Copy the contents of database_setup.sql and execute
   ```
   
   Or run directly:
   ```bash
   psql -U postgres -f database_setup.sql
   ```

3. **Verify database creation:**
   ```sql
   \c health_alarm
   \dt
   ```

## Step 2: Download PostgreSQL JDBC Driver

1. Download from: [PostgreSQL JDBC](https://jdbc.postgresql.org/download/)
2. Current stable version: `postgresql-42.7.1.jar`
3. Place the JAR file in the `lib/` folder

## Step 3: Compile Java Classes

### Option A: Command Line Compilation
```bash
cd d:\Health AlarmPROJECT\HealthAlarmJava

# Create build directory
mkdir build

# Compile all Java files
javac -d build -cp "lib/postgresql-42.7.1.jar" src/com/healthalarm/**/*.java

# Or for Windows:
javac -d build -cp "lib\postgresql-42.7.1.jar" src\com\healthalarm\db\*.java src\com\healthalarm\model\*.java src\com\healthalarm\dao\*.java src\com\healthalarm\ui\*.java src\com\healthalarm\app\*.java
```

### Option B: Using IDE (IntelliJ IDEA or Eclipse)
1. Open the project in your IDE
2. Configure PostgreSQL JDBC driver as a library
3. Set build path to `build/` folder
4. Build project (Ctrl+F9 in IntelliJ)

## Step 4: Run the Application

```bash
cd d:\Health AlarmPROJECT\HealthAlarmJava

# Run the application
java -cp "build;lib/postgresql-42.7.1.jar" com.healthalarm.app.HealthAlarmApp
```

## Features

### 1. Users Tab
- View all users from database in a table
- View columns: User ID, Name, Age, Gender, Contact No, Address
- Refresh button to reload data
- Delete selected user

### 2. Alerts Tab
- View all health alerts
- View columns: Alert ID, User ID, Alert Type, Alert Time, Description
- Refresh button to reload data
- Delete selected alert

### 3. Health Data Tab
- View all health records
- View columns: Record ID, User ID, Heart Rate, Blood Pressure, Temperature, Glucose Level, Timestamp
- Refresh button to reload data
- Delete selected record

### 4. Add User Tab
- Form to register new users
- Input fields: Name, Age, Gender, Contact No, Address
- Automatically saves to database
- Refreshes users table after successful registration

## Database Configuration

Credentials are no longer hardcoded in source. Instead:

1. Copy `db.properties.example` to `db.properties` (project root).
2. Edit `db.properties` with your real values:
   ```properties
   db.url=jdbc:postgresql://localhost:5432/health_alarm
   db.user=postgres
   db.password=your_real_password
   ```
3. `db.properties` is listed in `.gitignore`, so it will never get committed.

If `db.properties` is missing, `DBConnection` falls back to
`localhost:5432/health_alarm`, user `postgres`, password `postgres`, and prints a
warning telling you to create the file.

## Troubleshooting

### Problem: "PostgreSQL Driver not found"
- **Solution:** Ensure `postgresql-42.x.x.jar` is in `lib/` folder and classpath includes it

### Problem: "Connection refused"
- **Solution:** Check PostgreSQL is running: `psql -U postgres` should connect
- Verify database `health_alarm` exists: `\l` command in psql

### Problem: "Invalid password"
- **Solution:** Update password in `DBConnection.java` to match your PostgreSQL password

### Problem: Tables not found
- **Solution:** Execute `database_setup.sql` script in PostgreSQL

### Problem: JTable shows no data
- **Solution:** 
  - Check database connection test message in console
  - Verify tables have data: `SELECT COUNT(*) FROM users;`
  - Click "Refresh" button in UI

## Sample Data
The database script includes sample data:
- 3 users (John Doe, Jane Smith, Mike Johnson)
- 3 alerts
- 4 health data records

## Code Examples

### Insert New User
```java
UserDAO userDAO = new UserDAO();
User newUser = new User("Alice Brown", 35, "Female", "9876543213", "321 Elm St, City");
boolean success = userDAO.insertUser(newUser);
```

### Fetch All Users
```java
UserDAO userDAO = new UserDAO();
List<User> users = userDAO.getAllUsers();
for (User user : users) {
    System.out.println(user);
}
```

### Insert Health Data
```java
HealthDataDAO hdDAO = new HealthDataDAO();
HealthData hd = new HealthData(
    1,                                    // user_id
    72,                                   // heart_rate
    "120/80",                             // blood_pressure
    98.6f,                                // temperature
    95,                                   // glucose_level
    new Timestamp(System.currentTimeMillis()), // timestamp
    "Normal readings"                     // notes
);
boolean success = hdDAO.insertHealthData(hd);
```

### Insert Alert
```java
AlertDAO alertDAO = new AlertDAO();
Alert alert = new Alert(
    1,                                    // user_id
    "High Blood Pressure",                // alert_type
    new Timestamp(System.currentTimeMillis()), // alert_time
    "BP reading above normal"             // description
);
boolean success = alertDAO.insertAlert(alert);
```

## Building for Distribution

Create an executable JAR:

```bash
cd d:\Health AlarmPROJECT\HealthAlarmJava

# Create manifest file
echo Main-Class: com.healthalarm.app.HealthAlarmApp > manifest.txt

# Create JAR with dependencies
jar cvfm HealthAlarm.jar manifest.txt -C build com -C lib postgresql-42.7.1.jar
```

## Tips

1. **Always refresh tables** after adding/deleting data
2. **Check console output** for database connection messages
3. **Verify database connection** before running the app
4. **Keep PostgreSQL running** while using the application
5. **Update credentials** in DBConnection.java if needed

## Support

For any issues:
1. Check console for error messages
2. Verify PostgreSQL is running: `pg_isready`
3. Test database connection: `psql -U postgres -d health_alarm`
4. Check if tables exist: `\dt` in psql

---
Created: 2026-02-05
Version: 1.0.0
