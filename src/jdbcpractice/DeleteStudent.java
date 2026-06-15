package jdbcpractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class DeleteStudent {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "root";
        String password = "Naveen10@";

        String deleteQuery =
                "DELETE FROM students WHERE id = ?";

        try {

            Connection connection =
                    DriverManager.getConnection(url, username, password);

            PreparedStatement preparedStatement =
                    connection.prepareStatement(deleteQuery);

            preparedStatement.setInt(1, 1);

            int rowsDeleted =
                    preparedStatement.executeUpdate();

            if(rowsDeleted > 0) {

                System.out.println("Student Deleted Successfully!");
            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}