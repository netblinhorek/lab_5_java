package org.example.demo;

import java.util.ArrayList;
import java.util.List;

public class InstructionDAO {
    private ArrayList<Command> commands = new ArrayList<>();


    public ArrayList<Command> getCommands() {
        return commands;
    }
    public void add(Command command){
        commands.add(command);
    }
    public void remove(Command command){
        commands.remove(command);
    }
}
