package org.connection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clasă de utilitate pentru gestionarea conexiunilor cu baza de date.
 * Implementează un pattern Singleton și oferă metode pentru obținerea și închiderea conexiunilor.
 */
public class ConnectionFactory {

    private static final String DBURL = "jdbc:mysql://localhost:3306/tp_tema3?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USER = "root";       // înlocuiește cu username-ul tău
    private static final String PASSWORD = "parola"; // înlocuiește cu parola ta

    private static final ConnectionFactory singleInstance = new ConnectionFactory();

    /**
     * Constructor privat care încarcă driverul MySQL.
     */
    private ConnectionFactory() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // Driver pentru MySQL 8+
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    /**
     * Creează o conexiune la baza de date.
     *
     * @return conexiunea creată sau {@code null} în caz de eroare
     */
    private Connection createConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(DBURL, USER, PASSWORD);
        } catch (SQLException e) {
            System.out.println("ERROR: Unable to connect to database.");
            e.printStackTrace();
        }
        return conn;
    }

    /**
     * Returnează instanța unică a conexiunii.
     *
     * @return conexiune activă către baza de date
     */
    public static Connection getConnection() {
        return singleInstance.createConnection();
    }

    /**
     * Închide o conexiune existentă.
     *
     * @param connection conexiunea de închis
     */
    public static void close(Connection connection) {
        try {
            if (connection != null)
                connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Închide un obiect Statement.
     *
     * @param statement Statement de închis
     */
    public static void close(java.sql.Statement statement) {
        try {
            if (statement != null)
                statement.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Închide un obiect ResultSet.
     *
     * @param resultSet ResultSet de închis
     */
    public static void close(java.sql.ResultSet resultSet) {
        try {
            if (resultSet != null)
                resultSet.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
