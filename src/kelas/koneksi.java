package kelas;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

public class koneksi {
    private Connection mysqlConfig;

    public Connection configDB() {
        try {
            String url = "jdbc:mysql://localhost:3306/crudoop_202457201043";
            String user = "root";
            String pass = "";

            Class.forName("com.mysql.cj.jdbc.Driver"); // Make sure the driver is loaded
            mysqlConfig = DriverManager.getConnection(url, user, pass);

            System.out.println("Database connected successfully!");
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "JDBC Driver not found: " + e.getMessage());
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Failed to connect to database: " + e.getMessage());
        }
        return mysqlConfig;
    }
}
