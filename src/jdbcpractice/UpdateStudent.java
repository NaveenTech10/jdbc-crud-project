package jdbcpractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class UpdateStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "root";
        String password = "Naveen10@";

        String updateQuery =
                "UPDATE students SET course = ? WHERE id = ?";

        try {

            Connection connection =
                    DriverManager.getConnection(url, username, password);

            PreparedStatement preparedStatement =
                    connection.prepareStatement(updateQuery);

            preparedStatement.setString(1, "Spring Boot");
            preparedStatement.setInt(2, 1);

            int rowsUpdated =
                    preparedStatement.executeUpdate();

            if(rowsUpdated > 0) {

                System.out.println("Student Updated Successfully!");
            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}