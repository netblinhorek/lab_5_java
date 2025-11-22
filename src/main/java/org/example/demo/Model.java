package org.example.demo;

import javafx.scene.layout.GridPane;
import java.util.Arrays;

public class Model {
    private Program program;

    public Model() {
        this.program = new Program();
    }

    public void addInstruction(Command command) {
        if (this.program == null) {
            throw new IllegalStateException("Program object is null in Model.addInstruction().");
        }
        this.program.add(command);
    }

    public Program getProgram() {
        if (this.program == null) {
            throw new IllegalStateException("Program object is null in Model.getProgram().");
        }
        return program;
    }
}
