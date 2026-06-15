package jdbcpractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class InsertStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "root";
        String password = "Naveen10@";

        String insertQuery =
                "INSERT INTO students(name, age, course) VALUES (?, ?, ?)";

        try {

            Connection connection =
                    DriverManager.getConnection(url, username, password);

            PreparedStatement preparedStatement =
                    connection.prepareStatement(insertQuery);

            preparedStatement.setString(1, "Arun");
            preparedStatement.setInt(2, 25);
            preparedStatement.setString(3, "Phyton");

            int rowsInserted = preparedStatement.executeUpdate();

            if (rowsInserted > 0) {

                System.out.println("Student Inserted Successfully!");
            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}