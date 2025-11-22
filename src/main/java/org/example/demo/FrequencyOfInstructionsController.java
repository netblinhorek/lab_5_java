package org.example.demo;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.control.TextField;
import javafx.scene.control.Button;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FrequencyOfInstructionsController {
    @FXML
    private GridPane frequencyGrid;

    private Program program;

    public void setProgram(Program program) {
        this.program = program;
    }
    
    public void initialize() {
    }

    public void displayInstructionFrequencies(Program program) {
        if (this.program == null) {
            return;
        }
        frequencyGrid.getChildren().clear();
        Map<String, Long> frequencies = this.program.getInstructionFrequencies();

        int row = 0;
        for (Map.Entry<String, Long> entry : frequencies.entrySet()) {
            Label nameLabel = new Label(entry.getKey());
            Label countLabel = new Label(String.valueOf(entry.getValue()));

            frequencyGrid.add(nameLabel, 0, row);
            frequencyGrid.add(countLabel, 1, row);
            row++;
        }
    }
}
