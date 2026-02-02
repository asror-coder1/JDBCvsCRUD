package asror_uz.service;

import asror_uz.model.Users;

import java.sql.*;

public class Database {


    String url = "jdbc:postgresql://localhost:5432/sinf9b";
    String username = "postgres";
    String password = "root";

    //    Create
        public void createUser(Users users) {

            try {
                Connection connection = DriverManager.getConnection(url, username, password);
                Statement statement = connection.createStatement();
                String query = "insert into users(id , firstname , lastname , age) values (" + users.getId() + ",'" + users.getFirstname() + "','" +
                        users.getLastname() + "'," + users.getAge() + ");";

                statement.execute(query);
                System.out.println("Saqlandi!!!");
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

    //    Red

        public void redUser(){

            try {
                Connection connection = DriverManager.getConnection(url , username , password);
                Statement statement = connection.createStatement();

                String query="select * from users";

                ResultSet resultSet = statement.executeQuery(query);
                while (resultSet.next()){

                    long userId = resultSet.getLong(1);
                    String firstname = resultSet.getString(2);
                    String lastname = resultSet.getString(3);
                    int age = resultSet.getInt(4);

                    Users users = new Users(userId , firstname , lastname , age);

                    System.out.println(users);

                }


            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }


        // Update
        public void updateUser(Users users) {

            try {
                Connection connection = DriverManager.getConnection(url, username, password);
                Statement statement = connection.createStatement();

                String query = "update users set firstname = '" + users.getFirstname() +
                        "', lastname = '" + users.getLastname() +
                        "', age = " + users.getAge() +
                        " where id = " + users.getId();

                int result = statement.executeUpdate(query);

                if (result > 0) {
                    System.out.println("Yangilandi!!!");
                } else {
                    System.out.println("Bunday ID topilmadi!");
                }

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

        // Delete
        public void deleteUser(long id) {

            try {
                Connection connection = DriverManager.getConnection(url, username, password);
                Statement statement = connection.createStatement();

                String query = "delete from users where id = " + id;

                int result = statement.executeUpdate(query);

                if (result > 0) {
                    System.out.println("O‘chirildi!!!");
                } else {
                    System.out.println("Bunday ID topilmadi!");
                }

            } catch (SQLException e) {
                throw new RuntimeException(e);
            }
        }

}