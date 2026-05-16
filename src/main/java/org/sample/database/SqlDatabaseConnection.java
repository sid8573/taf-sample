package org.sample.database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Utility class for SQL Server database connections and query execution.
 */
public class SqlDatabaseConnection {

    private String serverName;
    private String userId;
    private String password;
    private Connection connection;

    /**
     * Constructor to initialize SQL Server connection details.
     *
     * @param serverName the SQL Server name or IP address
     * @param userId the database user ID
     * @param password the database password
     */
    public SqlDatabaseConnection(String serverName, String userId, String password) {
        this.serverName = serverName;
        this.userId = userId;
        this.password = password;
    }

    /**
     * Establishes a connection to the SQL Server database.
     *
     * @throws SQLException if connection fails
     */
    public void connect() throws SQLException {
        String connectionUrl = String.format(
            "jdbc:sqlserver://%s;integratedSecurity=false;encrypt=true;trustServerCertificate=true;",
            serverName
        );

        connection = DriverManager.getConnection(connectionUrl, userId, password);
    }

    /**
     * Executes a SELECT query and returns the ResultSet.
     *
     * @param query the SQL SELECT query string
     * @return ResultSet containing query results
     * @throws SQLException if query execution fails or connection is not established
     */
    public ResultSet executeQuery(String query) throws SQLException {
        if (connection == null || connection.isClosed()) {
            connect();
        }

        Statement statement = connection.createStatement();
        return statement.executeQuery(query);
    }

    /**
     * Executes an UPDATE, INSERT, or DELETE query.
     *
     * @param query the SQL query string
     * @return the number of rows affected
     * @throws SQLException if query execution fails or connection is not established
     */
    public int executeUpdate(String query) throws SQLException {
        if (connection == null || connection.isClosed()) {
            connect();
        }

        Statement statement = connection.createStatement();
        return statement.executeUpdate(query);
    }

    /**
     * Closes the database connection.
     *
     * @throws SQLException if closing connection fails
     */
    public void closeConnection() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    /**
     * Checks if the connection is active and open.
     *
     * @return true if connection is open, false otherwise
     * @throws SQLException if unable to check connection state
     */
    public boolean isConnected() throws SQLException {
        return connection != null && !connection.isClosed();
    }
}
