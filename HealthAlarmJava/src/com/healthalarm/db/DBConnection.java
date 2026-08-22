package com.healthalarm.db;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * DBConnection class for managing a single shared PostgreSQL database connection.
 *
 * Credentials are loaded from db.properties (see db.properties.example) instead of
 * being hardcoded, so the real file can be gitignored and kept out of source control.
 *
 * IMPORTANT: This class intentionally does NOT get closed on every call. DAOs must NOT
 * wrap the Connection returned by getConnection() in their own try-with-resources block
 * -- only close the PreparedStatement/ResultSet they open. The shared connection is
 * closed once, via closeConnection(), wired to a JVM shutdown hook below.
 */
public class DBConnection {

    private static final String CONFIG_FILE = "db.properties";

    private static String dbUrl;
    private static String dbUser;
    private static String dbPassword;

    private static Connection connection = null;

    static {
        loadConfig();

        try {
            Class.forName("org.postgresql.Driver");
        } catch (ClassNotFoundException e) {
            System.out.println("PostgreSQL JDBC Driver not found!");
            e.printStackTrace();
        }

        // Ensure the shared connection is closed cleanly when the JVM exits,
        // instead of relying on every DAO call to close (and thus reconnect) it.
        Runtime.getRuntime().addShutdownHook(new Thread(DBConnection::closeConnection));
    }

    /**
     * Load db.url / db.user / db.password from db.properties on the classpath first,
     * then fall back to a db.properties file in the working directory. Falls back to
     * local-default values only if neither is found, so the app still runs out of the
     * box against a default local Postgres install.
     */
    private static void loadConfig() {
        Properties props = new Properties();
        boolean loaded = false;

        // 1) Try classpath (e.g. packaged inside build/ or a jar)
        try (InputStream in = DBConnection.class.getClassLoader().getResourceAsStream(CONFIG_FILE)) {
            if (in != null) {
                props.load(in);
                loaded = true;
            }
        } catch (IOException e) {
            System.out.println("Warning: failed to read " + CONFIG_FILE + " from classpath: " + e.getMessage());
        }

        // 2) Try working directory (project root) if not found on classpath
        if (!loaded) {
            try (InputStream in = new FileInputStream(CONFIG_FILE)) {
                props.load(in);
                loaded = true;
            } catch (IOException e) {
                // Not fatal -- we fall back to defaults below.
            }
        }

        if (loaded) {
            dbUrl = props.getProperty("db.url");
            dbUser = props.getProperty("db.user");
            dbPassword = props.getProperty("db.password");
            System.out.println("Loaded database configuration from " + CONFIG_FILE);
        } else {
            System.out.println(
                CONFIG_FILE + " not found (checked classpath and working directory). " +
                "Copy db.properties.example to " + CONFIG_FILE + " and fill in your credentials. " +
                "Falling back to local defaults for now."
            );
            dbUrl = "jdbc:postgresql://localhost:5432/health_alarm";
            dbUser = "postgres";
            dbPassword = "postgres";
        }
    }

    /**
     * Get the shared database connection, reconnecting only if it is null or closed.
     * Callers must NOT close this connection themselves.
     * @return Connection object
     */
    public static synchronized Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                connection = DriverManager.getConnection(dbUrl, dbUser, dbPassword);
                System.out.println("Database connection established!");
            }
        } catch (SQLException e) {
            System.out.println("Failed to connect to database!");
            e.printStackTrace();
        }
        return connection;
    }

    /**
     * Close the shared database connection. Called automatically on JVM shutdown;
     * only call this manually if you need to force a reconnect.
     */
    public static synchronized void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                System.out.println("Database connection closed!");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Test database connection
     */
    public static void testConnection() {
        try {
            Connection conn = getConnection();
            if (conn != null && !conn.isClosed()) {
                System.out.println("\u2713 Database connection successful!");
            } else {
                System.out.println("\u2717 Database connection failed!");
            }
        } catch (SQLException e) {
            System.out.println("\u2717 Database connection error: " + e.getMessage());
        }
    }
}
