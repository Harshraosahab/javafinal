import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FetchEmployeeData {

    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/companydb";
        String username = "root";
        String password = "Harsh@123";


        Connection connection = null;
        Statement statement = null;
        ResultSet resultSet = null;

        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            connection = DriverManager.getConnection(url, username, password);
            System.out.println(" Connected to the database successfully!");

            statement = connection.createStatement();
            String query = "SELECT EmpID, Name, Salary FROM Employee";
            resultSet = statement.executeQuery(query);

            System.out.println("\nEmployee Records:");
            System.out.println("---------------------------------");
            while (resultSet.next()) {
                int id = resultSet.getInt("EmpID");
                String name = resultSet.getString("Name");
                double salary = resultSet.getDouble("Salary");
                System.out.println("EmpID: " + id + ", Name: " + name + ", Salary: " + salary);
            }
            System.out.println("---------------------------------");

        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database error!");
            e.printStackTrace();
        } finally {
            try {
                if (resultSet != null) resultSet.close();
                if (statement != null) statement.close();
                if (connection != null) connection.close();
                System.out.println("\n Connection closed.");
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}