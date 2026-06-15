package jdbcpractice;

import java.sql.Connection;
import java.sql.DriverManager;

public class JdbcConnectionTest {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "root";
        String password = "Naveen10@";

        try {

            Connection connection =
                    DriverManager.getConnection(url, username, password);

            System.out.println("Connected Successfully!");

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}