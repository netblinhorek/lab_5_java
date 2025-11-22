package org.example.demo;

import java.sql.*;
import java.util.ArrayList;

public class InstructionDAO_JDBC extends InstructionDAO{
    Connection c = null;

    void connect(){
        try{
            Class.forName("org.sqlite.JDBC");
            c = DriverManager.getConnection(
                    "jdbc:sqlite:C:\\Users\\redmi\\IdeaProjects\\demo\\all_instruction.db");
            System.out.println("Opened database successfully");

        } catch (ClassNotFoundException ex){
            System.out.println("не найден драйвер");
        } catch (SQLException ex){
            System.out.println("не удалось подключиться к СУБД");
        }
    }

    public InstructionDAO_JDBC() {
        connect();
    }

    @Override
    public void add(Command command) {
        super.add(command);
    }

    @Override
    public void remove(Command command) {
        super.remove(command);
    }

    @Override
    public ArrayList<Command> getCommands() {

        ArrayList<Command> commands = super.getCommands();
        commands.clear();
    try {
        Statement st = c.createStatement();
        ResultSet r = st.executeQuery(
                "select * from instructions");
        while (r.next()) {
        commands.add(new Command(r.getInt("id"),
                r.getString("name"),
                r.getString("args")));


        }
    } catch (SQLException ex){
        System.out.println("БД не доступна");
    }
        return  commands;
    }
}
