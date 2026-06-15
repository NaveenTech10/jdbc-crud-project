package jdbcpractice;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReadStudents {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/jdbc_learning";
        String username = "root";
        String password = "Naveen10@";

        String selectQuery = "SELECT * FROM students";

        try {

            Connection connection =
                    DriverManager.getConnection(url, username, password);

            PreparedStatement preparedStatement =
                    connection.prepareStatement(selectQuery);

            ResultSet resultSet =
                    preparedStatement.executeQuery();

            while(resultSet.next()) {

                int id = resultSet.getInt("id");
                String name = resultSet.getString("name");
                int age = resultSet.getInt("age");
                String course = resultSet.getString("course");

                System.out.println(id + "-->" + name + "-"
                        + age + "-" + course);
            }

            connection.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}