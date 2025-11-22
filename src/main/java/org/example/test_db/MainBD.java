package org.example.test_db;

import java.sql.*;

public class MainBD {
    public static void main(String[] args) {
        Connection c = null;
        try{
            Class.forName("org.sqlite.JDBC");
            c = DriverManager.getConnection(
                    "jdbc:sqlite:C:\\Users\\redmi\\IdeaProjects\\demo\\all_instruction.db");
            System.out.println("Opened database successfully");

            Statement st = c.createStatement();
            ResultSet r = st.executeQuery(
                    "select * from instructions");
            while(r.next()){
                System.out.println("Instruction: " + r.getString("name") );
                System.out.println("Args: " + r.getString("args") );

            }
        } catch (ClassNotFoundException ex){
            System.out.println("не найден драйвер");
        } catch (SQLException ex){
            System.out.println("не удалось подключиться к СУБД");
        }
    }
}
