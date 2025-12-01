package org.example;

import java.sql.*;

public class Createtable {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:5432/testbd";
        String user = "postgres";
        String password = "lahatranomena!!!";

        String sql = "UPDATE person SET id = ? WHERE name = ?";

        try (Connection connection = DriverManager.getConnection(url, user, password);

             PreparedStatement statement = connection.prepareStatement(sql)) {

            statement.setInt(1, 3);
            statement.setString(2, "nomena");

            int result = statement.executeUpdate();
            System.out.println(result);

        } catch (SQLException e) {
            System.out.println("Error : " + e.getMessage());
        }
    }
}
