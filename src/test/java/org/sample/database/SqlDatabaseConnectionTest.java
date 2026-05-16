package org.sample.database;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

/**
 * Test cases for SqlDatabaseConnection utility.
 */
public class SqlDatabaseConnectionTest {

    private SqlDatabaseConnection dbConnection;

    @BeforeEach
    public void setUp() {
        dbConnection = new SqlDatabaseConnection("localhost", "sa", "password123");
    }

    @Test
    @DisplayName("Should initialize with server name, user ID, and password")
    public void testConstructorInitialization() {
        assertNotNull(dbConnection);
    }

    @Test
    @DisplayName("Should throw SQLException when connecting to invalid server")
    public void testConnectToInvalidServer() {
        dbConnection = new SqlDatabaseConnection("invalid-server-xyz", "sa", "password");
        assertThrows(SQLException.class, () -> {
            dbConnection.connect();
        });
    }

    @Test
    @DisplayName("Should throw SQLException for invalid credentials")
    public void testConnectWithInvalidCredentials() {
        dbConnection = new SqlDatabaseConnection("localhost", "invalid_user", "wrong_password");
        assertThrows(SQLException.class, () -> {
            dbConnection.connect();
        });
    }

    @Test
    @DisplayName("Should return false for isConnected when not connected")
    public void testIsConnectedWhenDisconnected() throws SQLException {
        assertFalse(dbConnection.isConnected());
    }

    @Test
    @DisplayName("Should handle query execution when connection is null")
    public void testExecuteQueryWithoutConnection() {
        assertThrows(SQLException.class, () -> {
            dbConnection.executeQuery("SELECT * FROM sys.tables");
        });
    }

    @Test
    @DisplayName("Should handle update execution without connection")
    public void testExecuteUpdateWithoutConnection() {
        assertThrows(SQLException.class, () -> {
            dbConnection.executeUpdate("INSERT INTO TestTable VALUES ('test')");
        });
    }

    @Test
    @DisplayName("Should close connection successfully")
    public void testCloseConnection() throws SQLException {
        assertDoesNotThrow(() -> {
            dbConnection.closeConnection();
        });
    }

    @Test
    @DisplayName("Should not throw exception when closing already closed connection")
    public void testCloseAlreadyClosedConnection() throws SQLException {
        dbConnection.closeConnection();
        assertDoesNotThrow(() -> {
            dbConnection.closeConnection();
        });
    }
}
