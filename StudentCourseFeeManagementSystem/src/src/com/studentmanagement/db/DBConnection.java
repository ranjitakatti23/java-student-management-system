package src.com.studentmanagement.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * This class has ONE job: open a connection to the MySQL database
 * and hand it back to whoever asks for it.
 *
 * Every DAO class (StudentDAO, FeeDAO) will call DBConnection.getConnection()
 * whenever it needs to talk to the database.
 */
public class DBConnection {

    // ---- CHANGE THESE THREE VALUES TO MATCH YOUR OWN MYSQL SETUP ----
    private static final String URL =
            "jdbc:mysql://127.0.0.1:3306/student_management";
    private static final String USER = "root";
    private static final String PASSWORD = "Ranju2004@"; // <-- put your real MySQL password here

    /**
     * Opens and returns a new connection to the student_management database.
     * Returns null if the connection could not be made (and prints the error).
     */
    public static Connection getConnection() {
        Connection connection = null;
        try {
            // Step 1: Load the MySQL JDBC driver class into memory
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Step 2: Ask MySQL for a connection using the URL, username, password
            connection = DriverManager.getConnection(URL, USER, PASSWORD);

        } catch (ClassNotFoundException e) {
            System.out.println("ERROR: MySQL JDBC driver not found. "
                    + "Did you add the mysql-connector-j jar to the project's Build Path?");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("ERROR: Could not connect to the database. "
                    + "Check that MySQL is running and your username/password are correct.");
            e.printStackTrace();
        }
        return connection;
    }
}
